package com.example.todo.Logic

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.todo.Models.TaskModel


class TasksReposotary(val context: Context): TasksInterface, SQLiteOpenHelper(context,DB_NAME,null,DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase?) {
        val sql = "CREATE TABLE $DB_TABLE_NAME " +
                "($CLN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$CLN_TITLE TEXT UNIQUE, " +
                "$CLN_CHECKED INTEGER)"
        db?.execSQL(sql)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {}
    override fun readAll(): ArrayList<TaskModel> {
        val tasks: ArrayList<TaskModel> = arrayListOf()
        val tasksCursor=readableDatabase.rawQuery("SELECT * FROM $DB_TABLE_NAME",null)
        if (tasksCursor.moveToFirst()){
            do {
                val taskID = tasksCursor.getInt(tasksCursor.getColumnIndex(CLN_ID))
                val taskTitle = tasksCursor.getString(tasksCursor.getColumnIndex(CLN_TITLE))
                val taskChecked = tasksCursor.getInt(tasksCursor.getColumnIndex(CLN_CHECKED))
                val taskModel = TaskModel(taskTitle,taskChecked,taskID)
                tasks.add(taskModel)
            }while (tasksCursor.moveToNext())
        }
        tasksCursor.close()
        return tasks;
    }
    override fun addTask(task: TaskModel): Boolean {
        val contentValues = ContentValues().apply {
            put(CLN_TITLE,task.title)
            put(CLN_CHECKED,task.checked)
        }
        val result = writableDatabase.insert(DB_TABLE_NAME,null,contentValues)
        return result.toInt() != -1
    }
    override fun updateTask(newTask: TaskModel):Boolean {
        val contentValues = ContentValues().apply {
            put(CLN_TITLE, newTask.title)
            put(CLN_CHECKED, newTask.checked)
        }

        val whereClause = "$CLN_ID = ?"
        val whereArgs = arrayOf(newTask.id.toString())

        val result = writableDatabase.update(
            DB_TABLE_NAME,
            contentValues,
            whereClause,
            whereArgs
        )

        return result > 0
    }
    override fun toggleTask(id: Int): Boolean {
        val sql = """
        UPDATE $DB_TABLE_NAME
        SET $CLN_CHECKED = CASE 
            WHEN $CLN_CHECKED = 1 THEN 0 
            ELSE 1 
        END
        WHERE $CLN_ID = ?
    """

        val result = writableDatabase.compileStatement(sql).apply {
            bindLong(1, id.toLong())
        }.executeUpdateDelete()

        return result > 0
    }
    override fun deleteTask(id: Int):Boolean {
        val whereClause = "$CLN_ID = ?"
        val whereArgs = arrayOf(id.toString())
        val result = writableDatabase.delete(DB_TABLE_NAME,whereClause,whereArgs)
        return result > 0
    }

    companion object{
        const val DB_NAME:String = "Tasks"
        const val DB_TABLE_NAME: String = "Task_Data"
        const val CLN_ID = "Id"
        const val  CLN_TITLE = "Title"
        const val  CLN_CHECKED = "Checked"
        var DB_VERSION:Int = 1
    }

}