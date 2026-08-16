package com.habittracker.data.dao
import androidx.room.*
import com.habittracker.data.entity.CategoryEntity
@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY name") suspend fun all(): List<CategoryEntity>
    @Insert suspend fun insert(item: CategoryEntity): Long
}
