package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.AchievementEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements ORDER BY id") fun observeAll(): Flow<List<AchievementEntity>>
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item:AchievementEntity)
}
