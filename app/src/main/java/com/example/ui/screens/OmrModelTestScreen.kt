package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.KhaSubject
import com.example.model.McqQuestion
import com.example.model.ModelTestExam
import com.example.ui.theme.CurzonCrimson
import com.example.ui.theme.MeritEmerald
import com.example.ui.theme.PenaltyRed
import com.example.ui.theme.SenateNavy
import com.example.ui.theme.WarningAmber
import com.example.viewmodel.ActiveOmrSession
import com.example.viewmodel.AiTaskState
import com.example.viewmodel.KhaAppUiState
import java.util.Locale
import kotlinx.coroutines.launch

@Composable
fun OmrModelTestScreen(
    uiState: KhaAppUiState,
    onStartExam: (ModelTestExam, Boolean) -> Unit,
    onSelectBubble: (String, Int) -> Unit,
    onToggleLockMode: () -> Unit,
    onSubmitExam: () -> Unit,
    onCloseSession: () -> Unit,
    onGenerateAiTest: (KhaSubject, String) -> Unit,
    onDismissAiStatus: () -> Unit,
    onOpenMistakeNotebook: () -> Unit,
    onLaunchPairedWrittenPart: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSession = uiState.activeOmrSession
    if (activeSession != null) {
        BackHandler {
            onCloseSession()
        }
        LiveOmrExamView(
            session = activeSession,
            onSelectBubble = onSelectBubble,
            onToggleLockMode = onToggleLockMode,
            onSubmitExam = onSubmitExam,
            onCloseSession = onCloseSession,
            onOpenMistakeNotebook = onOpenMistakeNotebook,
            onLaunchPairedWrittenPart = onLaunchPairedWrittenPart,
            modifier = modifier
        )
    } else {
        ModelTestCatalogView(
            uiState = uiState,
            onStartExam = onStartExam,
            onGenerateAiTest = onGenerateAiTest,
            onDismissAiStatus = onDismissAiStatus,
            onLaunchPairedWrittenPart = onLaunchPairedWrittenPart,
            modifier = modifier
        )
    }
}

private enum class CatalogFilterMode(val labelBn: String) {
    DU_100_MARK("১০০ নম্বরের ঢাবি টেস্ট (১০টি)"),
    ALL("সব টেস্ট"),
    ROUTINE_TESTS("১৫ দিনের রুটিন টেস্ট"),
    BANGLA("বাংলা"),
    ENGLISH("ইংরেজি"),
    GK("সাধারণ জ্ঞান")
}

