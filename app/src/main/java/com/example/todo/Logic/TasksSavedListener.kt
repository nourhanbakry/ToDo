package com.example.todo.Logic

import com.example.todo.Models.TaskModel

interface TasksSavedListener {
    fun onTaskSaved(newTask: TaskModel)
    fun onTaskUpdated(updatedTask: TaskModel)
}