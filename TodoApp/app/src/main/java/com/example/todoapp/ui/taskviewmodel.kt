package com.example.todoapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDatabase
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val taskDao = TaskDatabase
        .getDatabase(application)
        .taskDao()

    val allTasks = taskDao.getAllTasks()

    fun insert(task: Task) {
        viewModelScope.launch {
            taskDao.insertTask(task)
        }
    }

    fun update(task: Task) {
        viewModelScope.launch {
            taskDao.updateTask(task)
        }
    }

    fun delete(task: Task) {
        viewModelScope.launch {
            taskDao.deleteTask(task)
        }
    }
}