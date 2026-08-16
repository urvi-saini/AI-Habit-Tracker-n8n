package com.habittracker.data.repository
import com.habittracker.data.dao.HabitDao
import com.habittracker.data.entity.HabitEntity
import com.habittracker.domain.model.Habit
import com.habittracker.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
class HabitRepositoryImpl(private val dao: HabitDao): HabitRepository {
    override fun habits(): Flow<List<Habit>> = dao.observeAll().map { list -> list.map { it.toModel() } }
    override suspend fun add(habit: Habit) { dao.insert(habit.toEntity()) }
    override suspend fun update(habit: Habit) { dao.update(habit.toEntity()) }
    override suspend fun delete(habit: Habit) { dao.delete(habit.toEntity()) }
    private fun HabitEntity.toModel() = Habit(id,name,description,categoryId,schedule,reminderTime,color)
    private fun Habit.toEntity() = HabitEntity(id,name,description,categoryId,schedule,reminderTime,color)
}
