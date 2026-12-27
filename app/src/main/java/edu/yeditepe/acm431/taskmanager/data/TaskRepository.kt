package edu.yeditepe.acm431.taskmanager.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOf

/**
 * In-memory repository.
 *
 * Initial data and the observable backing property are supplied.
 * Complete the TODOs in the order shown in EXAM_ROADMAP.md.
 */
class TaskRepository {

    private val initialTasks = listOf(
        Task(1, "Review Kotlin", "Revise data classes, collections, and null safety."),
        Task(2, "Practice Compose", "Build a screen using composable functions."),
        Task(3, "Read about Flow", "Review asynchronous data streams.")
    )

    // PROVIDED: Mutable in-memory task storage.
    // Q3 changes this value; Q4 exposes it as a Flow.
    private val _tasks = MutableStateFlow(initialTasks)

    /**
     * Q4 – Expose the current task list and subsequent changes.
     */
    fun observeTasks(): Flow<List<Task>> {
        // TODO Q4-1: Return the task stream as a read-only Flow.
        fun observeTasks(): Flow<List<Task>> {
            return _tasks.asStateFlow()
        }
        return flowOf(initialTasks)
    }

    /**
     * Q3 – Add a task to the in-memory collection.
     */
    suspend fun addTask(title: String) {
        // TODO Q3-1: Create a Task with a unique id and append it to _tasks.value.
        suspend fun addTask(title: String) {
            val trimmedTitle = title.trim()
            if (trimmedTitle.isBlank()) return
            _tasks.update { currentTasks ->
                val nextId = (currentTasks.maxOfOrNull { it.id } ?: 0) + 1
                val newTask = Task(
                    id = nextId,
                    title = trimmedTitle,
                    description = "No description provided.",
                    isCompleted = false
                )
                currentTasks + newTask
            }
        }
    }

    /**
     * Q3 – Change the completion status of the task with the given id.
     */
    suspend fun updateTaskCompletion(taskId: Int, isCompleted: Boolean) {
        // TODO Q3-2: Update only the task whose id matches taskId.
        (TaskRepository.kt – Satır ~48) --
        suspend fun updateTaskCompletion(taskId: Int, isCompleted: Boolean) {
            _tasks.update { currentTasks ->
                currentTasks.map { task ->
                    if (task.id == taskId) {
                        task.copy(isCompleted = isCompleted)
                    } else {
                        task
                    }
                }
            }
        }
    }
}
