package com.example.cathnests.model

data class Listing(
    val title: String,
    val price: Int,
    val location: String,
    val type: String,
    val amenities: String,
    val availableDate: String,
    val deposit: Int,
    val isReserved: Boolean = false
)