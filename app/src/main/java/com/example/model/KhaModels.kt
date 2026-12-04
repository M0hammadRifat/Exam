package com.example.model

enum class StudyPhase(val labelBn: String, val badgeText: String, val colorHex: Long) {
    A_TO_Z_TOUCH("এ টু জেড টাচ", "Phase 1 • A-to-Z Touch", 0xFF1B2A4A),
    SUPER_REVISION("সুপার রিভিশন", "Phase 2 • Super Revision", 0xFF0E7490),
    MASTER_REVISION("মাস্টার রিভিশন", "Phase 3 • Master Revision", 0xFF9E1B32),
    PRACTICE_BOOK("প্র্যাকটিস বুক", "Phase 4 • Practice Book", 0xFF6D28D9),
    FINAL_REVISION("ফাইনাল রিভিশন", "Phase 5 • Final Revision", 0xFF1E7E5A)
}

enum class KhaSubject(val titleBn: String, val shortCode: String) {
    BANGLA("বাংলা (Bangla)", "BN"),
    ENGLISH("ইংরেজি (English)", "EN"),
    GK("সাধারণ জ্ঞান (GK)", "GK"),
    MIXED("পূর্ণাঙ্গ খ ইউনিট (Full Kha)", "ALL")
}

data class RoutineDay(
    val dayNumber: Int,
    val dateLabel: String,
    val isoDate: String,
    val phase: StudyPhase,
    val mainFocus: String,
    val writtenAndRecent: String,
    val practiceAndModelTest: String,
    val linkedTestId: String?,
    val linkedWrittenPromptId: String,
    val isExamFreeDay: Boolean = false
)

data class DailySlotItem(
    val id: String,
    val timeLabel: String,
    val durationLabel: String,
    val title: String,
    val description: String
)

data class GoldenRule(
    val number: Int,
    val title: String,
    val detail: String
)

data class McqQuestion(
    val id: String,
    val subject: KhaSubject,
    val topicTag: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationOneLine: String
)

data class ModelTestExam(
    val id: String,
    val title: String,
    val subtitle: String,
    val linkedDateLabel: String,
    val subject: KhaSubject,
    val durationMinutes: Int,
    val negativeMarkPerWrong: Double = 0.25,
    val cutMarkEstimate: Double,
    val isAiGenerated: Boolean = false,
    val isFull100MarkDuTest: Boolean = false,
    val totalExamMarks: Int = 60,
    val writtenPartMarks: Int = 0,
    val pairedWrittenPromptId: String? = null,
    val questions: List<McqQuestion>
)

data class ExamAttemptRecord(
    val id: String,
    val testId: String,
    val testTitle: String,
    val timestampMillis: Long,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val skippedCount: Int,
    val positiveMarks: Double,
    val negativePenalty: Double,
    val netScore: Double,
    val timeTakenSeconds: Int,
    val selectedAnswers: Map<String, Int>,
    val isFull100MarkDuTest: Boolean = false,
    val banglaNetScore: Double = 0.0,
    val englishNetScore: Double = 0.0,
    val gkNetScore: Double = 0.0,
    val passedBanglaMin: Boolean = true,
    val passedEnglishMin: Boolean = true,
    val passedGkMin: Boolean = true,
    val passedOverallMcqMin: Boolean = true,
    val pairedWrittenPromptId: String? = null
)

data class MistakeNoteEntry(
    val id: String,
    val subject: KhaSubject,
    val question: String,
    val userWrongAnswer: String,
    val correctAnswer: String,
    val oneLineNote: String,
    val sourceLabel: String,
    val timestampMillis: Long,
    val isMastered: Boolean = false
)

data class WrittenPromptItem(
    val id: String,
    val dateLabel: String,
    val categoryBn: String,
    val title: String,
    val instructions: String,
    val durationMinutes: Int,
    val totalMarks: Int,
    val sampleKeyPoints: List<String>,
    val isFull40MarkDuWritten: Boolean = false,
    val pairedMcqTestId: String? = null
)

data class WrittenAttemptRecord(
    val id: String,
    val promptId: String,
    val promptTitle: String,
    val userAnswerText: String,
    val aiScoreOutOfTen: String,
    val numericScoreEarned: Double = 0.0,
    val maxMarks: Int = 10,
    val aiStrengths: String,
    val aiCorrections: String,
    val aiModelAnswer: String,
    val timestampMillis: Long
)
