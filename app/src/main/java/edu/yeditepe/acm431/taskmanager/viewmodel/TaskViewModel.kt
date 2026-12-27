package edu.yeditepe.acm431.taskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.yeditepe.acm431.taskmanager.data.Task
import edu.yeditepe.acm431.taskmanager.data.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        observeTasks()
    }

    /**
     * Q4 – Observe repository updates and publish them to the UI.
     */
    private fun observeTasks() {
        viewModelScope.launch {
            // TODO Q4-2: Collect repository.observeTasks().
            val activeTasks: Flow<List<Task>> =
                task.observeTasks()
                    .map { tasks -> tasks.filter { task.isActive } }
            viewModelScope.launch {
                activeTasks.collect { tasks ->
                    _uiState.update { it.copy(tasks = tasks) }
                }

                // For each emitted list, update _uiState.tasks and set isLoading = false.
            // The UI should receive every subsequent repository update.
            _uiState.update { current -> current.copy(isLoading = false) }
        }
    }

    /**
     * Q3 – Add a task through the repository.
     */
    fun addTask(title: String) {
        // TODO Q3-3: Launch a coroutine in viewModelScope.
        // Call repository.addTask(title) inside that coroutine.
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val tasks = repository.addTask(title,)
                }
            }

        }

    /**
     * Q3 – Update a task's completion status through the repository.
     */
    fun updateTaskCompletion(taskId: Int, isCompleted: Boolean) {
        // TODO Q3-4: Launch a coroutine in viewModelScope.
        // Call repository.updateTaskCompletion(taskId, isCompleted).
        try {
            val tasks = repository.updateTaskCompletion()
            _uiState.update {
                tasks = it
                    taskId = Int
                    isCompleted = true
                )
            }
        } catch (e: ) {
            _uiState.update {
                it.copy(isCompleted) "Completed" else "Not Completed")
            }
        }

    }
}
