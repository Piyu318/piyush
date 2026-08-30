package com.example.model

enum class NavTab(val title: String, val iconName: String) {
    HOME("Home", "home"),
    FIELDS("Fields", "potted_plant"),
    AI_CHAT("AI Chat", "qr_code_2"),
    WEATHER("Weather", "cloudy_snowing")
}

enum class FieldStatusType {
    CRITICAL,
    OPTIMAL,
    FALLOW,
    HEALTHY
}

data class FieldItem(
    val id: String,
    val name: String,
    val crop: String,
    val acres: Double,
    val sowedDate: String,
    val statusType: FieldStatusType,
    val ndviHealth: String,
    val soilMoisturePercent: Int,
    val soilMoistureLabel: String,
    val isMoistureCritical: Boolean,
    val growthStage: String,
    val growthProgress: Float,
    val aiInsight: String,
    val isFallow: Boolean = false
)

data class DiagnosisModel(
    val issueName: String,
    val matchPercentage: Int,
    val confidenceLevel: String,
    val visualMarkers: String,
    val immediateActions: List<String>,
    val isHindiAvailable: Boolean = true
)

data class ChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val timestamp: String,
    val isVoice: Boolean = false,
    val voiceDuration: String? = null
    , val voiceTag: String? = null,
    val voiceTranslation: String? = null,
    val imageUrl: String? = null,
    val forecastAlert: String? = null,
    val recommendation: String? = null,
    val diagnosis: DiagnosisModel? = null
)

data class ForecastDay(
    val dayLabel: String,
    val highTemp: Int,
    val lowTemp: Int,
    val condition: String,
    val statusNote: String,
    val statusType: String // "success", "warning", "neutral"
)

data class NotificationSettings(
    val irrigationNeeds: Boolean = true,
    val pestRiskWarnings: Boolean = true,
    val extremeWeather: Boolean = true
)

enum class AppLanguage(val code: String, val displayName: String) {
    EN("EN", "English"),
    HI("HI", "हिन्दी (Hindi)"),
    ES("ES", "Español")
}
