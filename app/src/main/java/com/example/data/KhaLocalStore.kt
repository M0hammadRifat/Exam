package com.example.data

import android.content.Context
import com.example.model.ExamAttemptRecord
import com.example.model.KhaSubject
import com.example.model.McqQuestion
import com.example.model.MistakeNoteEntry
import com.example.model.ModelTestExam
import com.example.model.WrittenAttemptRecord
import org.json.JSONArray
import org.json.JSONObject

class KhaLocalStore(context: Context) {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences("du_kha_2026_store", Context.MODE_PRIVATE)

    fun loadCompletedRoutineDays(): Set<Int> {
        val raw = prefs.getStringSet("completed_days", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun saveCompletedRoutineDays(days: Set<Int>) {
        val strSet = days.map { it.toString() }.toSet()
        prefs.edit().putStringSet("completed_days", strSet).apply()
        ConvexSyncClient.pushStateAsync(appContext, "completed_days", JSONArray(days.toList()).toString())
    }

    fun loadCompletedSlotsForDay(dayNumber: Int): Set<String> {
        return prefs.getStringSet("completed_slots_day_$dayNumber", emptySet()) ?: emptySet()
    }

    fun saveCompletedSlotsForDay(dayNumber: Int, slots: Set<String>) {
        prefs.edit().putStringSet("completed_slots_day_$dayNumber", slots).apply()
    }

    fun loadSelectedActiveDay(): Int {
        return prefs.getInt("active_day_number", 1)
    }

    fun saveSelectedActiveDay(dayNumber: Int) {
        prefs.edit().putInt("active_day_number", dayNumber).apply()
    }

    fun loadMistakeNotes(): List<MistakeNoteEntry> {
        val jsonStr = prefs.getString("mistake_notes_json", null)
        if (jsonStr.isNullOrBlank()) {
            val initial = listOf(
                MistakeNoteEntry(
                    id = "seed_mistake_1",
                    subject = KhaSubject.ENGLISH,
                    question = "Consist of vs Consist in পার্থক্য",
                    userWrongAnswer = "Consist in ten members",
                    correctAnswer = "Consist of = গঠিত হওয়া; Consist in = নিহিত থাকা",
                    oneLineNote = "১৮ ডিসেম্বর রিভিশন: Consist of (members/parts), Consist in (happiness/integrity)।",
                    sourceLabel = "প্র্যাকটিস বুক • ইংরেজি ২য় পত্র",
                    timestampMillis = System.currentTimeMillis() - 3600_000L,
                    isMastered = false
                ),
                MistakeNoteEntry(
                    id = "seed_mistake_2",
                    subject = KhaSubject.BANGLA,
                    question = "‘অপরিচিতা’ গল্পে অনুপমের মামার বয়সের পার্থক্য",
                    userWrongAnswer = "৪ বছরের বড়",
                    correctAnswer = "প্রায় ছয় বছরের বড়",
                    oneLineNote = "১৮ ডিসেম্বর রিভিশন: অনুপমের মামা অনুপমের চেয়ে প্রায় ৬ বছরের বড়; বিয়ের সময় অনুপমের বয়স ২৩, কল্যাণীর ১৫।",
                    sourceLabel = "মডেল টেস্ট • বাংলা ১ম পত্র",
                    timestampMillis = System.currentTimeMillis() - 7200_000L,
                    isMastered = false
                )
            )
            saveMistakeNotes(initial)
            return initial
        }
        return try {
            val arr = JSONArray(jsonStr)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                MistakeNoteEntry(
                    id = obj.getString("id"),
                    subject = KhaSubject.entries.firstOrNull { it.name == obj.optString("subject") } ?: KhaSubject.MIXED,
                    question = obj.getString("question"),
                    userWrongAnswer = obj.optString("userWrongAnswer", ""),
                    correctAnswer = obj.getString("correctAnswer"),
                    oneLineNote = obj.getString("oneLineNote"),
                    sourceLabel = obj.optString("sourceLabel", "মডেল টেস্ট"),
                    timestampMillis = obj.optLong("timestampMillis", System.currentTimeMillis()),
                    isMastered = obj.optBoolean("isMastered", false)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveMistakeNotes(notes: List<MistakeNoteEntry>) {
        val arr = JSONArray()
        notes.forEach { note ->
            val obj = JSONObject().apply {
                put("id", note.id)
                put("subject", note.subject.name)
                put("question", note.question)
                put("userWrongAnswer", note.userWrongAnswer)
                put("correctAnswer", note.correctAnswer)
                put("oneLineNote", note.oneLineNote)
                put("sourceLabel", note.sourceLabel)
                put("timestampMillis", note.timestampMillis)
                put("isMastered", note.isMastered)
            }
            arr.put(obj)
        }
        val jsonStr = arr.toString()
        prefs.edit().putString("mistake_notes_json", jsonStr).apply()
        ConvexSyncClient.pushStateAsync(appContext, "mistake_notes_json", jsonStr)
    }

    fun loadExamAttempts(): List<ExamAttemptRecord> {
        val jsonStr = prefs.getString("exam_attempts_json", null) ?: return emptyList()
        return try {
            val arr = JSONArray(jsonStr)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                val answersObj = obj.optJSONObject("selectedAnswers")
                val answersMap = mutableMapOf<String, Int>()
                if (answersObj != null) {
                    val keys = answersObj.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        answersMap[k] = answersObj.getInt(k)
                    }
                }
                ExamAttemptRecord(
                    id = obj.getString("id"),
                    testId = obj.getString("testId"),
                    testTitle = obj.getString("testTitle"),
                    timestampMillis = obj.getLong("timestampMillis"),
                    totalQuestions = obj.getInt("totalQuestions"),
                    correctCount = obj.getInt("correctCount"),
                    wrongCount = obj.getInt("wrongCount"),
                    skippedCount = obj.getInt("skippedCount"),
                    positiveMarks = obj.getDouble("positiveMarks"),
                    negativePenalty = obj.getDouble("negativePenalty"),
                    netScore = obj.getDouble("netScore"),
                    timeTakenSeconds = obj.optInt("timeTakenSeconds", 0),
                    selectedAnswers = answersMap,
                    isFull100MarkDuTest = obj.optBoolean("isFull100MarkDuTest", false),
                    banglaNetScore = obj.optDouble("banglaNetScore", 0.0),
                    englishNetScore = obj.optDouble("englishNetScore", 0.0),
                    gkNetScore = obj.optDouble("gkNetScore", 0.0),
                    passedBanglaMin = obj.optBoolean("passedBanglaMin", true),
                    passedEnglishMin = obj.optBoolean("passedEnglishMin", true),
                    passedGkMin = obj.optBoolean("passedGkMin", true),
                    passedOverallMcqMin = obj.optBoolean("passedOverallMcqMin", true),
                    pairedWrittenPromptId = obj.optString("pairedWrittenPromptId", "").takeIf { it.isNotBlank() }
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveExamAttempts(attempts: List<ExamAttemptRecord>) {
        val arr = JSONArray()
        attempts.forEach { rec ->
            val answersObj = JSONObject()
            rec.selectedAnswers.forEach { (k, v) -> answersObj.put(k, v) }
            val obj = JSONObject().apply {
                put("id", rec.id)
                put("testId", rec.testId)
                put("testTitle", rec.testTitle)
                put("timestampMillis", rec.timestampMillis)
                put("totalQuestions", rec.totalQuestions)
                put("correctCount", rec.correctCount)
                put("wrongCount", rec.wrongCount)
                put("skippedCount", rec.skippedCount)
                put("positiveMarks", rec.positiveMarks)
                put("negativePenalty", rec.negativePenalty)
                put("netScore", rec.netScore)
                put("timeTakenSeconds", rec.timeTakenSeconds)
                put("selectedAnswers", answersObj)
                put("isFull100MarkDuTest", rec.isFull100MarkDuTest)
                put("banglaNetScore", rec.banglaNetScore)
                put("englishNetScore", rec.englishNetScore)
                put("gkNetScore", rec.gkNetScore)
                put("passedBanglaMin", rec.passedBanglaMin)
                put("passedEnglishMin", rec.passedEnglishMin)
                put("passedGkMin", rec.passedGkMin)
                put("passedOverallMcqMin", rec.passedOverallMcqMin)
                put("pairedWrittenPromptId", rec.pairedWrittenPromptId ?: "")
            }
            arr.put(obj)
        }
        prefs.edit().putString("exam_attempts_json", arr.toString()).apply()
    }

    fun loadCustomAiTests(): List<ModelTestExam> {
        val jsonStr = prefs.getString("custom_ai_tests_json", null) ?: return emptyList()
        return try {
            val arr = JSONArray(jsonStr)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                val qArr = obj.getJSONArray("questions")
                val questions = (0 until qArr.length()).map { qIdx ->
                    val qObj = qArr.getJSONObject(qIdx)
                    val optArr = qObj.getJSONArray("options")
                    val opts = (0 until optArr.length()).map { optArr.getString(it) }
                    McqQuestion(
                        id = qObj.getString("id"),
                        subject = KhaSubject.entries.firstOrNull { it.name == qObj.optString("subject") } ?: KhaSubject.MIXED,
                        topicTag = qObj.optString("topicTag", "AI Model Test"),
                        question = qObj.getString("question"),
                        options = opts,
                        correctIndex = qObj.getInt("correctIndex"),
                        explanationOneLine = qObj.getString("explanationOneLine")
                    )
                }
                ModelTestExam(
                    id = obj.getString("id"),
                    title = obj.getString("title"),
                    subtitle = obj.getString("subtitle"),
                    linkedDateLabel = obj.optString("linkedDateLabel", "AI টেস্ট"),
                    subject = KhaSubject.entries.firstOrNull { it.name == obj.optString("subject") } ?: KhaSubject.MIXED,
                    durationMinutes = obj.getInt("durationMinutes"),
                    cutMarkEstimate = obj.optDouble("cutMarkEstimate", questions.size * 0.65),
                    isAiGenerated = true,
                    questions = questions
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveCustomAiTests(tests: List<ModelTestExam>) {
        val arr = JSONArray()
        tests.forEach { exam ->
            val qArr = JSONArray()
            exam.questions.forEach { q ->
                val optArr = JSONArray()
                q.options.forEach { optArr.put(it) }
                val qObj = JSONObject().apply {
                    put("id", q.id)
                    put("subject", q.subject.name)
                    put("topicTag", q.topicTag)
                    put("question", q.question)
                    put("options", optArr)
                    put("correctIndex", q.correctIndex)
                    put("explanationOneLine", q.explanationOneLine)
                }
                qArr.put(qObj)
            }
            val obj = JSONObject().apply {
                put("id", exam.id)
                put("title", exam.title)
                put("subtitle", exam.subtitle)
                put("linkedDateLabel", exam.linkedDateLabel)
                put("subject", exam.subject.name)
                put("durationMinutes", exam.durationMinutes)
                put("cutMarkEstimate", exam.cutMarkEstimate)
                put("questions", qArr)
            }
            arr.put(obj)
        }
        prefs.edit().putString("custom_ai_tests_json", arr.toString()).apply()
    }

    fun loadWrittenAttempts(): List<WrittenAttemptRecord> {
        val jsonStr = prefs.getString("written_attempts_json", null) ?: return emptyList()
        return try {
            val arr = JSONArray(jsonStr)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                WrittenAttemptRecord(
                    id = obj.getString("id"),
                    promptId = obj.getString("promptId"),
                    promptTitle = obj.getString("promptTitle"),
                    userAnswerText = obj.getString("userAnswerText"),
                    aiScoreOutOfTen = obj.getString("aiScoreOutOfTen"),
                    numericScoreEarned = obj.optDouble("numericScoreEarned", 0.0),
                    maxMarks = obj.optInt("maxMarks", 10),
                    aiStrengths = obj.getString("aiStrengths"),
                    aiCorrections = obj.getString("aiCorrections"),
                    aiModelAnswer = obj.getString("aiModelAnswer"),
                    timestampMillis = obj.getLong("timestampMillis")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveWrittenAttempts(attempts: List<WrittenAttemptRecord>) {
        val arr = JSONArray()
        attempts.forEach { rec ->
            val obj = JSONObject().apply {
                put("id", rec.id)
                put("promptId", rec.promptId)
                put("promptTitle", rec.promptTitle)
                put("userAnswerText", rec.userAnswerText)
                put("aiScoreOutOfTen", rec.aiScoreOutOfTen)
                put("numericScoreEarned", rec.numericScoreEarned)
                put("maxMarks", rec.maxMarks)
                put("aiStrengths", rec.aiStrengths)
                put("aiCorrections", rec.aiCorrections)
                put("aiModelAnswer", rec.aiModelAnswer)
                put("timestampMillis", rec.timestampMillis)
            }
            arr.put(obj)
        }
        prefs.edit().putString("written_attempts_json", arr.toString()).apply()
    }
}
