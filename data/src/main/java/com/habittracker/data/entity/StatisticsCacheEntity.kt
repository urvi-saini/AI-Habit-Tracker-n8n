package com.habittracker.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "statistics_cache")
data class StatisticsCacheEntity(@PrimaryKey(autoGenerate = true) val id: Int = 0, val habitId: Int, val date: String, val streak: Int)
