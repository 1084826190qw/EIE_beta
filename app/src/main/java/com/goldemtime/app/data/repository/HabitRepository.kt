package com.goldemtime.app.data.repository

import com.goldemtime.app.data.dao.HabitDao
import com.goldemtime.app.data.entities.HabitEntity
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HabitRepository @Inject constructor(
    private val habitDao: HabitDao
) {
    
    fun getHabitsByDay(dayOfWeek: Int): Flow<List<HabitEntity>> {
        return habitDao.getHabitsByDay(dayOfWeek)
    }
    
    suspend fun insertHabit(habit: HabitEntity) {
        habitDao.insertHabit(habit)
    }
    
    suspend fun updateHabit(habit: HabitEntity) {
        habitDao.updateHabit(habit)
    }
    
    suspend fun deleteHabit(habit: HabitEntity) {
        habitDao.deleteHabit(habit)
    }
    
    fun getAllHabits(): Flow<List<HabitEntity>> {
        return habitDao.getAllHabits()
    }
    
    fun getHabitsByCategory(category: String): Flow<List<HabitEntity>> {
        return habitDao.getHabitsByCategory(category)
    }
    
    fun getCompletedHabitsByDate(date: String): Flow<List<HabitEntity>> {
        return habitDao.getCompletedHabitsByDate(date)
    }
    
    suspend fun markHabitAsCompleted(habitId: Long) {
        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val habit = habitDao.getAllHabits().let { flow ->
            // This is a simplified approach - in a real app you'd want to get the specific habit
            // For now, we'll handle this in the ViewModel
        }
    }
    
    suspend fun initializeDefaultHabits() {
        val defaultHabits = listOf(
            // Monday
            HabitEntity(
                title = "Ejercicio matutino",
                description = "30 minutos de ejercicio cardiovascular",
                category = "exercise",
                dayOfWeek = 1
            ),
            HabitEntity(
                title = "Meditación",
                description = "10 minutos de meditación o respiración profunda",
                category = "wellness",
                dayOfWeek = 1
            ),
            
            // Tuesday
            HabitEntity(
                title = "Caminata al aire libre",
                description = "Caminar 45 minutos en el parque",
                category = "exercise",
                dayOfWeek = 2
            ),
            HabitEntity(
                title = "Lectura",
                description = "Leer 30 minutos un libro de tu interés",
                category = "recreation",
                dayOfWeek = 2
            ),
            
            // Wednesday
            HabitEntity(
                title = "Yoga o estiramientos",
                description = "Sesión de yoga de 40 minutos",
                category = "exercise",
                dayOfWeek = 3
            ),
            HabitEntity(
                title = "Hidratación",
                description = "Beber 8 vasos de agua durante el día",
                category = "wellness",
                dayOfWeek = 3
            ),
            
            // Thursday
            HabitEntity(
                title = "Entrenamiento de fuerza",
                description = "Ejercicios con pesas o resistencia",
                category = "exercise",
                dayOfWeek = 4
            ),
            HabitEntity(
                title = "Tiempo con familia/amigos",
                description = "Dedicar tiempo de calidad con seres queridos",
                category = "recreation",
                dayOfWeek = 4
            ),
            
            // Friday
            HabitEntity(
                title = "Natación o ciclismo",
                description = "Actividad acuática o ciclismo",
                category = "exercise",
                dayOfWeek = 5
            ),
            HabitEntity(
                title = "Cocinar saludable",
                description = "Preparar una comida nutritiva desde cero",
                category = "wellness",
                dayOfWeek = 5
            ),
            
            // Saturday
            HabitEntity(
                title = "Actividad recreativa",
                description = "Hacer algo que disfrutes: arte, música, deporte",
                category = "recreation",
                dayOfWeek = 6
            ),
            HabitEntity(
                title = "Descanso activo",
                description = "Actividad relajante como jardinería o paseo",
                category = "wellness",
                dayOfWeek = 6
            ),
            
            // Sunday
            HabitEntity(
                title = "Preparación para la semana",
                description = "Planificar y preparar para la semana siguiente",
                category = "wellness",
                dayOfWeek = 7
            ),
            HabitEntity(
                title = "Tiempo personal",
                description = "Dedicar tiempo a tus hobbies o intereses personales",
                category = "recreation",
                dayOfWeek = 7
            )
        )
        
        defaultHabits.forEach { habit ->
            insertHabit(habit)
        }
    }
}
