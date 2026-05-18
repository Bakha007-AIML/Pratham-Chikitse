package com.prathamchikitse.model

import com.google.firebase.Timestamp

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val preferredLanguage: String = "kn",
    val district: String = "",
    val createdAt: Timestamp = Timestamp.now(),
    val lastLoginAt: Timestamp = Timestamp.now(),
    val totalEmergenciesViewed: Int = 0,
    val fcmToken: String = ""
)
