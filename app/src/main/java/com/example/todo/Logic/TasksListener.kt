package com.example.todo.Logic

import com.example.todo.Models.TaskModel

interface TasksListener {
    fun onToggle(id: Int)
    fun onDelete(id: Int)
    fun onEdit(task: TaskModel)
}