package com.habittracker.domain.repository
import com.habittracker.domain.model.Habit
import kotlinx.coroutines.flow.Flow
interface HabitRepository {
    fun habits(): Flow<List<Habit>>
    suspend fun add(habit: Habit)
    suspend fun update(habit: Habit)
    suspend fun delete(habit: Habit)
}
