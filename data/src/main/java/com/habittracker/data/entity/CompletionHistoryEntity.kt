package com.habittracker.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "completion_history")
data class CompletionHistoryEntity(@PrimaryKey(autoGenerate = true) val id: Int = 0, val habitId: Int, val date: String, val completed: Boolean)
