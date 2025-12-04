package com.example.todo.Models

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object TasksListSerializable: Serializer<TasksList> {
    override val defaultValue: TasksList
        get() = TasksList()

    override suspend fun readFrom(input: InputStream): TasksList {
        return try {
            val bytes = input.readBytes()
            if (bytes.isEmpty()) return defaultValue
            Json.Default.decodeFromString(TasksList.serializer(), bytes.decodeToString())
        } catch (e: SerializationException) {
            throw CorruptionException("Cannot read tasks", e)
        } catch (e: Exception) {
            defaultValue
        }
    }

    override suspend fun writeTo(
        t: TasksList,
        output: OutputStream
    ) {
        output.write(
            Json.Default.encodeToString(TasksList.serializer(), t).encodeToByteArray()
        )
    }
}