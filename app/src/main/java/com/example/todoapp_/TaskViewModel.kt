package com.example.todoapp_

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TaskDatabase.getDatabase(application).taskDao()
    val allTasks: LiveData<List<Task>> = dao.getAllTasks().asLiveData()

    fun addTask(title: String, desc: String) = viewModelScope.launch {
        dao.insert(Task(title = title, description = desc))
    }

    fun toggleTask(task: Task, isChecked: Boolean) = viewModelScope.launch {
        dao.update(task.copy(isCompleted = isChecked))
    }

    fun deleteTask(task: Task) = viewModelScope.launch {
        dao.delete(task)
    }
}