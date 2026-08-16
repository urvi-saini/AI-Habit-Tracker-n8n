package com.habittracker.domain.model
data class CompletionHistory(
    val id: Int = 0,
    val habitId: Int,
    val date: String,
    val completed: Boolean
)
