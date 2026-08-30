package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.DiagnosisModel
import com.example.model.FieldItem
import com.example.model.FieldStatusType
import com.example.model.ForecastDay
import com.example.model.NavTab
import com.example.model.NotificationSettings
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AgriUiState(
    val currentTab: NavTab = NavTab.HOME,
    val searchQuery: String = "",
    val activeFilter: String = "All", // "All", "Critical", "Optimal", "Fallow"
    val language: AppLanguage = AppLanguage.EN,
    val isSyncing: Boolean = false,
    val lastUpdatedText: String = "Updated 10 mins ago",
    val fields: List<FieldItem> = initialFields(),
    val chatMessages: List<ChatMessage> = initialChatMessages(),
    val forecastDays: List<ForecastDay> = initialForecast(),
    val notifications: NotificationSettings = NotificationSettings(),
    val isHindiTranslationActive: Boolean = false,
    val isSpeakingAudio: Boolean = false,
    val showAddPlantingDialog: Boolean = false,
    val showIrrigationProtocolDialog: Boolean = false,
    val showFrostProtocolDialog: Boolean = false,
    val showReportPestDialog: Boolean = false,
    val showProfileDialog: Boolean = false,
    val showSettingsDialog: Boolean = false,
    val showFilterDialog: Boolean = false,
    val showLanguageDialog: Boolean = false,
    val selectedFieldForDetail: FieldItem? = null
)

class AgriSmartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AgriUiState())
    val uiState: StateFlow<AgriUiState> = _uiState.asStateFlow()

    fun selectTab(tab: NavTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setFilter(filter: String) {
        _uiState.update { it.copy(activeFilter = filter, showFilterDialog = false) }
    }

    fun setLanguage(lang: AppLanguage) {
        _uiState.update { it.copy(language = lang, showLanguageDialog = false) }
    }

    fun syncWeatherData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSyncing = true) }
            delay(1200)
            _uiState.update {
                it.copy(
                    isSyncing = false,
                    lastUpdatedText = "Updated just now"
                )
            }
        }
    }

    fun toggleNotification(type: String) {
        _uiState.update { state ->
            val cur = state.notifications
            val updated = when (type) {
                "irrigation" -> cur.copy(irrigationNeeds = !cur.irrigationNeeds)
                "pest" -> cur.copy(pestRiskWarnings = !cur.pestRiskWarnings)
                "extreme" -> cur.copy(extremeWeather = !cur.extremeWeather)
                else -> cur
            }
            state.copy(notifications = updated)
        }
    }

    fun toggleHindiTranslation() {
        _uiState.update { it.copy(isHindiTranslationActive = !it.isHindiTranslationActive) }
    }

    fun toggleAudioSpeak() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSpeakingAudio = true) }
            delay(3000)
            _uiState.update { it.copy(isSpeakingAudio = false) }
        }
    }

    fun sendChatMessage(text: String) {
        if (text.isBlank()) return
        val userMsg = ChatMessage(
            id = "msg_${System.currentTimeMillis()}",
            isUser = true,
            text = text.trim(),
            timestamp = "Just now"
        )
        _uiState.update { it.copy(chatMessages = it.chatMessages + userMsg) }

        // Generate intelligent automated response
        viewModelScope.launch {
            delay(1000)
            val lower = text.lowercase()
            val aiResponse = when {
                lower.contains("irrigate") || lower.contains("water") -> {
                    ChatMessage(
                        id = "ai_${System.currentTimeMillis()}",
                        isUser = false,
                        text = "Based on North Sector (22% moisture) and East Meadow (58% moisture):",
                        timestamp = "Just now",
                        forecastAlert = "Soil moisture in North Sector Wheat is critically low. Irrigation recommended within 24h before forecast rain on Wednesday.",
                        recommendation = "Apply 1.5 inches of water to North Sector today. East Meadow has optimal moisture and can hold until Friday."
                    )
                }
                lower.contains("price") || lower.contains("rate") || lower.contains("mandi") -> {
                    ChatMessage(
                        id = "ai_${System.currentTimeMillis()}",
                        isUser = false,
                        text = "Current Local Mandi & Commodity Prices:\n• Hard Red Winter Wheat: $6.45/bushel (▲ +1.8%)\n• Pioneer Soybeans: $12.80/bushel (▲ +0.5%)\n• Groundnut: $68.50/cwt (Steady)",
                        timestamp = "Just now",
                        recommendation = "Demand for wheat milling quality is trending upwards. Consider booking forward contracts for early harvest."
                    )
                }
                lower.contains("weather") || lower.contains("rain") || lower.contains("frost") -> {
                    ChatMessage(
                        id = "ai_${System.currentTimeMillis()}",
                        isUser = false,
                        text = "Weather outlook summary for your farm:\n• Tonight: Frost warning (31°F). Protect sensitive crops.\n• Tue: 72°F / 45°F (Optimal planting)\n• Wed: 65°F / 50°F (15mm Heavy Rain - delay spraying)",
                        timestamp = "Just now",
                        recommendation = "Complete foliar spraying by Tuesday afternoon before rain onset on Wednesday."
                    )
                }
                else -> {
                    ChatMessage(
                        id = "ai_${System.currentTimeMillis()}",
                        isUser = false,
                        text = "I've analyzed your farm sensors and field logs regarding '$text'.",
                        timestamp = "Just now",
                        recommendation = "Your crops are currently in healthy vegetative stage. Monitor soil moisture in North Sector and keep pests in check under rising humidity."
                    )
                }
            }
            _uiState.update { it.copy(chatMessages = it.chatMessages + aiResponse) }
        }
    }

    fun simulateVoiceInput() {
        val voiceMsg = ChatMessage(
            id = "msg_v_${System.currentTimeMillis()}",
            isUser = true,
            text = "\"Meri gehu ki fasal mein patte peele pad rahe hain. Kya karu?\"",
            timestamp = "Just now",
            isVoice = true,
            voiceDuration = "0:08",
            voiceTag = "Audio recorded (0:08) - Hindi",
            voiceTranslation = "(My wheat crop leaves are turning yellow. What should I do?)"
        )
        _uiState.update { it.copy(chatMessages = it.chatMessages + voiceMsg) }

        viewModelScope.launch {
            delay(1200)
            val aiRequestPhoto = ChatMessage(
                id = "ai_p_${System.currentTimeMillis()}",
                isUser = false,
                text = "Yellowing leaves in wheat can be caused by nitrogen deficiency, rust disease, or waterlogging.\n\nCould you upload a close-up photo of the affected leaves so I can identify the exact problem?",
                timestamp = "Just now"
            )
            _uiState.update { it.copy(chatMessages = it.chatMessages + aiRequestPhoto) }
        }
    }

    fun simulatePhotoUploadAndAnalysis() {
        val photoUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBehKu0NLXB0NHjTbiQ8-12752vlQPyx_RGewLDtOCVQc9ZtI2mIV2RqNMj8LvVe3dxRDAlrNDxehtdhKiSQnDtCzSgJMgrnXUY4Qgc3ypTbCZQPyVGfe0e3jniyt_-onAZZZxjA23m5LoZG87i8C67AVGk_y_NyZUdSRLKKDms01Ab7fmkduFwx_gFNWLL63-VTNio_FHweZdA_gfvvgmOfrrG0n8NOTKIMKwh1-Hc1US-BJUshTOz"
        val userPhotoMsg = ChatMessage(
            id = "msg_img_${System.currentTimeMillis()}",
            isUser = true,
            text = "Uploaded leaf diagnosis photo",
            timestamp = "Just now",
            imageUrl = photoUrl
        )
        _uiState.update { it.copy(chatMessages = it.chatMessages + userPhotoMsg) }

        viewModelScope.launch {
            delay(1500)
            val diagnosisMsg = ChatMessage(
                id = "ai_diag_${System.currentTimeMillis()}",
                isUser = false,
                text = "Analysis Complete - High Confidence",
                timestamp = "Just now",
                diagnosis = DiagnosisModel(
                    issueName = "Wheat Leaf Rust",
                    matchPercentage = 92,
                    confidenceLevel = "High Confidence",
                    visualMarkers = "Visual markers identified: Orange-brown pustules on leaf surface, typical chlorosis surrounding lesions.",
                    immediateActions = listOf(
                        "Apply a systemic fungicide containing Tebuconazole immediately.",
                        "Ensure field drainage is optimal to reduce humidity."
                    )
                )
            )
            _uiState.update { it.copy(chatMessages = it.chatMessages + diagnosisMsg) }
        }
    }

    fun addNewField(name: String, crop: String, acres: Double, sowedDate: String) {
        val newField = FieldItem(
            id = "field_${System.currentTimeMillis()}",
            name = name,
            crop = crop,
            acres = acres,
            sowedDate = sowedDate,
            statusType = FieldStatusType.OPTIMAL,
            ndviHealth = "Good",
            soilMoisturePercent = 65,
            soilMoistureLabel = "65% (Optimal)",
            isMoistureCritical = false,
            growthStage = "Emergence (VE)",
            growthProgress = 0.15f,
            aiInsight = "Newly logged field. Soil parameters baseline is healthy. Schedule initial inspection in 7 days.",
            isFallow = false
        )
        _uiState.update {
            it.copy(
                fields = it.fields + newField,
                showAddPlantingDialog = false
            )
        }
    }

    fun openFieldDetail(field: FieldItem) {
        _uiState.update { it.copy(selectedFieldForDetail = field) }
    }

    fun closeFieldDetail() {
        _uiState.update { it.copy(selectedFieldForDetail = null) }
    }

    fun setShowAddPlanting(show: Boolean) {
        _uiState.update { it.copy(showAddPlantingDialog = show) }
    }

    fun setShowIrrigationProtocol(show: Boolean) {
        _uiState.update { it.copy(showIrrigationProtocolDialog = show) }
    }

    fun setShowFrostProtocol(show: Boolean) {
        _uiState.update { it.copy(showFrostProtocolDialog = show) }
    }

    fun setShowReportPest(show: Boolean) {
        _uiState.update { it.copy(showReportPestDialog = show) }
    }

    fun setShowProfile(show: Boolean) {
        _uiState.update { it.copy(showProfileDialog = show) }
    }

    fun setShowSettings(show: Boolean) {
        _uiState.update { it.copy(showSettingsDialog = show) }
    }

    fun setShowFilter(show: Boolean) {
        _uiState.update { it.copy(showFilterDialog = show) }
    }

    fun setShowLanguage(show: Boolean) {
        _uiState.update { it.copy(showLanguageDialog = show) }
    }
}

