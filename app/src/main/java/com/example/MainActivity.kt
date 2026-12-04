package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.MistakeNotebookScreen
import com.example.ui.screens.OmrModelTestScreen
import com.example.ui.screens.RoutineDashboardScreen
import com.example.ui.screens.WrittenPracticeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.util.configureAppCheck
import com.example.viewmodel.KhaPrepViewModel

enum class KhaTab(
    val labelBn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
) {
    ROUTINE("১৫ দিনের রুটিন", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_tab_routine"),
    OMR_TEST("মডেল টেস্ট", Icons.Filled.Quiz, Icons.Outlined.Quiz, "nav_tab_omr_test"),
    WRITTEN("লিখিত ও AI", Icons.Filled.EditNote, Icons.Outlined.EditNote, "nav_tab_written"),
    MISTAKE_BOOK("ভুলের খাতা", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, "nav_tab_mistake_book")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before any UI or ViewModels
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                DuKhaAppShell()
            }
        }
    }
}

@Composable
fun DuKhaAppShell(
    prepViewModel: KhaPrepViewModel = viewModel()
) {
    val uiState by prepViewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by rememberSaveable { mutableStateOf(KhaTab.ROUTINE) }

    if (currentTab != KhaTab.ROUTINE) {
        BackHandler {
            if (currentTab == KhaTab.OMR_TEST && uiState.activeOmrSession != null) {
                prepViewModel.closeActiveOmrSession()
            } else {
                currentTab = KhaTab.ROUTINE
            }
        }
    }

    val unmasteredMistakes = uiState.mistakeNotes.count { !it.isMastered }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                KhaTab.entries.forEach { tab ->
                    val selected = currentTab == tab
                    NavigationBarItem(
                        selected = selected,
                        onClick = { currentTab = tab },
                        modifier = Modifier.testTag(tab.tag),
                        icon = {
                            if (tab == KhaTab.MISTAKE_BOOK && unmasteredMistakes > 0) {
                                BadgedBox(
                                    badge = {
                                        Badge { Text("$unmasteredMistakes") }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelBn
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.labelBn
                                )
                            }
                        },
                        label = {
                            Text(
                                text = tab.labelBn,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (currentTab) {
            KhaTab.ROUTINE -> {
                RoutineDashboardScreen(
                    uiState = uiState,
                    onSelectDay = prepViewModel::selectRoutineDay,
                    onToggleDayComplete = prepViewModel::toggleRoutineDayCompleted,
                    onToggleSlotComplete = prepViewModel::toggleDailySlot,
                    onLaunchLinkedModelTest = { testId ->
                        val targetExam = uiState.modelTests.firstOrNull { it.id == testId }
                            ?: uiState.modelTests.first()
                        prepViewModel.startOmrExam(targetExam, realOmrLock = true)
                        currentTab = KhaTab.OMR_TEST
                    },
                    onLaunchLinkedWritten = { writtenId ->
                        val targetPrompt = uiState.writtenPrompts.firstOrNull { it.id == writtenId }
                            ?: uiState.writtenPrompts.first()
                        prepViewModel.selectWrittenPrompt(targetPrompt)
                        currentTab = KhaTab.WRITTEN
                    },
                    onNavigateToMistakeBook = {
                        currentTab = KhaTab.MISTAKE_BOOK
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            KhaTab.OMR_TEST -> {
                OmrModelTestScreen(
                    uiState = uiState,
                    onStartExam = prepViewModel::startOmrExam,
                    onSelectBubble = prepViewModel::selectOmrBubble,
                    onToggleLockMode = prepViewModel::toggleRealOmrLockMode,
                    onSubmitExam = prepViewModel::submitActiveOmrExam,
                    onCloseSession = prepViewModel::closeActiveOmrSession,
                    onGenerateAiTest = prepViewModel::generateAiModelTest,
                    onDismissAiStatus = prepViewModel::clearAiGeneratorState,
                    onOpenMistakeNotebook = {
                        prepViewModel.closeActiveOmrSession()
                        currentTab = KhaTab.MISTAKE_BOOK
                    },
                    onLaunchPairedWrittenPart = { writtenId ->
                        val targetPrompt = uiState.writtenPrompts.firstOrNull { it.id == writtenId }
                            ?: uiState.writtenPrompts.first()
                        prepViewModel.closeActiveOmrSession()
                        prepViewModel.selectWrittenPrompt(targetPrompt)
                        currentTab = KhaTab.WRITTEN
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            KhaTab.WRITTEN -> {
                WrittenPracticeScreen(
                    uiState = uiState,
                    onSelectPrompt = prepViewModel::selectWrittenPrompt,
                    onUpdateDraft = prepViewModel::updateWrittenDraft,
                    onToggleTimer = prepViewModel::toggleWrittenTimer,
                    onResetTimer = prepViewModel::resetWrittenTimer,
                    onEvaluateWithAi = prepViewModel::evaluateWrittenAnswerWithAi,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            KhaTab.MISTAKE_BOOK -> {
                MistakeNotebookScreen(
                    uiState = uiState,
                    onSetSubjectFilter = prepViewModel::setMistakeSubjectFilter,
                    onAddManualNote = prepViewModel::addManualMistakeNote,
                    onToggleMastered = prepViewModel::toggleMistakeMastered,
                    onDeleteNote = prepViewModel::deleteMistakeNote,
                    onStartMistakeRecallTest = {
                        prepViewModel.startMistakeRecallTest()
                        currentTab = KhaTab.OMR_TEST
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
