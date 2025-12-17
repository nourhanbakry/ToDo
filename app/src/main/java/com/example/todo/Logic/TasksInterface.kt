package com.example.todo.Logic

import com.example.todo.Models.TaskModel

interface TasksInterface {

    fun readAll(): ArrayList<TaskModel>

    fun addTask(task: TaskModel):Boolean

    fun updateTask(newTask: TaskModel):Boolean

    fun toggleTask(id: Int):Boolean

    fun deleteTask(id: Int):Boolean
}