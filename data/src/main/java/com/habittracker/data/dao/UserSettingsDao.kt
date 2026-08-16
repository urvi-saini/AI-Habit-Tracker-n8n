package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.UserSettingsEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface UserSettingsDao {
    @Query("SELECT * FROM user_settings WHERE id=1") fun observe(): Flow<UserSettingsEntity?>
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun save(item:UserSettingsEntity)
}
