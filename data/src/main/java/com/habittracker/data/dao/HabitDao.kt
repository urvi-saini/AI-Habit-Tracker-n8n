package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.HabitEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY id DESC") fun observeAll(): Flow<List<HabitEntity>>
    @Insert suspend fun insert(item: HabitEntity): Long
    @Update suspend fun update(item: HabitEntity)
    @Delete suspend fun delete(item: HabitEntity)
    @Query("SELECT * FROM habits WHERE id=:id LIMIT 1") suspend fun find(id:Int): HabitEntity?
}
