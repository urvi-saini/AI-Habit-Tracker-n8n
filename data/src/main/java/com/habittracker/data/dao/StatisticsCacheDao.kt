package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.StatisticsCacheEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface StatisticsCacheDao {
    @Query("SELECT * FROM statistics_cache ORDER BY date DESC") fun observeAll(): Flow<List<StatisticsCacheEntity>>
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item:StatisticsCacheEntity)
}
