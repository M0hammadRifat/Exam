package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.WrittenPromptItem
import com.example.ui.theme.CurzonCrimson
import com.example.ui.theme.MeritEmerald
import com.example.ui.theme.SenateNavy
import com.example.viewmodel.AiTaskState
import com.example.viewmodel.KhaAppUiState
import java.util.Locale

@Composable
fun WrittenPracticeScreen(
    uiState: KhaAppUiState,
    onSelectPrompt: (WrittenPromptItem) -> Unit,
    onUpdateDraft: (String) -> Unit,
    onToggleTimer: () -> Unit,
    onResetTimer: () -> Unit,
    onEvaluateWithAi: () -> Unit,
    modifier: Modifier = Modifier
) {
    val session = uiState.activeWrittenSession
    val minutes = session.remainingSeconds / 60
    val seconds = session.remainingSeconds % 60
    val clockText = String.format(Locale.US, "%02d:%02d", minutes, seconds)

    // Look up if the user already completed the paired 60-Mark MCQ part for this 100-Mark DU Test
    val pairedMcqAttempt = remember(uiState.examAttempts, session.prompt.pairedMcqTestId) {
        val pairedId = session.prompt.pairedMcqTestId
        if (pairedId == null) null else uiState.examAttempts.firstOrNull { it.testId == pairedId }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("written_practice_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Written Practice Header Banner (40 Marks in 45 Mins + Daily Routine Practice)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SenateNavy)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = CurzonCrimson,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "ঢাবি ‘খ’ লিখিত (৪০ নম্বর • ৪৫ মিনিট) + ১৫ দিনের রুটিন",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "ঢাবি ‘খ’ ইউনিট ৪০ নম্বরের লিখিত পরীক্ষা ও AI খাতা মূল্যায়ন",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = "১০টি পূর্ণাঙ্গ ১০০ নম্বরের মডেল টেস্টের ২য় অংশ (বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর, সময় ৪৫ মিনিট, পাস মার্ক ১১) এখানে অনুশীলন করে AI দিয়ে মূল্যায়ন করিয়ে নাও।",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.86f)
                    )
                }
            }
        }

        // 2. Prompt Selector Row (10 Full 40-Mark DU Written Papers + 15-Day Routine Prompts)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "৪০ নম্বরের পূর্ণাঙ্গ লিখিত টেস্ট (১০টি) ও দৈনিক রুটিন টপিক:",
                    style = MaterialTheme.typography.titleSmall
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(uiState.writtenPrompts, key = { it.id }) { item ->
                        FilterChip(
                            selected = item.id == session.prompt.id,
                            onClick = { onSelectPrompt(item) },
                            label = {
                                Text(
                                    if (item.isFull40MarkDuWritten) {
                                        "★ ${item.categoryBn}"
                                    } else {
                                        "${item.dateLabel} • ${item.categoryBn}"
                                    }
                                )
                            }
                        )
                    }
                }
            }
        }

        // If user already completed Part A (60 MCQ) of this 100-Mark test, show their Part A score badge
        if (pairedMcqAttempt != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MeritEmerald.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = "১ম অংশ (৬০ MCQ) সম্পন্ন: তোমার নেট স্কোর ${String.format(Locale.US, "%.2f", pairedMcqAttempt.netScore)} / 60। এখন ৪০ নম্বরের লিখিত অংশ মূল্যায়ন করলে ১০০ নম্বরের সম্মিলিত মেরিট স্কোর দেখতে পাবে।",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MeritEmerald,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        // 3. Active Written Prompt & 45-Minute Countdown Timer Card
        item {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${session.prompt.dateLabel} • পূর্ণমান: ${session.prompt.totalMarks} • সময়: ${session.prompt.durationMinutes} মিনিট",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = session.prompt.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        // Timer Control Pill
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (session.isTimerRunning) CurzonCrimson else MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Timer,
                                    contentDescription = "Written Timer",
                                    tint = if (session.isTimerRunning) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = clockText,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (session.isTimerRunning) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                IconButton(
                                    onClick = onToggleTimer,
                                    modifier = Modifier
                                        .size(28.dp)
                                        .testTag("written_timer_toggle_btn")
                                ) {
                                    Icon(
                                        imageVector = if (session.isTimerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = "Start or pause timer",
                                        tint = if (session.isTimerRunning) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                IconButton(
                                    onClick = onResetTimer,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Reset timer",
                                        tint = if (session.isTimerRunning) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = session.prompt.instructions,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "নির্দেশনা: ${session.prompt.sampleKeyPoints.joinToString(" • ")}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    OutlinedTextField(
                        value = session.draftText,
                        onValueChange = onUpdateDraft,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(185.dp)
                            .testTag("written_answer_input"),
                        label = { Text("তোমার লিখিত উত্তর এখানে লেখো (বাংলা ২০ + ইংরেজি ২০)...") },
                        placeholder = { Text("খাতায় লেখার পাশাপাশি এখানে উত্তর লিখে AI দিয়ে ৪০ নম্বরের মানদণ্ডে বানান, গ্রামার ও মার্কিং যাচাই করে নাও...") }
                    )

                    Button(
                        onClick = onEvaluateWithAi,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("evaluate_written_ai_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CurzonCrimson)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI দিয়ে লিখিত খাতা মূল্যায়ন করো (${session.prompt.totalMarks} নম্বরে)")
                    }
                }
            }
        }

        // 4. AI Evaluation Loading / Error / Result Card
        when (val evalState = uiState.aiWrittenEvalState) {
            is AiTaskState.Loading -> {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                            Text(
                                text = evalState.statusText,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
            is AiTaskState.Error -> {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Text(
                            text = evalState.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
            else -> Unit
        }

        session.latestEvaluation?.let { evaluation ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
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
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MeritEmerald
                                )
                                Text(
                                    text = "ঢাবি ‘খ’ লিখিত মূল্যায়ন রিপোর্ট",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MeritEmerald.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = "লিখিত স্কোর: ${evaluation.aiScoreOutOfTen}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MeritEmerald,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }

                        // Combined 100-Mark Score Card if Part A (60 MCQ) was also completed!
                        if (pairedMcqAttempt != null && session.prompt.isFull40MarkDuWritten) {
                            val combined100Score = pairedMcqAttempt.netScore + evaluation.numericScoreEarned
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = SenateNavy
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "১০০ নম্বরের সম্মিলিত ঢাবি ‘খ’ স্কোর (৬০ MCQ + ৪০ লিখিত):",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                    Text(
                                        text = "${String.format(Locale.US, "%.2f", combined100Score)} / 100.00",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "১ম অংশ (MCQ): ${String.format(Locale.US, "%.2f", pairedMcqAttempt.netScore)}/60 + ২য় অংশ (লিখিত): ${String.format(Locale.US, "%.2f", evaluation.numericScoreEarned)}/40",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

                        Text(
                            text = "তোমার উত্তরের ইতিবাচক দিক:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MeritEmerald
                        )
                        Text(
                            text = evaluation.aiStrengths,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "বানান, গ্রামার ও বাক্য সংশোধন:",
                            style = MaterialTheme.typography.labelLarge,
                            color = CurzonCrimson
                        )
                        Text(
                            text = evaluation.aiCorrections,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        if (evaluation.aiModelAnswer.isNotBlank()) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "ঢাবি ‘খ’ ইউনিট আদর্শ নমুনা উত্তর (Model Answer):",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = evaluation.aiModelAnswer,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
