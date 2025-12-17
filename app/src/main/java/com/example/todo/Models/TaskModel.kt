package com.example.todo.Models


data class TaskModel(
    val title: String,
    val checked:Int = 0,
    val id: Int? = null,
): java.io.Serializable
