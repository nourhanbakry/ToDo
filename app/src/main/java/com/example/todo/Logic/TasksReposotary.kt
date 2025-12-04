package com.example.todo.Logic

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.todo.Models.TaskModel
import com.example.todo.Models.TasksList
import com.example.todo.Models.TasksListSerializable
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.first

const val FILE_NAME = "TASKS"

class TasksReposotary(val context: Context): TasksInterface {
    private val Context.ds: DataStore<TasksList> by dataStore(FILE_NAME, TasksListSerializable)
    private val dataStoreInstance = context.ds
    override suspend fun readAll(): TasksList = dataStoreInstance.data.first()
    override suspend fun addTask(task: TaskModel) {
       dataStoreInstance.updateData {
           currentDataTasks ->
           val newID = currentDataTasks.lastId + 1
           val newTask = task.copy(id = newID)
           val updatedList = currentDataTasks.tasksList + newTask
           currentDataTasks.copy(tasksList = updatedList, lastId = newID)
       }
    }

    override suspend fun updateTask(newTask: TaskModel) {
        dataStoreInstance.updateData { currentDataTasks ->
            val updatedList = currentDataTasks.tasksList.map { oldTask ->
                if (oldTask.id == newTask.id ) newTask else oldTask
            }.toPersistentList()
            currentDataTasks.copy(tasksList = updatedList)
        }
    }

    override suspend fun toggleTask(id: Int) {
        dataStoreInstance.updateData {currentDataTasks ->
            val updatedList = currentDataTasks.tasksList.map {
                oldTask ->
                if (oldTask.id == id ) oldTask.copy(checked = !oldTask.checked) else oldTask
            }

            currentDataTasks.copy(tasksList = updatedList)
        }
    }

    override suspend fun deleteTask(id: Int) {
        dataStoreInstance.updateData { currentDataTasks ->
            val updatedList = currentDataTasks.tasksList.filter {
                oldTask ->
                oldTask.id != id
            }.toPersistentList()

            currentDataTasks.copy(tasksList = updatedList)
        }

    }


}