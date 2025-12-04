package com.example.todo.Models

import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.serialization.Serializable

@Serializable
data class TaskModel(
    val title: String,
    val checked: Boolean = false,
    val id:Int = 0
) : java.io.Serializable

@Serializable
data class TasksList(
    var tasksList: List<TaskModel> = emptyList(),
    val lastId: Int = 0
)
