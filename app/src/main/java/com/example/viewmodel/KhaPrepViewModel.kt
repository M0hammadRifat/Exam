package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Du100MarkExamBank
import com.example.data.KhaLocalStore
import com.example.data.KhaSeedData
import com.example.model.DailySlotItem
import com.example.model.ExamAttemptRecord
import com.example.model.GoldenRule
import com.example.model.KhaSubject
import com.example.model.McqQuestion
import com.example.model.MistakeNoteEntry
import com.example.model.ModelTestExam
import com.example.model.RoutineDay
import com.example.model.WrittenAttemptRecord
import com.example.model.WrittenPromptItem
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import java.util.Locale
import java.util.UUID
import kotlin.math.max
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "KhaPrepViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

sealed interface AiTaskState {
    data object Idle : AiTaskState
    data class Loading(val statusText: String) : AiTaskState
    data class Success(val message: String) : AiTaskState
    data class Error(val message: String) : AiTaskState
}

data class ActiveOmrSession(
    val exam: ModelTestExam,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val remainingSeconds: Int = exam.durationMinutes * 60,
    val elapsedSeconds: Int = 0,
    val realOmrLockMode: Boolean = true,
    val isSubmitted: Boolean = false,
    val resultRecord: ExamAttemptRecord? = null,
    val newlyAddedMistakesCount: Int = 0
)

data class ActiveWrittenSession(
    val prompt: WrittenPromptItem,
    val draftText: String = "",
    val remainingSeconds: Int = prompt.durationMinutes * 60,
    val isTimerRunning: Boolean = false,
    val latestEvaluation: WrittenAttemptRecord? = null
)

data class KhaAppUiState(
    val routineDays: List<RoutineDay> = KhaSeedData.fifteenDayRoutine,
    val dailySlots: List<DailySlotItem> = KhaSeedData.dailySlots,
    val goldenRules: List<GoldenRule> = KhaSeedData.goldenRules,
    val selectedDayNumber: Int = 1,
    val completedDayNumbers: Set<Int> = emptySet(),
    val completedSlotsForSelectedDay: Set<String> = emptySet(),
    val modelTests: List<ModelTestExam> = Du100MarkExamBank.tenFull100MarkDuTests + KhaSeedData.defaultModelTests,
    val examAttempts: List<ExamAttemptRecord> = emptyList(),
    val mistakeNotes: List<MistakeNoteEntry> = emptyList(),
    val selectedMistakeFilter: KhaSubject? = null,
    val writtenPrompts: List<WrittenPromptItem> = Du100MarkExamBank.tenFull40MarkWrittenPapers + KhaSeedData.writtenPrompts,
    val writtenAttempts: List<WrittenAttemptRecord> = emptyList(),
    val activeOmrSession: ActiveOmrSession? = null,
    val activeWrittenSession: ActiveWrittenSession = ActiveWrittenSession(
        prompt = Du100MarkExamBank.tenFull40MarkWrittenPapers.first()
    ),
    val aiGeneratorState: AiTaskState = AiTaskState.Idle,
    val aiWrittenEvalState: AiTaskState = AiTaskState.Idle
)

class KhaPrepViewModel(application: Application) : AndroidViewModel(application) {

    private val store = KhaLocalStore(application.applicationContext)

    private val _uiState = MutableStateFlow(KhaAppUiState())
    val uiState: StateFlow<KhaAppUiState> = _uiState.asStateFlow()

    private var omrTimerJob: Job? = null
    private var writtenTimerJob: Job? = null

    private val aiModelTestSchema = Schema.obj(
        properties = mapOf(
            "testTitle" to Schema.string(description = "Title of the DU Kha unit model test in Bengali"),
            "questions" to Schema.array(
                description = "List of DU Kha Unit standard MCQ questions",
                items = Schema.obj(
                    properties = mapOf(
                        "subject" to Schema.enumeration(
                            values = listOf("BANGLA", "ENGLISH", "GK"),
                            description = "Subject code"
                        ),
                        "topicTag" to Schema.string(description = "Short topic badge like বাংলা ২য় পত্র • সমাস or English • Preposition"),
                        "question" to Schema.string(description = "Clear DU Kha Unit standard MCQ question stem"),
                        "options" to Schema.array(
                            items = Schema.string(),
                            description = "Exactly 4 distinct options"
                        ),
                        "correctIndex" to Schema.integer(description = "0-based index (0 to 3) of the correct option"),
                        "explanationOneLine" to Schema.string(description = "Concise 1-line explanation for the Mistake Notebook")
                    )
                )
            )
        )
    )

