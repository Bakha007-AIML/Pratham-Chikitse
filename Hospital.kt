package com.prathamchikitse.model

data class Hospital(
    val id: String,
    val name: String,
    val address: String,
    val district: String,
    val phone: String,
    val latitude: Double,
    val longitude: Double,
    val isGovernment: Boolean,
    val has24hrEmergency: Boolean
)
