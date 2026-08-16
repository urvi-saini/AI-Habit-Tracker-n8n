package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.CompletionHistoryEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface CompletionHistoryDao {
    @Query("SELECT * FROM completion_history ORDER BY date DESC") fun observeAll(): Flow<List<CompletionHistoryEntity>>
    @Query("SELECT * FROM completion_history WHERE habitId=:habitId AND date=:date LIMIT 1") suspend fun find(habitId:Int,date:String): CompletionHistoryEntity?
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item: CompletionHistoryEntity)
}