    private val aiWrittenEvalSchema = Schema.obj(
        properties = mapOf(
            "scoreLabel" to Schema.string(description = "Formatted score string such as '31.5 / 40' or '8.0 / 10'"),
            "numericScore" to Schema.double(description = "Numeric score awarded out of the total marks"),
            "strengths" to Schema.string(description = "Strong points of the student's written answer in Bengali"),
            "corrections" to Schema.string(description = "Specific spelling, grammar, translation, or structure corrections in Bengali/English"),
            "modelAnswer" to Schema.string(description = "A high-scoring Dhaka University Kha Unit standard model answer")
        )
    )

    private fun mcqGenConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = aiModelTestSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun writtenEvalConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = aiWrittenEvalSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryMcqModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = mcqGenConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackMcqModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = mcqGenConfig(ThinkingLevel.MINIMAL)
        )
    }

    private val primaryWrittenModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = writtenEvalConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackWrittenModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = writtenEvalConfig(ThinkingLevel.MINIMAL)
        )
    }

    init {
        loadPersistedState()
    }

    private fun loadPersistedState() {
        val completedDays = store.loadCompletedRoutineDays()
        val activeDay = store.loadSelectedActiveDay()
        val slots = store.loadCompletedSlotsForDay(activeDay)
        val customAiTests = store.loadCustomAiTests()
        val attempts = store.loadExamAttempts()
        val mistakes = store.loadMistakeNotes()
        val writtenHistory = store.loadWrittenAttempts()

        val allTests = customAiTests + Du100MarkExamBank.tenFull100MarkDuTests + KhaSeedData.defaultModelTests
        val allWrittenPrompts = Du100MarkExamBank.tenFull40MarkWrittenPapers + KhaSeedData.writtenPrompts

        _uiState.update { current ->
            current.copy(
                selectedDayNumber = activeDay,
                completedDayNumbers = completedDays,
                completedSlotsForSelectedDay = slots,
                modelTests = allTests,
                writtenPrompts = allWrittenPrompts,
                examAttempts = attempts,
                mistakeNotes = mistakes,
                writtenAttempts = writtenHistory
            )
        }
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    fun selectRoutineDay(dayNumber: Int) {
        store.saveSelectedActiveDay(dayNumber)
        val slots = store.loadCompletedSlotsForDay(dayNumber)
        _uiState.update {
            it.copy(
                selectedDayNumber = dayNumber,
                completedSlotsForSelectedDay = slots
            )
        }
    }

    fun toggleRoutineDayCompleted(dayNumber: Int) {
        val currentSet = _uiState.value.completedDayNumbers.toMutableSet()
        if (currentSet.contains(dayNumber)) {
            currentSet.remove(dayNumber)
        } else {
            currentSet.add(dayNumber)
        }
        store.saveCompletedRoutineDays(currentSet)
        _uiState.update { it.copy(completedDayNumbers = currentSet) }
    }

    fun toggleDailySlot(slotId: String) {
        val dayNum = _uiState.value.selectedDayNumber
        val currentSlots = _uiState.value.completedSlotsForSelectedDay.toMutableSet()
        if (currentSlots.contains(slotId)) {
            currentSlots.remove(slotId)
        } else {
            currentSlots.add(slotId)
        }
        store.saveCompletedSlotsForDay(dayNum, currentSlots)
        _uiState.update { it.copy(completedSlotsForSelectedDay = currentSlots) }
    }

    fun startOmrExam(exam: ModelTestExam, realOmrLock: Boolean = true) {
        omrTimerJob?.cancel()
        _uiState.update {
            it.copy(
                activeOmrSession = ActiveOmrSession(
                    exam = exam,
                    selectedAnswers = emptyMap(),
                    remainingSeconds = exam.durationMinutes * 60,
                    elapsedSeconds = 0,
                    realOmrLockMode = realOmrLock,
                    isSubmitted = false,
                    resultRecord = null
                )
            )
        }
        omrTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val session = _uiState.value.activeOmrSession ?: break
                if (session.isSubmitted) break
                val nextRemaining = session.remainingSeconds - 1
                val nextElapsed = session.elapsedSeconds + 1
                if (nextRemaining <= 0) {
                    _uiState.update {
                        it.copy(
                            activeOmrSession = session.copy(
                                remainingSeconds = 0,
                                elapsedSeconds = nextElapsed
                            )
                        )
                    }
                    submitActiveOmrExam()
                    break
                } else {
                    _uiState.update {
                        it.copy(
                            activeOmrSession = session.copy(
                                remainingSeconds = nextRemaining,
                                elapsedSeconds = nextElapsed
                            )
                        )
                    }
                }
            }
        }
    }

    fun toggleRealOmrLockMode() {
        val session = _uiState.value.activeOmrSession ?: return
        if (session.isSubmitted) return
        _uiState.update {
            it.copy(activeOmrSession = session.copy(realOmrLockMode = !session.realOmrLockMode))
        }
    }

    fun selectOmrBubble(questionId: String, optionIndex: Int) {
        val session = _uiState.value.activeOmrSession ?: return
        if (session.isSubmitted) return
        if (session.realOmrLockMode && session.selectedAnswers.containsKey(questionId)) {
            return
        }
        val updated = session.selectedAnswers.toMutableMap()
        if (!session.realOmrLockMode && updated[questionId] == optionIndex) {
            updated.remove(questionId)
        } else {
            updated[questionId] = optionIndex
        }
        _uiState.update {
            it.copy(activeOmrSession = session.copy(selectedAnswers = updated))
        }
    }

    fun submitActiveOmrExam() {
        val session = _uiState.value.activeOmrSession ?: return
        if (session.isSubmitted) return
        omrTimerJob?.cancel()

        val questions = session.exam.questions
        var correct = 0
        var wrong = 0
        var skipped = 0

        var bnCorrect = 0
        var bnWrong = 0
        var enCorrect = 0
        var enWrong = 0
        var gkCorrect = 0
        var gkWrong = 0

        val newMistakes = mutableListOf<MistakeNoteEntry>()
        val existingQuestions = _uiState.value.mistakeNotes.map { it.question }.toSet()

        questions.forEach { q ->
            val picked = session.selectedAnswers[q.id]
            if (picked == null) {
                skipped++
            } else if (picked == q.correctIndex) {
                correct++
                when (q.subject) {
                    KhaSubject.BANGLA -> bnCorrect++
                    KhaSubject.ENGLISH -> enCorrect++
                    KhaSubject.GK, KhaSubject.MIXED -> gkCorrect++
                }
            } else {
                wrong++
                when (q.subject) {
                    KhaSubject.BANGLA -> bnWrong++
                    KhaSubject.ENGLISH -> enWrong++
                    KhaSubject.GK, KhaSubject.MIXED -> gkWrong++
                }
                val wrongText = q.options.getOrElse(picked) { "ভুল অপশন" }
                val rightText = q.options.getOrElse(q.correctIndex) { "সঠিক উত্তর" }
                if (!existingQuestions.contains(q.question)) {
                    newMistakes.add(
                        MistakeNoteEntry(
                            id = UUID.randomUUID().toString(),
                            subject = q.subject,
                            question = q.question,
                            userWrongAnswer = wrongText,
                            correctAnswer = rightText,
                            oneLineNote = q.explanationOneLine,
                            sourceLabel = session.exam.title,
                            timestampMillis = System.currentTimeMillis(),
                            isMastered = false
                        )
                    )
                }
            }
        }

        val negRate = session.exam.negativeMarkPerWrong
        val positiveMarks = correct * 1.0
        val negativePenalty = wrong * negRate
        val netScore = positiveMarks - negativePenalty

        val banglaNet = (bnCorrect * 1.0) - (bnWrong * negRate)
        val englishNet = (enCorrect * 1.0) - (enWrong * negRate)
        val gkNet = (gkCorrect * 1.0) - (gkWrong * negRate)

        val isFull100 = session.exam.isFull100MarkDuTest
        // Official DU Kha Minimum Pass Marks for 60 MCQ: Bangla >= 5, English >= 5, GK >= 10, Overall MCQ >= 24
        val passBn = if (isFull100) banglaNet >= 5.0 else true
        val passEn = if (isFull100) englishNet >= 5.0 else true
        val passGk = if (isFull100) gkNet >= 10.0 else true
        val passOverall = if (isFull100) (passBn && passEn && passGk && netScore >= 24.0) else netScore >= session.exam.cutMarkEstimate

        val record = ExamAttemptRecord(
            id = UUID.randomUUID().toString(),
            testId = session.exam.id,
            testTitle = session.exam.title,
            timestampMillis = System.currentTimeMillis(),
            totalQuestions = questions.size,
            correctCount = correct,
            wrongCount = wrong,
            skippedCount = skipped,
            positiveMarks = positiveMarks,
            negativePenalty = negativePenalty,
            netScore = netScore,
            timeTakenSeconds = max(1, session.elapsedSeconds),
            selectedAnswers = session.selectedAnswers,
            isFull100MarkDuTest = isFull100,
            banglaNetScore = banglaNet,
            englishNetScore = englishNet,
            gkNetScore = gkNet,
            passedBanglaMin = passBn,
            passedEnglishMin = passEn,
            passedGkMin = passGk,
            passedOverallMcqMin = passOverall,
            pairedWrittenPromptId = session.exam.pairedWrittenPromptId
        )

        val updatedAttempts = listOf(record) + _uiState.value.examAttempts
        val updatedMistakes = newMistakes + _uiState.value.mistakeNotes
        store.saveExamAttempts(updatedAttempts)
        store.saveMistakeNotes(updatedMistakes)

        _uiState.update {
            it.copy(
                examAttempts = updatedAttempts,
                mistakeNotes = updatedMistakes,
                activeOmrSession = session.copy(
                    isSubmitted = true,
                    resultRecord = record,
                    newlyAddedMistakesCount = newMistakes.size
                )
            )
        }
    }

    fun closeActiveOmrSession() {
        omrTimerJob?.cancel()
        _uiState.update { it.copy(activeOmrSession = null) }
    }

    fun startMistakeRecallTest() {
        val allPool = Du100MarkExamBank.banglaPool + Du100MarkExamBank.englishPool + Du100MarkExamBank.gkPool
        val mistakeTexts = _uiState.value.mistakeNotes.filter { !it.isMastered }.map { it.question }.toSet()
        val matched = allPool.filter { mistakeTexts.contains(it.question) }
        val finalQuestions = if (matched.size >= 4) matched else allPool.shuffled().take(12)
        val recallExam = ModelTestExam(
            id = "mistake_recall_${System.currentTimeMillis()}",
            title = "১৮ ডিসেম্বর: ভুল প্রশ্নের খাতা কুইক রিকল টেস্ট",
            subtitle = "তোমার ভুল হওয়া ও দুর্বল প্রশ্নগুলোর স্পেশাল রিভিশন OMR টেস্ট",
            linkedDateLabel = "১৮ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 10,
            cutMarkEstimate = finalQuestions.size * 0.70,
            questions = finalQuestions
        )
        startOmrExam(recallExam, realOmrLock = false)
    }

    fun generateAiModelTest(subject: KhaSubject, customTopicFocus: String, questionCount: Int = 10) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(aiGeneratorState = AiTaskState.Loading("ঢাবি ‘খ’ ইউনিট মানের নতুন প্রশ্নপত্র তৈরি হচ্ছে..."))
            }
            val topicDescription = if (customTopicFocus.isNotBlank()) {
                customTopicFocus
            } else {
                val activeRoutine = _uiState.value.routineDays.firstOrNull {
                    it.dayNumber == _uiState.value.selectedDayNumber
                }
                activeRoutine?.mainFocus ?: "ঢাকা বিশ্ববিদ্যালয় খ ইউনিট বাংলা, ইংরেজি ও সাধারণ জ্ঞান"
            }

            val prompt = """
                You are an expert Dhaka University 'Kha' Unit (Arts, Law & Social Sciences) admission test question setter for 2026.
                Generate a fresh, high-standard model test with exactly $questionCount multiple-choice questions.
                Target Subject: ${subject.titleBn} (${subject.name})
                Focus Syllabus / Routine Topic: $topicDescription
                
                Strict Rules:
                1. Every question must match real Dhaka University 'Kha' Unit admission difficulty (HSC textbook Bangla 1st/2nd paper, English EFT textbook & grammar/vocabulary, or Bangladesh/International/Recent GK).
                2. Each question must have exactly 4 options.
                3. Provide a crisp 1-line explanation in Bengali ('explanationOneLine') suitable for a student's Mistake Notebook (ভুল প্রশ্নের খাতা).
            """.trimIndent()

            try {
                val jsonString = runWithFallback(
                    primary = primaryMcqModel,
                    fallback = fallbackMcqModel
                ) { model ->
                    val buffer = StringBuilder()
                    model.generateContentStream(prompt).collect { chunk ->
                        buffer.append(chunk.text.orEmpty())
                    }
                    buffer.toString()
                }

                if (jsonString.isBlank()) {
                    _uiState.update {
                        it.copy(aiGeneratorState = AiTaskState.Error("AI থেকে খালি উত্তর এসেছে। আবার চেষ্টা করো।"))
                    }
                    return@launch
                }

                val root = JSONObject(jsonString)
                val title = root.optString("testTitle", "AI মডেল টেস্ট: $topicDescription")
                val qArr = root.getJSONArray("questions")
                val parsedQuestions = mutableListOf<McqQuestion>()

                for (i in 0 until qArr.length()) {
                    val qObj = qArr.getJSONObject(i)
                    val optsArr = qObj.getJSONArray("options")
                    val opts = (0 until optsArr.length()).map { optsArr.getString(it) }.take(4)
                    if (opts.size == 4) {
                        val subjStr = qObj.optString("subject", subject.name)
                        val mappedSubject = KhaSubject.entries.firstOrNull { it.name == subjStr } ?: subject
                        parsedQuestions.add(
                            McqQuestion(
                                id = "ai_q_${System.currentTimeMillis()}_$i",
                                subject = mappedSubject,
                                topicTag = qObj.optString("topicTag", "AI ঢাবি খ স্পেশাল"),
                                question = qObj.getString("question"),
                                options = opts,
                                correctIndex = qObj.optInt("correctIndex", 0).coerceIn(0, 3),
                                explanationOneLine = qObj.optString("explanationOneLine", "সঠিক উত্তরটি খাতায় নোট করে রাখো।")
                            )
                        )
                    }
                }

                if (parsedQuestions.isEmpty()) {
                    _uiState.update {
                        it.copy(aiGeneratorState = AiTaskState.Error("প্রশ্ন পার্স করা যায়নি। আবার চেষ্টা করো।"))
                    }
                    return@launch
                }

                val activeDayLabel = _uiState.value.routineDays.firstOrNull {
                    it.dayNumber == _uiState.value.selectedDayNumber
                }?.dateLabel ?: "AI স্পেশাল"

                val newExam = ModelTestExam(
                    id = "ai_exam_${System.currentTimeMillis()}",
                    title = title,
                    subtitle = "AI জেনারেটেড • $topicDescription • নেগেটিভ মার্কিং -০.২৫",
                    linkedDateLabel = activeDayLabel,
                    subject = subject,
                    durationMinutes = max(8, parsedQuestions.size),
                    cutMarkEstimate = parsedQuestions.size * 0.65,
                    isAiGenerated = true,
                    questions = parsedQuestions
                )

                val currentCustom = store.loadCustomAiTests()
                val updatedCustom = listOf(newExam) + currentCustom
                store.saveCustomAiTests(updatedCustom)

                _uiState.update { state ->
                    state.copy(
                        modelTests = updatedCustom + Du100MarkExamBank.tenFull100MarkDuTests + KhaSeedData.defaultModelTests,
                        aiGeneratorState = AiTaskState.Success("নতুন AI মডেল টেস্ট তৈরি হয়েছে!"),
                    )
                }
                startOmrExam(newExam, realOmrLock = true)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI MCQ generation timed out", e)
                _uiState.update {
                    it.copy(aiGeneratorState = AiTaskState.Error("সময় শেষ হয়েছে (Timeout)। আবার চেষ্টা করো।"))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI MCQ generation failed", e)
                _uiState.update {
                    it.copy(aiGeneratorState = AiTaskState.Error(e.localizedMessage ?: "AI প্রশ্ন তৈরি ব্যর্থ হয়েছে।"))
                }
            }
        }
    }

    fun clearAiGeneratorState() {
        _uiState.update { it.copy(aiGeneratorState = AiTaskState.Idle) }
    }

    fun setMistakeSubjectFilter(subject: KhaSubject?) {
        _uiState.update { it.copy(selectedMistakeFilter = subject) }
    }

    fun addManualMistakeNote(
        subject: KhaSubject,
        questionOrTopic: String,
        correctAnswer: String,
        oneLineNote: String
    ) {
        if (questionOrTopic.isBlank() || correctAnswer.isBlank()) return
        val newEntry = MistakeNoteEntry(
            id = UUID.randomUUID().toString(),
            subject = subject,
            question = questionOrTopic.trim(),
            userWrongAnswer = "প্র্যাকটিস বুক নোট",
            correctAnswer = correctAnswer.trim(),
            oneLineNote = if (oneLineNote.isNotBlank()) oneLineNote.trim() else "${questionOrTopic.trim()} → ${correctAnswer.trim()}",
            sourceLabel = "প্র্যাকটিস বুক / নিজস্ব নোট",
            timestampMillis = System.currentTimeMillis(),
            isMastered = false
        )
        val updated = listOf(newEntry) + _uiState.value.mistakeNotes
        store.saveMistakeNotes(updated)
        _uiState.update { it.copy(mistakeNotes = updated) }
    }

    fun toggleMistakeMastered(noteId: String) {
        val updated = _uiState.value.mistakeNotes.map { note ->
            if (note.id == noteId) note.copy(isMastered = !note.isMastered) else note
        }
        store.saveMistakeNotes(updated)
        _uiState.update { it.copy(mistakeNotes = updated) }
    }

    fun deleteMistakeNote(noteId: String) {
        val updated = _uiState.value.mistakeNotes.filterNot { it.id == noteId }
        store.saveMistakeNotes(updated)
        _uiState.update { it.copy(mistakeNotes = updated) }
    }

    fun selectWrittenPrompt(prompt: WrittenPromptItem) {
        writtenTimerJob?.cancel()
        _uiState.update {
            it.copy(
                activeWrittenSession = ActiveWrittenSession(
                    prompt = prompt,
                    draftText = "",
                    remainingSeconds = prompt.durationMinutes * 60,
                    isTimerRunning = false,
                    latestEvaluation = null
                ),
                aiWrittenEvalState = AiTaskState.Idle
            )
        }
    }

    fun updateWrittenDraft(text: String) {
        val session = _uiState.value.activeWrittenSession
        _uiState.update {
            it.copy(activeWrittenSession = session.copy(draftText = text))
        }
    }

    fun toggleWrittenTimer() {
        val session = _uiState.value.activeWrittenSession
        if (session.isTimerRunning) {
            writtenTimerJob?.cancel()
            _uiState.update {
                it.copy(activeWrittenSession = session.copy(isTimerRunning = false))
            }
        } else {
            _uiState.update {
                it.copy(activeWrittenSession = session.copy(isTimerRunning = true))
            }
            writtenTimerJob = viewModelScope.launch {
                while (true) {
                    delay(1000L)
                    val current = _uiState.value.activeWrittenSession
                    if (!current.isTimerRunning || current.remainingSeconds <= 0) {
                        _uiState.update {
                            it.copy(activeWrittenSession = current.copy(isTimerRunning = false))
                        }
                        break
                    }
                    _uiState.update {
                        it.copy(
                            activeWrittenSession = current.copy(
                                remainingSeconds = current.remainingSeconds - 1
                            )
                        )
                    }
                }
            }
        }
    }

    fun resetWrittenTimer() {
        writtenTimerJob?.cancel()
        val session = _uiState.value.activeWrittenSession
        _uiState.update {
            it.copy(
                activeWrittenSession = session.copy(
                    remainingSeconds = session.prompt.durationMinutes * 60,
                    isTimerRunning = false
                )
            )
        }
    }

    fun evaluateWrittenAnswerWithAi() {
        val session = _uiState.value.activeWrittenSession
        val studentText = session.draftText.trim()
        if (studentText.isBlank()) {
            _uiState.update {
                it.copy(aiWrittenEvalState = AiTaskState.Error("মূল্যায়নের আগে তোমার লিখিত উত্তরটি বক্সে লেখো।"))
            }
            return
        }

        writtenTimerJob?.cancel()
        val maxMarks = session.prompt.totalMarks
        _uiState.update {
            it.copy(
                activeWrittenSession = session.copy(isTimerRunning = false),
                aiWrittenEvalState = AiTaskState.Loading("ঢাবি ‘খ’ ইউনিট লিখিত মানদণ্ডে ($maxMarks নম্বরের মধ্যে) তোমার খাতা মূল্যায়ন করা হচ্ছে...")
            )
        }

        val evalPrompt = """
            You are a strict and encouraging Dhaka University 'Kha' Unit Written Exam Evaluator.
            Evaluate the student's written answer based on official DU Kha Unit written standards (clarity, grammar/spelling, lexical accuracy, and conciseness).
            
            Exam Topic: ${session.prompt.title} (${session.prompt.categoryBn})
            Maximum Marks: $maxMarks
            Instructions given to student: ${session.prompt.instructions}
            Student's Written Answer:
            "$studentText"
            
            Provide:
            1. scoreLabel (e.g., "${String.format(Locale.US, "%.1f", maxMarks * 0.78)} / $maxMarks")
            2. numericScore (a double between 0.0 and $maxMarks.0)
            3. strengths (in Bengali, what the student did well across Bangla/English written parts)
            4. corrections (in Bengali/English, specific grammar, spelling, or translation improvements needed)
            5. modelAnswer (a crisp, top-scoring DU Kha standard model answer for this prompt)
        """.trimIndent()

        viewModelScope.launch {
            try {
                val jsonString = runWithFallback(
                    primary = primaryWrittenModel,
                    fallback = fallbackWrittenModel
                ) { model ->
                    val buffer = StringBuilder()
                    model.generateContentStream(evalPrompt).collect { chunk ->
                        buffer.append(chunk.text.orEmpty())
                    }
                    buffer.toString()
                }

                if (jsonString.isBlank()) {
                    _uiState.update {
                        it.copy(aiWrittenEvalState = AiTaskState.Error("AI মূল্যায়ন খালি এসেছে। আবার চেষ্টা করো।"))
                    }
                    return@launch
                }

                val obj = JSONObject(jsonString)
                val numScore = obj.optDouble("numericScore", maxMarks * 0.75).coerceIn(0.0, maxMarks.toDouble())
                val record = WrittenAttemptRecord(
                    id = UUID.randomUUID().toString(),
                    promptId = session.prompt.id,
                    promptTitle = session.prompt.title,
                    userAnswerText = studentText,
                    aiScoreOutOfTen = obj.optString("scoreLabel", "${String.format(Locale.US, "%.1f", numScore)} / $maxMarks"),
                    numericScoreEarned = numScore,
                    maxMarks = maxMarks,
                    aiStrengths = obj.optString("strengths", "মূল ভাব ঠিক আছে।"),
                    aiCorrections = obj.optString("corrections", "বাক্য গঠনে আরও সংক্ষিপ্ত ও নির্ভুল হওয়া প্রয়োজন।"),
                    aiModelAnswer = obj.optString("modelAnswer", ""),
                    timestampMillis = System.currentTimeMillis()
                )

                val updatedHistory = listOf(record) + _uiState.value.writtenAttempts
                store.saveWrittenAttempts(updatedHistory)

                _uiState.update { state ->
                    state.copy(
                        writtenAttempts = updatedHistory,
                        activeWrittenSession = state.activeWrittenSession.copy(
                            latestEvaluation = record
                        ),
                        aiWrittenEvalState = AiTaskState.Success("খাতা মূল্যায়ন সম্পন্ন হয়েছে!")
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI written evaluation timed out", e)
                _uiState.update {
                    it.copy(aiWrittenEvalState = AiTaskState.Error("মূল্যায়নের সময় শেষ হয়েছে (Timeout)। আবার চেষ্টা করো।"))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI written evaluation failed", e)
                _uiState.update {
                    it.copy(aiWrittenEvalState = AiTaskState.Error(e.localizedMessage ?: "খাতা মূল্যায়ন ব্যর্থ হয়েছে।"))
                }
            }
        }
    }
}
