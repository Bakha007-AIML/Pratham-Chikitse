package com.prathamchikitse.model

data class EmergencyStep(
    val id: String,
    val emergencyId: String,
    val stepNumber: Int,
    val instructionEn: String,
    val instructionKn: String,
    val dosEn: List<String>,
    val dosKn: List<String>,
    val dontsEn: List<String>,
    val dontsKn: List<String>,
    val imageResource: String,
    val warningLevel: String
)
