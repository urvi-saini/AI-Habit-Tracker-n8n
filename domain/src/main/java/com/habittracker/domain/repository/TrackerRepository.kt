package com.habittracker.domain.repository
import com.habittracker.domain.model.*
import kotlinx.coroutines.flow.Flow
interface TrackerRepository {
    fun completions(): Flow<List<CompletionHistory>>
    fun journal(): Flow<List<JournalEntry>>
    fun settings(): Flow<UserSettings?>
    fun achievements(): Flow<List<Achievement>>
    suspend fun toggleCompletion(habitId: Int, date: String)
    suspend fun saveJournal(entry: JournalEntry)
    suspend fun saveSettings(settings: UserSettings)
    suspend fun addAchievement(achievement: Achievement)
}
