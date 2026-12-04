package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DailySlotItem
import com.example.model.GoldenRule
import com.example.model.RoutineDay
import com.example.ui.theme.CurzonCrimson
import com.example.ui.theme.MeritEmerald
import com.example.ui.theme.SenateNavy
import com.example.viewmodel.KhaAppUiState

@Composable
fun RoutineDashboardScreen(
    uiState: KhaAppUiState,
    onSelectDay: (Int) -> Unit,
    onToggleDayComplete: (Int) -> Unit,
    onToggleSlotComplete: (String) -> Unit,
    onLaunchLinkedModelTest: (String) -> Unit,
    onLaunchLinkedWritten: (String) -> Unit,
    onNavigateToMistakeBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeDay = uiState.routineDays.firstOrNull { it.dayNumber == uiState.selectedDayNumber }
        ?: uiState.routineDays.first()
    var showFull15DayTable by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("routine_dashboard_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Top Curzon Hall Academic Banner
        item {
            DuKhaHeroBanner(
                completedDaysCount = uiState.completedDayNumbers.size,
                totalDaysCount = uiState.routineDays.size,
                activeDay = activeDay,
                mistakesCount = uiState.mistakeNotes.count { !it.isMastered },
                onQuickOpenMistakes = onNavigateToMistakeBook
            )
        }

        // 2. 5-Stage Roadmap Ribbon (এ টু জেড টাচ → সুপার রিভিশন → মাস্টার রিভিশন → প্র্যাকটিস বুক → ফাইনাল রিভিশন)
        item {
            PhasePipelineCard(activePhase = activeDay.phase)
        }

        // 3. Horizontal Day Selector Chips (০৪ ডিসেম্বর – ১৮ ডিসেম্বর)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "১৫ দিনের দৈনিক পরিকল্পনা (৪ – ১৮ ডিসেম্বর)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "দিন ${activeDay.dayNumber}/১৫",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(uiState.routineDays, key = { it.dayNumber }) { day ->
                        val isSelected = day.dayNumber == activeDay.dayNumber
                        val isDone = uiState.completedDayNumbers.contains(day.dayNumber)
                        DaySelectorPill(
                            day = day,
                            isSelected = isSelected,
                            isCompleted = isDone,
                            onClick = { onSelectDay(day.dayNumber) }
                        )
                    }
                }
            }
        }

        // 4. Active Day Detailed Mission Card (Main Focus + Written & Recent + Model Test)
        item {
            ActiveDayMissionCard(
                day = activeDay,
                isCompleted = uiState.completedDayNumbers.contains(activeDay.dayNumber),
                onToggleCompleted = { onToggleDayComplete(activeDay.dayNumber) },
                onStartTest = {
                    activeDay.linkedTestId?.let { onLaunchLinkedModelTest(it) }
                },
                onStartWritten = {
                    onLaunchLinkedWritten(activeDay.linkedWrittenPromptId)
                },
                onOpenMistakeNotebook = onNavigateToMistakeBook
            )
        }

        // 5. প্রতিদিনের সময় বিভাজন (৫টি ডেইলি টাইম স্লট)
        item {
            DailyTimeSlotsCard(
                dateLabel = activeDay.dateLabel,
                slots = uiState.dailySlots,
                completedSlotIds = uiState.completedSlotsForSelectedDay,
                onToggleSlot = onToggleSlotComplete
            )
        }

        // 6. শেষ ১৫ দিনের ৩টি জরুরি নিয়ম (3 Golden Rules from Page 2 of PDF)
        item {
            GoldenRulesCard(rules = uiState.goldenRules)
        }

        // 7. Full 15-Day Master Table Checklist (All 15 Days at a Glance with Checkboxes)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showFull15DayTable = !showFull15DayTable }
                            .testTag("toggle_15_day_table"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FactCheck,
                                contentDescription = "Full routine checklist",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column {
                                Text(
                                    text = "সম্পূর্ণ ১৫ দিনের রুটিন ও টিক মার্ক (✓)",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "প্রতিদিন নির্ধারিত লক্ষ্য শেষ করে ডান পাশের ঘরে টিক দাও",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Icon(
                            imageVector = if (showFull15DayTable) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "Expand or collapse table"
                        )
                    }

                    AnimatedVisibility(visible = showFull15DayTable) {
                        Column(
                            modifier = Modifier.padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            uiState.routineDays.forEach { day ->
                                val isDone = uiState.completedDayNumbers.contains(day.dayNumber)
                                RoutineCompactTableRow(
                                    day = day,
                                    isCompleted = isDone,
                                    isSelected = day.dayNumber == activeDay.dayNumber,
                                    onSelect = { onSelectDay(day.dayNumber) },
                                    onToggleCheck = { onToggleDayComplete(day.dayNumber) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DuKhaHeroBanner(
    completedDaysCount: Int,
    totalDaysCount: Int,
    activeDay: RoutineDay,
    mistakesCount: Int,
    onQuickOpenMistakes: () -> Unit
) {
    val progress = (completedDaysCount.toFloat() / totalDaysCount.coerceAtLeast(1)).coerceIn(0f, 1f)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(CurzonCrimson, SenateNavy)
                )
            )
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = "DU Kha badge",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "ভার্সিটি ‘খ’ ইউনিট ভর্তি প্রস্তুতি • ২০২৬",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                }

                Surface(
                    color = Color.White.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .clickable { onQuickOpenMistakes() }
                        .testTag("hero_mistake_badge")
                ) {
                    Text(
                        text = "ভুলের খাতা: $mistakesCount টি",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "১৫ দিনের চূড়ান্ত স্টাডি রুটিন",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
                Text(
                    text = "৪ – ১৮ ডিসেম্বর ২০২৬ • আজ চলছে: ${activeDay.dateLabel} (${activeDay.phase.labelBn})",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.88f)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "চূড়ান্ত রুটিন অগ্রগতি: $completedDaysCount / $totalDaysCount দিন সম্পন্ন",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = Color(0xFF4ADE80),
                    trackColor = Color.White.copy(alpha = 0.22f)
                )
            }
        }
    }
}

@Composable
private fun PhasePipelineCard(activePhase: com.example.model.StudyPhase) {
    val steps = listOf(
        "এ টু জেড টাচ",
        "সুপার রিভিশন",
        "মাস্টার রিভিশন",
        "প্র্যাকটিস বুক",
        "ফাইনাল রিভিশন"
    )
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Text(
                text = "ধাপসমূহ: এ টু জেড টাচ → সুপার রিভিশন → মাস্টার রিভিশন → প্র্যাকটিস বুক → ফাইনাল রিভিশন",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(steps) { stepLabel ->
                    val isCurrent = activePhase.labelBn == stepLabel
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
                    ) {
                        Text(
                            text = stepLabel,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                            color = if (isCurrent) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DaySelectorPill(
    day: RoutineDay,
    isSelected: Boolean,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    val bgColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        isCompleted -> MeritEmerald.copy(alpha = 0.16f)
        else -> MaterialTheme.colorScheme.surface
    }
    val contentColor = when {
        isSelected -> MaterialTheme.colorScheme.onPrimary
        isCompleted -> MeritEmerald
        else -> MaterialTheme.colorScheme.onSurface
    }

    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .testTag("day_pill_${day.dayNumber}"),
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        tonalElevation = if (isSelected) 4.dp else 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (isCompleted) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Day completed",
                    tint = if (isSelected) Color.White else MeritEmerald,
                    modifier = Modifier.size(16.dp)
                )
            }
            Column {
                Text(
                    text = day.dateLabel,
                    style = MaterialTheme.typography.titleSmall,
                    color = contentColor
                )
                Text(
                    text = day.phase.labelBn,
                    style = MaterialTheme.typography.bodySmall,
                    color = contentColor.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun ActiveDayMissionCard(
    day: RoutineDay,
    isCompleted: Boolean,
    onToggleCompleted: () -> Unit,
    onStartTest: () -> Unit,
    onStartWritten: () -> Unit,
    onOpenMistakeNotebook: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = Color(day.phase.colorHex).copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "${day.dateLabel} • ${day.phase.labelBn}",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(day.phase.colorHex),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "আজকের নির্ধারিত লক্ষ্য ও মডেল টেস্ট",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                // Tick mark checkbox matching PDF's right-hand "টিক (✓)" column
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isCompleted) MeritEmerald.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .clickable { onToggleCompleted() }
                        .testTag("active_day_tick_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Mark day complete",
                            tint = if (isCompleted) MeritEmerald else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isCompleted) "সম্পন্ন ✓" else "টিক দাও",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isCompleted) MeritEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)

            // Column 1 from PDF: মূল লক্ষ্য (Main Focus)
            MissionPillarRow(
                badge = "১. মূল লক্ষ্য (Main Focus) • ৫–৬ ঘণ্টা",
                content = day.mainFocus,
                icon = Icons.Default.MenuBook,
                accentColor = MaterialTheme.colorScheme.primary
            )

            // Column 2 from PDF: লিখিত ও সাম্প্রতিক (১.৫ ঘণ্টা)
            MissionPillarRow(
                badge = "২. লিখিত ও সাম্প্রতিক (১.৫ ঘণ্টা)",
                content = day.writtenAndRecent,
                icon = Icons.Default.EditNote,
                accentColor = MaterialTheme.colorScheme.secondary
            )

            // Column 3 from PDF: অনুশীলন / মডেল টেস্ট
            MissionPillarRow(
                badge = "৩. অনুশীলন / মডেল টেস্ট (২ ঘণ্টা)",
                content = day.practiceAndModelTest,
                icon = Icons.Default.Quiz,
                accentColor = MeritEmerald
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (!day.isExamFreeDay && day.linkedTestId != null) {
                    Button(
                        onClick = onStartTest,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("launch_day_omr_test_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "OMR টেস্ট দাও")
                    }
                } else {
                    Button(
                        onClick = onOpenMistakeNotebook,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("launch_dec18_mistake_review_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MeritEmerald
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "ভুল প্রশ্নের খাতা রিভিশন")
                    }
                }

                FilledTonalButton(
                    onClick = onStartWritten,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("launch_day_written_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.EditNote,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "লিখিত অনুশীলন")
                }
            }
        }
    }
}

@Composable
private fun MissionPillarRow(
    badge: String,
    content: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = badge,
                    tint = accentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelLarge,
                    color = accentColor
                )
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun DailyTimeSlotsCard(
    dateLabel: String,
    slots: List<DailySlotItem>,
    completedSlotIds: Set<String>,
    onToggleSlot: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = "Daily time slots",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = "প্রতিদিনের সময় বিভাজন (ডেইলি স্লট)",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "$dateLabel • ৫টি সময় ব্লকে পুরো দিন ভাগ করে নাও",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = "${completedSlotIds.size}/${slots.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            slots.forEach { slot ->
                val isChecked = completedSlotIds.contains(slot.id)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onToggleSlot(slot.id) }
                        .testTag("daily_slot_${slot.id}"),
                    shape = RoundedCornerShape(14.dp),
                    color = if (isChecked) {
                        MeritEmerald.copy(alpha = 0.1f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { onToggleSlot(slot.id) },
                            colors = CheckboxDefaults.colors(
                                checkedColor = MeritEmerald
                            )
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "${slot.timeLabel} (${slot.durationLabel})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "• ${slot.title}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = slot.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GoldenRulesCard(rules: List<GoldenRule>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "3 Urgent Rules",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "শেষ ১৫ দিনের ৩টি জরুরি নিয়ম",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            rules.forEach { rule ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "${rule.number}. ${rule.title}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = rule.detail,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RoutineCompactTableRow(
    day: RoutineDay,
    isCompleted: Boolean,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onToggleCheck: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = if (isSelected) 1.5.dp else 0.5.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onSelect() },
        color = if (isCompleted) MeritEmerald.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(modifier = Modifier.width(76.dp)) {
                Text(
                    text = day.dateLabel,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = day.phase.labelBn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = day.mainFocus,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "টেস্ট: ${day.practiceAndModelTest}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Checkbox(
                checked = isCompleted,
                onCheckedChange = { onToggleCheck() },
                colors = CheckboxDefaults.colors(checkedColor = MeritEmerald)
            )
        }
    }
}
