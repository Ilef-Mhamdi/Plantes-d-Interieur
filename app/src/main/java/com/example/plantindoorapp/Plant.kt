package com.example.plantindoorapp

data class Plant(
    val id: Int,
    val name: String,
    val description: String,
    val maintenanceLevel: String,
    val imageResId: Int = android.R.drawable.ic_menu_gallery,
    var isFavorite: Boolean = false
)
