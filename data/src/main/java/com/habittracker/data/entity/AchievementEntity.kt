package com.habittracker.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "achievements")
data class AchievementEntity(@PrimaryKey(autoGenerate = true) val id: Int = 0, val name: String, val description: String, val unlocked: Boolean)
