package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.JournalEntryEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface JournalEntryDao {
    @Query("SELECT * FROM journal_entries ORDER BY date DESC") fun observeAll(): Flow<List<JournalEntryEntity>>
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item: JournalEntryEntity)
}
