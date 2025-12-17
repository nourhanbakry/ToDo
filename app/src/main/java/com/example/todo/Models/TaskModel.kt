package com.example.todo.Models

data class TaskModel(
    val title: String,
    val checked: Boolean = false,
    val id: Int? = null,
)
