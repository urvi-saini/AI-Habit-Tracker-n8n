package com.habittracker.di
import android.content.Context
import androidx.room.Room
import com.habittracker.data.db.HabitTrackerDatabase
import com.habittracker.data.repository.HabitRepositoryImpl
import com.habittracker.data.repository.TrackerRepositoryImpl
import com.habittracker.domain.repository.HabitRepository
import com.habittracker.domain.repository.TrackerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun db(@ApplicationContext context: Context): HabitTrackerDatabase =
        Room.databaseBuilder(context,HabitTrackerDatabase::class.java,"habit_tracker.db").build()

    @Provides fun habitDao(db:HabitTrackerDatabase)=db.habitDao()
    @Provides fun completionDao(db:HabitTrackerDatabase)=db.completionDao()
    @Provides fun journalDao(db:HabitTrackerDatabase)=db.journalDao()
    @Provides fun settingsDao(db:HabitTrackerDatabase)=db.settingsDao()
    @Provides fun achievementDao(db:HabitTrackerDatabase)=db.achievementDao()

    @Provides @Singleton
    fun habitRepository(impl:HabitRepositoryImpl):HabitRepository=impl

    @Provides @Singleton
    fun trackerRepository(impl:TrackerRepositoryImpl):TrackerRepository=impl

    @Provides fun habitRepositoryImpl(dao:com.habittracker.data.dao.HabitDao)=HabitRepositoryImpl(dao)
    @Provides fun trackerRepositoryImpl(
        completionDao:com.habittracker.data.dao.CompletionHistoryDao,
        journalDao:com.habittracker.data.dao.JournalEntryDao,
        settingsDao:com.habittracker.data.dao.UserSettingsDao,
        achievementDao:com.habittracker.data.dao.AchievementDao
    )=TrackerRepositoryImpl(completionDao,journalDao,settingsDao,achievementDao)
}
