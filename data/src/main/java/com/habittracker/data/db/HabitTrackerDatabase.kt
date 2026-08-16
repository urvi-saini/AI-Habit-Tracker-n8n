package com.habittracker.data.db
import androidx.room.Database
import androidx.room.RoomDatabase
import com.habittracker.data.entity.*
import com.habittracker.data.dao.*
@Database(
    entities = [HabitEntity::class, CategoryEntity::class, CompletionHistoryEntity::class,
        JournalEntryEntity::class, UserSettingsEntity::class, AchievementEntity::class,
        StatisticsCacheEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HabitTrackerDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun categoryDao(): CategoryDao
    abstract fun completionDao(): CompletionHistoryDao
    abstract fun journalDao(): JournalEntryDao
    abstract fun settingsDao(): UserSettingsDao
    abstract fun achievementDao(): AchievementDao
    abstract fun statisticsDao(): StatisticsCacheDao
}
