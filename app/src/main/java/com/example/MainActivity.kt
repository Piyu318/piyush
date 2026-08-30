package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.NavTab
import com.example.ui.components.AgriBottomNavigationBar
import com.example.ui.components.AgriSideNavigationDrawer
import com.example.ui.components.AgriTopAppBar
import com.example.ui.screens.AIChatScreen
import com.example.ui.screens.AddPlantingDialog
import com.example.ui.screens.FieldDetailDialog
import com.example.ui.screens.FieldsScreen
import com.example.ui.screens.FilterDialog
import com.example.ui.screens.FrostProtocolDialog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IrrigationProtocolDialog
import com.example.ui.screens.LanguageDialog
import com.example.ui.screens.ProfileDialog
import com.example.ui.screens.ReportPestDialog
import com.example.ui.screens.WeatherScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AgriSmartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AgriSmartApp()
            }
        }
    }
}

@Composable
fun AgriSmartApp(
    viewModel: AgriSmartViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 840.dp

        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Adaptive Side Navigation for Tablet/Desktop
            if (isWideScreen) {
                AgriSideNavigationDrawer(
                    currentTab = uiState.currentTab,
                    onTabSelected = { viewModel.selectTab(it) },
                    onAskAiClick = { viewModel.selectTab(NavTab.AI_CHAT) },
                    onProfileClick = { viewModel.setShowProfile(true) },
                    onSettingsClick = { viewModel.setShowSettings(true) }
                )
            }

            // Main Screen Scaffold
            Scaffold(
                modifier = Modifier.weight(1f),
                topBar = {
                    AgriTopAppBar(
                        currentLanguage = uiState.language,
                        onLanguageClick = { viewModel.setShowLanguage(true) },
                        onNotificationsClick = { viewModel.selectTab(NavTab.WEATHER) },
                        onProfileClick = { viewModel.setShowProfile(true) }
                    )
                },
                bottomBar = {
                    if (!isWideScreen) {
                        AgriBottomNavigationBar(
                            currentTab = uiState.currentTab,
                            onTabSelected = { viewModel.selectTab(it) }
                        )
                    }
                },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (uiState.currentTab) {
                        NavTab.HOME -> {
                            HomeScreen(
                                onNavigateTab = { viewModel.selectTab(it) },
                                onReportPestClick = { viewModel.setShowReportPest(true) },
                                onAddNewFieldClick = { viewModel.setShowAddPlanting(true) },
                                onViewFieldClick = { viewModel.selectTab(NavTab.FIELDS) }
                            )
                        }
                        NavTab.FIELDS -> {
                            FieldsScreen(
                                fields = uiState.fields,
                                searchQuery = uiState.searchQuery,
                                onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                                activeFilter = uiState.activeFilter,
                                onFilterClick = { viewModel.setShowFilter(true) },
                                onViewDetailsClick = { viewModel.setShowIrrigationProtocol(true) },
                                onLogNewPlantingClick = { viewModel.setShowAddPlanting(true) },
                                onFieldItemClick = { viewModel.openFieldDetail(it) }
                            )
                        }
                        NavTab.AI_CHAT -> {
                            AIChatScreen(
                                messages = uiState.chatMessages,
                                onSendMessage = { viewModel.sendChatMessage(it) },
                                onVoiceInputClick = { viewModel.simulateVoiceInput() },
                                onUploadPhotoClick = { viewModel.simulatePhotoUploadAndAnalysis() },
                                isHindiTranslation = uiState.isHindiTranslationActive,
                                onToggleHindi = { viewModel.toggleHindiTranslation() },
                                isSpeakingAudio = uiState.isSpeakingAudio,
                                onToggleListen = { viewModel.toggleAudioSpeak() }
                            )
                        }
                        NavTab.WEATHER -> {
                            WeatherScreen(
                                forecastDays = uiState.forecastDays,
                                notifications = uiState.notifications,
                                onToggleNotification = { viewModel.toggleNotification(it) },
                                lastUpdatedText = uiState.lastUpdatedText,
                                isSyncing = uiState.isSyncing,
                                onSyncClick = { viewModel.syncWeatherData() },
                                onViewProtocolClick = { viewModel.setShowFrostProtocol(true) },
                                onViewDetailedPlanClick = { viewModel.selectTab(NavTab.AI_CHAT) }
                            )
                        }
                    }
                }
            }
        }
    }

    // Interactive Dialogs
    if (uiState.showAddPlantingDialog) {
        AddPlantingDialog(
            onDismiss = { viewModel.setShowAddPlanting(false) },
            onConfirm = { name, crop, acres, sowedDate ->
                viewModel.addNewField(name, crop, acres, sowedDate)
            }
        )
    }

    if (uiState.showIrrigationProtocolDialog) {
        IrrigationProtocolDialog(
            onDismiss = { viewModel.setShowIrrigationProtocol(false) }
        )
    }

    if (uiState.showFrostProtocolDialog) {
        FrostProtocolDialog(
            onDismiss = { viewModel.setShowFrostProtocol(false) }
        )
    }

    if (uiState.showReportPestDialog) {
        ReportPestDialog(
            onDismiss = { viewModel.setShowReportPest(false) },
            onNavigateToChat = {
                viewModel.selectTab(NavTab.AI_CHAT)
            }
        )
    }

    if (uiState.showProfileDialog) {
        ProfileDialog(
            onDismiss = { viewModel.setShowProfile(false) }
        )
    }

    if (uiState.showFilterDialog) {
        FilterDialog(
            currentFilter = uiState.activeFilter,
            onSelectFilter = { viewModel.setFilter(it) },
            onDismiss = { viewModel.setShowFilter(false) }
        )
    }

    if (uiState.showLanguageDialog) {
        LanguageDialog(
            currentLanguage = uiState.language,
            onSelectLanguage = { viewModel.setLanguage(it) },
            onDismiss = { viewModel.setShowLanguage(false) }
        )
    }

    uiState.selectedFieldForDetail?.let { field ->
        FieldDetailDialog(
            field = field,
            onDismiss = { viewModel.closeFieldDetail() }
        )
    }
}
