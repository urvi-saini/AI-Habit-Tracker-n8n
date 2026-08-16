package com.habittracker.domain.model
data class Habit(
    val id: Int = 0,
    val name: String,
    val description: String = "",
    val categoryId: Int? = null,
    val schedule: String = "Daily",
    val reminderTime: String? = null,
    val color: Long = 0xFF6750A4
)