private fun initialFields(): List<FieldItem> = listOf(
    FieldItem(
        id = "north_sector",
        name = "North Sector",
        crop = "Winter Wheat (Hard Red)",
        acres = 45.0,
        sowedDate = "Oct 12, 2023",
        statusType = FieldStatusType.CRITICAL,
        ndviHealth = "Good",
        soilMoisturePercent = 22,
        soilMoistureLabel = "22% (Low)",
        isMoistureCritical = true,
        growthStage = "Tillering",
        growthProgress = 0.35f,
        aiInsight = "AI Insight: Schedule irrigation within 24h. Apply urea (40 lbs/ac) post-watering."
    ),
    FieldItem(
        id = "east_meadow",
        name = "East Meadow",
        crop = "Soybeans (Pioneer)",
        acres = 120.0,
        sowedDate = "May 05, 2024",
        statusType = FieldStatusType.OPTIMAL,
        ndviHealth = "Excellent",
        soilMoisturePercent = 58,
        soilMoistureLabel = "58% (Optimal)",
        isMoistureCritical = false,
        growthStage = "Flowering (R1)",
        growthProgress = 0.60f,
        aiInsight = "Conditions are ideal. Monitor for aphids as temperatures rise next week."
    ),
    FieldItem(
        id = "south_valley",
        name = "South Valley",
        crop = "Cover Crop Rotation",
        acres = 60.0,
        sowedDate = "Prep Phase",
        statusType = FieldStatusType.FALLOW,
        ndviHealth = "Fallow",
        soilMoisturePercent = 40,
        soilMoistureLabel = "40% (Normal)",
        isMoistureCritical = false,
        growthStage = "Fallow / Soil Prep",
        growthProgress = 0.0f,
        aiInsight = "Currently fallow. Preparing for cover crop rotation.",
        isFallow = true
    ),
    FieldItem(
        id = "west_field",
        name = "West Field",
        crop = "Groundnut",
        acres = 12.0,
        sowedDate = "Nov 01, 2023",
        statusType = FieldStatusType.HEALTHY,
        ndviHealth = "Healthy",
        soilMoisturePercent = 85,
        soilMoistureLabel = "85% (Optimal)",
        isMoistureCritical = false,
        growthStage = "Vegetative",
        growthProgress = 0.85f,
        aiInsight = "High moisture maintained. Check for leaf spots."
    ),
    FieldItem(
        id = "north_field_cotton",
        name = "North Field",
        crop = "Cotton",
        acres = 8.0,
        sowedDate = "Oct 20, 2023",
        statusType = FieldStatusType.CRITICAL,
        ndviHealth = "Moderate",
        soilMoisturePercent = 30,
        soilMoistureLabel = "30% (Critical Low)",
        isMoistureCritical = true,
        growthStage = "Squaring",
        growthProgress = 0.30f,
        aiInsight = "Water stress detected. Immediate drip irrigation recommended."
    )
)

