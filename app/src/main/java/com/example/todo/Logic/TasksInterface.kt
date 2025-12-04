package com.example.todo.Logic

import com.example.todo.Models.TaskModel
import com.example.todo.Models.TasksList

interface TasksInterface {

    suspend fun readAll(): TasksList

    suspend fun addTask(task: TaskModel)

    suspend fun updateTask(newTask: TaskModel)

    suspend fun toggleTask(id: Int)

    suspend fun deleteTask(id: Int)
}