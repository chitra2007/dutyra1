package com.dutyra.app.data

enum class DutyCategory(val label: String) {
    PATRIOTISM("Patriotism & Sovereignty"),
    HARMONY("Harmony & Culture"),
    ENVIRONMENT("Environment & Public Property"),
    EXCELLENCE("Excellence & Education")
}

data class FundamentalDuty(
    val id: Int,
    val clause: String,
    val title: String,
    val constitutionalText: String,
    val simpleExplanation: String,
    val realLifeExample: String,
    val historicalNote: String,
    val category: DutyCategory
)

data class QuizQuestion(
    val id: Int,
    val dutyId: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
