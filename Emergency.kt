package com.prathamchikitse.model

data class Emergency(
    val id: String,
    val titleEn: String,
    val titleKn: String,
    val category: String,
    val iconName: String,
    val colorHex: String,
    val priority: Int,
    val isOfflineAvailable: Boolean = true
)