private fun initialChatMessages(): List<ChatMessage> = listOf(
    ChatMessage(
        id = "chat_1",
        isUser = true,
        text = "What's the best time to apply nitrogen fertilizer to my maize crop this week? The soil feels dry.",
        timestamp = "Today, 10:24 AM"
    ),
    ChatMessage(
        id = "chat_2",
        isUser = false,
        text = "Based on the current weather forecast for your area and your reported soil conditions, it's best to wait.",
        timestamp = "Today, 10:25 AM",
        forecastAlert = "Heavy rain (15mm) is expected tomorrow evening. Applying nitrogen now will likely result in runoff and leaching.",
        recommendation = "Apply the fertilizer on Thursday morning after the rain stops and the soil has absorbed the moisture."
    ),
    ChatMessage(
        id = "chat_3",
        isUser = true,
        text = "\"Meri gehu ki fasal mein patte peele pad rahe hain. Kya karu?\"",
        timestamp = "Today, 10:28 AM",
        isVoice = true,
        voiceDuration = "0:08",
        voiceTag = "Audio recorded (0:08) - Hindi",
        voiceTranslation = "(My wheat crop leaves are turning yellow. What should I do?)"
    ),
    ChatMessage(
        id = "chat_4",
        isUser = false,
        text = "Yellowing leaves in wheat can be caused by nitrogen deficiency, rust disease, or waterlogging.\n\nCould you upload a close-up photo of the affected leaves so I can identify the exact problem?",
        timestamp = "Today, 10:29 AM"
    ),
    ChatMessage(
        id = "chat_5",
        isUser = true,
        text = "Uploaded leaf photo",
        timestamp = "Today, 10:31 AM",
        imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBehKu0NLXB0NHjTbiQ8-12752vlQPyx_RGewLDtOCVQc9ZtI2mIV2RqNMj8LvVe3dxRDAlrNDxehtdhKiSQnDtCzSgJMgrnXUY4Qgc3ypTbCZQPyVGfe0e3jniyt_-onAZZZxjA23m5LoZG87i8C67AVGk_y_NyZUdSRLKKDms01Ab7fmkduFwx_gFNWLL63-VTNio_FHweZdA_gfvvgmOfrrG0n8NOTKIMKwh1-Hc1US-BJUshTOz"
    ),
    ChatMessage(
        id = "chat_6",
        isUser = false,
        text = "Analysis Complete",
        timestamp = "Today, 10:32 AM",
        diagnosis = DiagnosisModel(
            issueName = "Wheat Leaf Rust",
            matchPercentage = 92,
            confidenceLevel = "High Confidence",
            visualMarkers = "Visual markers identified: Orange-brown pustules on leaf surface, typical chlorosis surrounding lesions.",
            immediateActions = listOf(
                "Apply a systemic fungicide containing Tebuconazole immediately.",
                "Ensure field drainage is optimal to reduce humidity."
            ),
            isHindiAvailable = true
        )
    )
)

private fun initialForecast(): List<ForecastDay> = listOf(
    ForecastDay("Today", 68, 42, "Partly Cloudy", "Good prep day", "success"),
    ForecastDay("Tue", 72, 45, "Sunny", "Optimal Planting", "success"),
    ForecastDay("Wed", 65, 50, "Rainy", "Rain Delay", "warning"),
    ForecastDay("Thu", 60, 48, "Cloudy", "Monitor fields", "neutral"),
    ForecastDay("Fri", 70, 46, "Sunny", "Optimal Spraying", "success"),
    ForecastDay("Sat", 74, 52, "Partly Cloudy", "Good harvest window", "success"),
    ForecastDay("Sun", 68, 45, "Clear", "Favorable conditions", "success")
)
