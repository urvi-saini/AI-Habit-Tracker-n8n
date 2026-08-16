package com.habittracker.data.repository
import com.habittracker.data.dao.*
import com.habittracker.data.entity.*
import com.habittracker.domain.model.*
import com.habittracker.domain.repository.TrackerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
class TrackerRepositoryImpl(
    private val completionDao: CompletionHistoryDao,
    private val journalDao: JournalEntryDao,
    private val settingsDao: UserSettingsDao,
    private val achievementDao: AchievementDao
): TrackerRepository {
    override fun completions(): Flow<List<CompletionHistory>> = completionDao.observeAll().map { it.map { e -> CompletionHistory(e.id,e.habitId,e.date,e.completed) } }
    override fun journal(): Flow<List<JournalEntry>> = journalDao.observeAll().map { it.map { e -> JournalEntry(e.id,e.date,e.text) } }
    override fun settings(): Flow<UserSettings?> = settingsDao.observe().map { e -> e?.let { UserSettings(it.id,it.theme,it.notificationsEnabled) } }
    override fun achievements(): Flow<List<Achievement>> = achievementDao.observeAll().map { it.map { e -> Achievement(e.id,e.name,e.description,e.unlocked) } }
    override suspend fun toggleCompletion(habitId:Int,date:String) {
        val old=completionDao.find(habitId,date)
        completionDao.insert(CompletionHistoryEntity(old?.id ?: 0,habitId,date,!(old?.completed ?: false)))
    }
    override suspend fun saveJournal(entry:JournalEntry) { journalDao.insert(JournalEntryEntity(entry.id,entry.date,entry.text)) }
    override suspend fun saveSettings(settings:UserSettings) { settingsDao.save(UserSettingsEntity(1,settings.theme,settings.notificationsEnabled)) }
    override suspend fun addAchievement(achievement:Achievement) { achievementDao.insert(AchievementEntity(achievement.id,achievement.name,achievement.description,achievement.unlocked)) }
}
