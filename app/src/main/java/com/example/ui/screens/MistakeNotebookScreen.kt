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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.model.KhaSubject
import com.example.model.MistakeNoteEntry
import com.example.ui.theme.CurzonCrimson
import com.example.ui.theme.MeritEmerald
import com.example.ui.theme.SenateNavy
import com.example.viewmodel.KhaAppUiState

@Composable
fun MistakeNotebookScreen(
    uiState: KhaAppUiState,
    onSetSubjectFilter: (KhaSubject?) -> Unit,
    onAddManualNote: (KhaSubject, String, String, String) -> Unit,
    onToggleMastered: (String) -> Unit,
    onDeleteNote: (String) -> Unit,
    onStartMistakeRecallTest: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var newNoteSubject by remember { mutableStateOf(KhaSubject.BANGLA) }
    var newQuestionInput by remember { mutableStateOf("") }
    var newCorrectInput by remember { mutableStateOf("") }
    var newOneLineInput by remember { mutableStateOf("") }

    val filteredMistakes = remember(uiState.mistakeNotes, uiState.selectedMistakeFilter) {
        if (uiState.selectedMistakeFilter == null) {
            uiState.mistakeNotes
        } else {
            uiState.mistakeNotes.filter { it.subject == uiState.selectedMistakeFilter }
        }
    }

    val unmasteredCount = uiState.mistakeNotes.count { !it.isMastered }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("mistake_notebook_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. 18 December Final Revision & Rule 1 Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CurzonCrimson)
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
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "জরুরি নিয়ম ১ • ১৮ ডিসেম্বর ফাইনাল রিভিশন খাতা",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "বাকি: $unmasteredCount টি",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }

                    Text(
                        text = "ভুল প্রশ্নের খাতা (Mistake Notebook)",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = "মডেল টেস্টে যে প্রশ্নগুলো ভুল হয় সেগুলো স্বয়ংক্রিয়ভাবে এক লাইনে এখানে জমা হয়। এছাড়া প্র্যাকটিস বুকে ভুল হওয়া প্রশ্নও এক লাইনে যোগ করে রাখো—১৮ তারিখ শুধু এই খাতাটা পড়লেই বিশাল কাজ দেবে।",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { showAddDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("add_manual_mistake_btn"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SenateNavy
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("১ লাইনে ভুল যোগ করো")
                        }

                        OutlinedButton(
                            onClick = onStartMistakeRecallTest,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("start_mistake_recall_test_btn"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("কুইক রিকল টেস্ট")
                        }
                    }
                }
            }
        }

        // 2. Subject Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = uiState.selectedMistakeFilter == null,
                        onClick = { onSetSubjectFilter(null) },
                        label = { Text("সব বিষয় (${uiState.mistakeNotes.size})") }
                    )
                }
                items(listOf(KhaSubject.BANGLA, KhaSubject.ENGLISH, KhaSubject.GK)) { subj ->
                    FilterChip(
                        selected = uiState.selectedMistakeFilter == subj,
                        onClick = { onSetSubjectFilter(subj) },
                        label = { Text(subj.titleBn) }
                    )
                }
            }
        }

        // 3. Empty state or 1-line Mistake Cards
        if (filteredMistakes.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "এই বিষয়ে এখনো কোনো ভুল প্রশ্ন জমা হয়নি",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "মডেল টেস্ট দিলে ভুল উত্তরগুলো স্বয়ংক্রিয়ভাবে এখানে যোগ হবে, অথবা উপরে ‘১ লাইনে ভুল যোগ করো’ বাটনে চাপ দাও।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(filteredMistakes, key = { it.id }) { note ->
                MistakeNoteCard(
                    note = note,
                    onToggleMastered = { onToggleMastered(note.id) },
                    onDelete = { onDeleteNote(note.id) }
                )
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("ভুল প্রশ্নের খাতায় ১ লাইনের নোট যোগ করো") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf(KhaSubject.BANGLA, KhaSubject.ENGLISH, KhaSubject.GK)) { subj ->
                            FilterChip(
                                selected = newNoteSubject == subj,
                                onClick = { newNoteSubject = subj },
                                label = { Text(subj.titleBn) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = newQuestionInput,
                        onValueChange = { newQuestionInput = it },
                        label = { Text("ভুল হওয়া প্রশ্ন বা টপিক") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("manual_mistake_question_input")
                    )
                    OutlinedTextField(
                        value = newCorrectInput,
                        onValueChange = { newCorrectInput = it },
                        label = { Text("সঠিক উত্তর") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("manual_mistake_answer_input")
                    )
                    OutlinedTextField(
                        value = newOneLineInput,
                        onValueChange = { newOneLineInput = it },
                        label = { Text("১৮ ডিসেম্বরের জন্য ১ লাইনের শর্টকাট নোট") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("manual_mistake_oneline_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newQuestionInput.isNotBlank() && newCorrectInput.isNotBlank()) {
                            onAddManualNote(
                                newNoteSubject,
                                newQuestionInput,
                                newCorrectInput,
                                newOneLineInput
                            )
                            newQuestionInput = ""
                            newCorrectInput = ""
                            newOneLineInput = ""
                            showAddDialog = false
                        }
                    },
                    modifier = Modifier.testTag("save_manual_mistake_btn")
                ) {
                    Text("খাতায় সংরক্ষণ করো")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
private fun MistakeNoteCard(
    note: MistakeNoteEntry,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (note.isMastered) {
                MaterialTheme.colorScheme.surface.copy(alpha = 0.75f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = note.subject.titleBn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = note.sourceLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleMastered,
                        modifier = Modifier.testTag("toggle_mastered_${note.id}")
                    ) {
                        Icon(
                            imageVector = if (note.isMastered) Icons.Default.CheckCircle else Icons.Default.BookmarkAdded,
                            contentDescription = "Mark mastered",
                            tint = if (note.isMastered) MeritEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Default.DeleteOutline,
                            contentDescription = "Delete mistake note",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Text(
                text = note.question,
                style = MaterialTheme.typography.titleMedium,
                textDecoration = if (note.isMastered) TextDecoration.LineThrough else TextDecoration.None
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MeritEmerald.copy(alpha = 0.14f),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "✓ সঠিক: ${note.correctAnswer}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MeritEmerald,
                        modifier = Modifier.padding(8.dp)
                    )
                }
                if (note.userWrongAnswer.isNotBlank() && note.userWrongAnswer != "প্র্যাকটিস বুক নোট") {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "✗ তোমার উত্তর: ${note.userWrongAnswer}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }

            // 1-Line Final Revision Highlight Box
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
            ) {
                Text(
                    text = "১ লাইনে নোট: ${note.oneLineNote}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