@Composable
private fun ModelTestCatalogView(
    uiState: KhaAppUiState,
    onStartExam: (ModelTestExam, Boolean) -> Unit,
    onGenerateAiTest: (KhaSubject, String) -> Unit,
    onDismissAiStatus: () -> Unit,
    onLaunchPairedWrittenPart: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var filterMode by remember { mutableStateOf(CatalogFilterMode.DU_100_MARK) }
    var showAiGeneratorModal by remember { mutableStateOf(false) }
    var aiTargetSubject by remember { mutableStateOf(KhaSubject.MIXED) }
    var aiCustomTopic by remember { mutableStateOf("") }

    val filteredTests = remember(uiState.modelTests, filterMode) {
        when (filterMode) {
            CatalogFilterMode.DU_100_MARK -> uiState.modelTests.filter { it.isFull100MarkDuTest }
            CatalogFilterMode.ALL -> uiState.modelTests
            CatalogFilterMode.ROUTINE_TESTS -> uiState.modelTests.filter { !it.isFull100MarkDuTest }
            CatalogFilterMode.BANGLA -> uiState.modelTests.filter { it.subject == KhaSubject.BANGLA }
            CatalogFilterMode.ENGLISH -> uiState.modelTests.filter { it.subject == KhaSubject.ENGLISH }
            CatalogFilterMode.GK -> uiState.modelTests.filter { it.subject == KhaSubject.GK }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("model_test_catalog_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Official DU Kha 100-Mark Exam Standard Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SenateNavy
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = CurzonCrimson,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "DU Standard • ১০০ নম্বর (৬০ MCQ + ৪০ লিখিত)",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "মোট টেস্ট: ${uiState.modelTests.size}টি",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }

                    Text(
                        text = "ঢাবি ‘খ’ ইউনিট ১০০ নম্বরের ফাইনাল মডেল টেস্ট ও OMR শিট",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = "• ১ম অংশ (OMR MCQ - ৬০ নম্বর, ৪৫ মিনিট): বাংলা ১৫ (পাস ৫), ইংরেজি ১৫ (পাস ৫), জিকে ৩০ (পাস ১০), মোট পাস ২৪ • নেগেটিভ মার্কিং -০.২৫\n• ২য় অংশ (লিখিত - ৪০ নম্বর, ৪৫ মিনিট): বাংলা ২০ (পাস ৫) + ইংরেজি ২০ (পাস ৫), মোট পাস ১১",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )

                    Button(
                        onClick = { showAiGeneratorModal = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_ai_test_generator_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CurzonCrimson
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Generate AI Model Test",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "নতুন AI মডেল টেস্ট তৈরি করো (Gemini)")
                    }
                }
            }
        }

        // AI Generation Status Banner
        when (val aiState = uiState.aiGeneratorState) {
            is AiTaskState.Loading -> {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                            Text(
                                text = aiState.statusText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }
            is AiTaskState.Error -> {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = aiState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(onClick = onDismissAiStatus) {
                                Text("বন্ধ করো")
                            }
                        }
                    }
                }
            }
            else -> Unit
        }

        // 2. Filter Chips (Defaulting to the 10 Full 100-Mark DU Standard Tests)
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CatalogFilterMode.entries) { mode ->
                    FilterChip(
                        selected = filterMode == mode,
                        onClick = { filterMode = mode },
                        label = { Text(mode.labelBn) },
                        modifier = Modifier.testTag("filter_mode_${mode.name}")
                    )
                }
            }
        }

        // 3. Recent Exam Score Summary
        if (uiState.examAttempts.isNotEmpty()) {
            item {
                val latest = uiState.examAttempts.first()
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MeritEmerald.copy(alpha = 0.12f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "Last attempt",
                                tint = MeritEmerald
                            )
                            Column {
                                Text(
                                    text = "সর্বশেষ MCQ স্কোর: ${String.format(Locale.US, "%.2f", latest.netScore)} / ${latest.totalQuestions}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MeritEmerald
                                )
                                Text(
                                    text = "${latest.testTitle} • সঠিক: ${latest.correctCount}, ভুল: ${latest.wrongCount} (-${String.format(Locale.US, "%.2f", latest.negativePenalty)})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. List of Model Tests
        items(filteredTests, key = { it.id }) { exam ->
            ModelTestExamCard(
                exam = exam,
                onStartExam = { onStartExam(exam, true) },
                onStartWrittenPart = {
                    exam.pairedWrittenPromptId?.let { onLaunchPairedWrittenPart(it) }
                }
            )
        }
    }

    if (showAiGeneratorModal) {
        AlertDialog(
            onDismissRequest = { showAiGeneratorModal = false },
            title = {
                Text(
                    text = "নতুন AI মডেল টেস্ট তৈরি করো",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "যেকোনো অধ্যায় বা ১৫ দিনের রুটিনের টপিক লিখে ঢাবি ‘খ’ ইউনিট মানের নতুন OMR টেস্ট তৈরি করো:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(KhaSubject.entries) { subj ->
                            FilterChip(
                                selected = aiTargetSubject == subj,
                                onClick = { aiTargetSubject = subj },
                                label = { Text(subj.shortCode) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = aiCustomTopic,
                        onValueChange = { aiCustomTopic = it },
                        label = { Text("টপিক (যেমন: সমাস, বাগধারা, Preposition, সাম্প্রতিক জিকে)") },
                        placeholder = { Text("ফাঁকা রাখলে আজকের রুটিনের টপিক নেওয়া হবে") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_test_topic_input"),
                        singleLine = false,
                        maxLines = 2
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showAiGeneratorModal = false
                        onGenerateAiTest(aiTargetSubject, aiCustomTopic)
                    },
                    modifier = Modifier.testTag("confirm_generate_ai_test_btn")
                ) {
                    Text("প্রশ্ন তৈরি ও পরীক্ষা শুরু")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAiGeneratorModal = false }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
private fun ModelTestExamCard(
    exam: ModelTestExam,
    onStartExam: () -> Unit,
    onStartWrittenPart: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = if (exam.isFull100MarkDuTest) CurzonCrimson else MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = if (exam.isFull100MarkDuTest) "DU 100 Marks (60+40)" else exam.linkedDateLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (exam.isFull100MarkDuTest) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (exam.isAiGenerated) {
                        Surface(
                            color = MeritEmerald.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "AI Generated",
                                style = MaterialTheme.typography.labelMedium,
                                color = MeritEmerald,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Text(
                    text = if (exam.isFull100MarkDuTest) {
                        "৬০ MCQ (৪৫ মি.) + ৪০ লিখিত (৪৫ মি.)"
                    } else {
                        "${exam.questions.size} প্রশ্ন • ${exam.durationMinutes} মিনিট"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = exam.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = exam.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (exam.isFull100MarkDuTest) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "মানবণ্টন: বাংলা ১৫ (১–১৫) • ইংরেজি ১৫ (১৬–৩০) • সাধারণ জ্ঞান ৩০ (৩১–৬০) = ৬০ OMR + ৪০ লিখিত = ১০০ নম্বর",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onStartExam,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("start_exam_${exam.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (exam.isFull100MarkDuTest) "১ম অংশ: ৬০ MCQ (৪৫মি.)" else "OMR পরীক্ষা দাও")
                }

                if (exam.isFull100MarkDuTest && exam.pairedWrittenPromptId != null) {
                    FilledTonalButton(
                        onClick = onStartWrittenPart,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("start_paired_written_${exam.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.EditNote,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("২য় অংশ: ৪০ লিখিত (৪৫মি.)")
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveOmrExamView(
    session: ActiveOmrSession,
    onSelectBubble: (String, Int) -> Unit,
    onToggleLockMode: () -> Unit,
    onSubmitExam: () -> Unit,
    onCloseSession: () -> Unit,
    onOpenMistakeNotebook: () -> Unit,
    onLaunchPairedWrittenPart: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val minutes = session.remainingSeconds / 60
    val seconds = session.remainingSeconds % 60
    val timeFormatted = String.format(Locale.US, "%02d:%02d", minutes, seconds)
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = modifier.fillMaxSize()) {
        // Pinned OMR Exam Top Bar with Live Timer & Answered Counter
        Surface(
            color = SenateNavy,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        IconButton(onClick = onCloseSession) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to test list",
                                tint = Color.White
                            )
                        }
                        Column {
                            Text(
                                text = session.exam.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                maxLines = 1
                            )
                            Text(
                                text = "পূরণকৃত OMR: ${session.selectedAnswers.size}/${session.exam.questions.size} • নেগেটিভ: -0.25",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }

                    // Digital Countdown Clock Pill
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (session.remainingSeconds < 180 && !session.isSubmitted) CurzonCrimson else Color.White.copy(alpha = 0.16f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Timer,
                                contentDescription = "Exam timer",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (session.isSubmitted) "DONE" else timeFormatted,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                // Quick Section Jump Bar for 60-Question Official DU Kha Tests (Bangla 1-15, English 16-30, GK 31-60)
                if (session.exam.questions.size >= 60) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SectionJumpButton(
                            label = "বাংলা (১–১৫)",
                            onClick = {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(if (session.isSubmitted) 1 else 0)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        SectionJumpButton(
                            label = "ইংরেজি (১৬–৩০)",
                            onClick = {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(if (session.isSubmitted) 16 else 15)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        SectionJumpButton(
                            label = "জিকে (৩১–৬০)",
                            onClick = {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(if (session.isSubmitted) 31 else 30)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Real OMR Pen Lock Toggle Row
                if (!session.isSubmitted) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (session.realOmrLockMode) Icons.Default.Lock else Icons.Default.LockOpen,
                                contentDescription = "OMR Lock Mode",
                                tint = Color.White.copy(alpha = 0.85f),
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (session.realOmrLockMode) {
                                    "আসল OMR লক মোড (বৃত্ত ভরাট করলে আর পরিবর্তন করা যাবে না)"
                                } else {
                                    "প্র্যাকটিস মোড (উত্তর পরিবর্তন করা যাবে)"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        Switch(
                            checked = session.realOmrLockMode,
                            onCheckedChange = { onToggleLockMode() }
                        )
                    }
                }
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (session.isSubmitted && session.resultRecord != null) {
                item {
                    OmrScoreResultCard(
                        session = session,
                        onOpenMistakeNotebook = onOpenMistakeNotebook,
                        onLaunchPairedWrittenPart = onLaunchPairedWrittenPart,
                        onRetake = { onCloseSession() }
                    )
                }
            }

            itemsIndexed(session.exam.questions, key = { _, q -> q.id }) { index, question ->
                val selectedOption = session.selectedAnswers[question.id]
                OmrQuestionBubbleCard(
                    questionNumber = index + 1,
                    question = question,
                    selectedIndex = selectedOption,
                    isSubmitted = session.isSubmitted,
                    onSelectOption = { optIdx -> onSelectBubble(question.id, optIdx) }
                )
            }

            if (!session.isSubmitted) {
                item {
                    Button(
                        onClick = onSubmitExam,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("submit_omr_sheet_btn"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CurzonCrimson)
                    ) {
                        Text(
                            text = "OMR শিট জমা দাও ও ঢাবি স্ট্যান্ডার্ড ফলাফল দেখো",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionJumpButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() },
        color = Color.White.copy(alpha = 0.14f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Box(
            modifier = Modifier.padding(vertical = 6.dp, horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun OmrScoreResultCard(
    session: ActiveOmrSession,
    onOpenMistakeNotebook: () -> Unit,
    onLaunchPairedWrittenPart: (String) -> Unit,
    onRetake: () -> Unit
) {
    val rec = session.resultRecord ?: return
    val passedCutMark = rec.netScore >= session.exam.cutMarkEstimate

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (rec.passedOverallMcqMin) MeritEmerald.copy(alpha = 0.16f) else PenaltyRed.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = when {
                            rec.isFull100MarkDuTest && rec.passedOverallMcqMin && passedCutMark -> "ঢাবি পাস ও মেরিট কাট মার্ক অর্জিত ✓"
                            rec.isFull100MarkDuTest && rec.passedOverallMcqMin -> "MCQ পাস অর্জিত (লিখিত ৪০ বাকি) ✓"
                            rec.isFull100MarkDuTest && !rec.passedOverallMcqMin -> "বিষয়ভিত্তিক বা মোট পাস মার্ক (২৪) অপূর্ণ"
                            passedCutMark -> "কাট মার্ক অর্জিত ✓"
                            else -> "আরও রিভিশন প্রয়োজন"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = if (rec.passedOverallMcqMin) MeritEmerald else PenaltyRed,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "কাট মার্ক: ${String.format(Locale.US, "%.2f", session.exam.cutMarkEstimate)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "MCQ নেট স্কোর: ${String.format(Locale.US, "%.2f", rec.netScore)} / ${rec.totalQuestions}",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            // Official DU Kha Subject-Wise Pass Breakdown for 60-Question Tests
            if (rec.isFull100MarkDuTest) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "ঢাবি ‘খ’ বিষয়ভিত্তিক পাস যাচাই (বাংলা ৫, ইংরেজি ৫, জিকে ১০, মোট ২৪):",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            SubjectPassBadge(
                                subjectName = "বাংলা (১৫)",
                                score = rec.banglaNetScore,
                                minPass = 5.0,
                                passed = rec.passedBanglaMin
                            )
                            SubjectPassBadge(
                                subjectName = "ইংরেজি (১৫)",
                                score = rec.englishNetScore,
                                minPass = 5.0,
                                passed = rec.passedEnglishMin
                            )
                            SubjectPassBadge(
                                subjectName = "জিকে (৩০)",
                                score = rec.gkNetScore,
                                minPass = 10.0,
                                passed = rec.passedGkMin
                            )
                        }
                    }
                }
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ScoreStatColumn(
                    label = "সঠিক (+1.0)",
                    value = "${rec.correctCount}টি",
                    subValue = "+${String.format(Locale.US, "%.2f", rec.positiveMarks)}",
                    color = MeritEmerald
                )
                ScoreStatColumn(
                    label = "ভুল (-0.25)",
                    value = "${rec.wrongCount}টি",
                    subValue = "-${String.format(Locale.US, "%.2f", rec.negativePenalty)}",
                    color = PenaltyRed
                )
                ScoreStatColumn(
                    label = "স্কিপড (0.0)",
                    value = "${rec.skippedCount}টি",
                    subValue = "0.00",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (rec.wrongCount > 0) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                ) {
                    Text(
                        text = "জরুরি নিয়ম ১ অনুযায়ী তোমার ${rec.wrongCount}টি ভুল উত্তর এক লাইনের ব্যাখ্যাসহ ‘ভুল প্রশ্নের খাতায়’ সংরক্ষণ করা হয়েছে।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            // Direct Transition to Part B: 40-Mark Written Exam (45 Minutes)
            val pairedWrittenId = session.exam.pairedWrittenPromptId
            if (session.exam.isFull100MarkDuTest && pairedWrittenId != null) {
                Button(
                    onClick = { onLaunchPairedWrittenPart(pairedWrittenId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("proceed_to_40_mark_written_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SenateNavy)
                ) {
                    Icon(
                        imageVector = Icons.Default.EditNote,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("২য় অংশ শুরু করো: ৪০ নম্বরের লিখিত পরীক্ষা (৪৫ মিনিট)")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onOpenMistakeNotebook,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("ভুল প্রশ্নের খাতা দেখো")
                }
                OutlinedButton(
                    onClick = onRetake,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("সব টেস্টের তালিকা")
                }
            }
        }
    }
}

@Composable
private fun SubjectPassBadge(
    subjectName: String,
    score: Double,
    minPass: Double,
    passed: Boolean
) {
    val badgeColor = if (passed) MeritEmerald else PenaltyRed
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = subjectName,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = String.format(Locale.US, "%.2f", score),
            style = MaterialTheme.typography.titleMedium,
            color = badgeColor
        )
        Text(
            text = if (passed) "পাস (≥${minPass.toInt()}) ✓" else "ফেল (<${minPass.toInt()}) ✗",
            style = MaterialTheme.typography.labelSmall,
            color = badgeColor
        )
    }
}

@Composable
private fun ScoreStatColumn(
    label: String,
    value: String,
    subValue: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = color
        )
        Text(
            text = subValue,
            style = MaterialTheme.typography.labelMedium,
            color = color
        )
    }
}

@Composable
private fun OmrQuestionBubbleCard(
    questionNumber: Int,
    question: McqQuestion,
    selectedIndex: Int?,
    isSubmitted: Boolean,
    onSelectOption: (Int) -> Unit
) {
    val optionLetters = listOf("A", "B", "C", "D")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "প্রশ্ন $questionNumber • ${question.topicTag}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                if (isSubmitted) {
                    val statusText = when (selectedIndex) {
                        null -> "Skipped (0.00)"
                        question.correctIndex -> "+1.00 সঠিক"
                        else -> "-0.25 ভুল"
                    }
                    val statusColor = when (selectedIndex) {
                        null -> MaterialTheme.colorScheme.onSurfaceVariant
                        question.correctIndex -> MeritEmerald
                        else -> PenaltyRed
                    }
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.labelMedium,
                        color = statusColor
                    )
                }
            }

            Text(
                text = question.question,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            question.options.forEachIndexed { idx, optText ->
                val isSelected = selectedIndex == idx
                val isCorrectOption = question.correctIndex == idx

                val rowBg = when {
                    isSubmitted && isCorrectOption -> MeritEmerald.copy(alpha = 0.14f)
                    isSubmitted && isSelected && !isCorrectOption -> PenaltyRed.copy(alpha = 0.14f)
                    isSelected -> CurzonCrimson.copy(alpha = 0.12f)
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                }

                val bubbleFill = when {
                    isSubmitted && isCorrectOption -> MeritEmerald
                    isSubmitted && isSelected && !isCorrectOption -> PenaltyRed
                    isSelected -> Color(0xFF171C26)
                    else -> Color.Transparent
                }

                val bubbleBorder = when {
                    isSubmitted && isCorrectOption -> MeritEmerald
                    isSubmitted && isSelected && !isCorrectOption -> PenaltyRed
                    isSelected -> Color(0xFF171C26)
                    else -> CurzonCrimson
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(enabled = !isSubmitted) { onSelectOption(idx) }
                        .testTag("omr_bubble_${question.id}_$idx"),
                    shape = RoundedCornerShape(12.dp),
                    color = rowBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(bubbleFill)
                                .border(1.8.dp, bubbleBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = optionLetters.getOrElse(idx) { "A" },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected || (isSubmitted && isCorrectOption)) {
                                    Color.White
                                } else {
                                    CurzonCrimson
                                }
                            )
                        }

                        Text(
                            text = optText,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (isSubmitted && isCorrectOption) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Correct option",
                                tint = MeritEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                        } else if (isSubmitted && isSelected && !isCorrectOption) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Wrong option",
                                tint = PenaltyRed,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            if (isSubmitted) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                    Text(
                        text = "১ লাইনে ব্যাখ্যা: ${question.explanationOneLine}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}
