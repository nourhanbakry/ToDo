package com.example.todo.UI

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.todo.Logic.TasksAdapter
import com.example.todo.Logic.TasksListener
import com.example.todo.Logic.TasksReposotary
import com.example.todo.Logic.TasksSavedListener
import com.example.todo.Models.TaskModel
import com.example.todo.Models.TasksList
import com.example.todo.databinding.ActivityMainBinding
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class MainActivity : AppCompatActivity(), TasksListener, TasksSavedListener {
    lateinit var reposotary: TasksReposotary
    lateinit var adapter: TasksAdapter
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        reposotary= TasksReposotary(this)
        val myTasksList = runBlocking { reposotary.readAll().tasksList }
        adapter = TasksAdapter(myTasksList, this)
        binding.tasksRecycler.adapter = adapter
        binding.FABBTN.setOnClickListener {
            val fragment = AddTaskFragment.newInstance(true, null)
            fragment.show(supportFragmentManager, "add")
        }
    }

    override fun onToggle(id: Int) {
       lifecycleScope.launch {
           reposotary.toggleTask(id)
           val newList = reposotary.readAll().tasksList
           adapter.updateList(newList)

       }
    }

    override fun onDelete(id: Int) {
        lifecycleScope.launch {
            reposotary.deleteTask(id)
            val newList = reposotary.readAll().tasksList
            adapter.updateList(newList)

        }
    }

    override fun onEdit(task: TaskModel) {
        val fragment = AddTaskFragment.newInstance(false, task)
        fragment.show(supportFragmentManager, "edit")
    }

    override fun onTaskSaved(newTask: TaskModel) {
        lifecycleScope.launch {
            reposotary.addTask(newTask)
            val newList = reposotary.readAll().tasksList
            adapter.updateList(newList)

        }
    }

    override fun onTaskUpdated(updatedTask: TaskModel) {
        lifecycleScope.launch {
            reposotary.updateTask(updatedTask)
            val newList = reposotary.readAll().tasksList
            adapter.updateList(newList)

        }
    }
}