package com.example.todo.Logic

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.Models.TaskModel
import com.example.todo.Models.TasksList
import com.example.todo.R

class TasksAdapter(var tasksList: List<TaskModel>, val listener: TasksListener): RecyclerView.Adapter<TasksAdapter.TaskViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.task_item,parent,false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        val task = tasksList[position]
        holder.checkBox.text = task.title
        holder.checkBox.isChecked = task.checked
        holder.checkBox.setOnClickListener {
            listener.onToggle(task.id)
        }
        holder.delete.setOnClickListener {
            listener.onDelete(task.id)
        }
        holder.edit.setOnClickListener {
            listener.onEdit(task)
        }
    }

    override fun getItemCount(): Int = tasksList.size

    fun updateList(newTasks: List<TaskModel>) {
        tasksList = newTasks
        notifyDataSetChanged()
    }

    class TaskViewHolder(taskItem: View) : RecyclerView.ViewHolder(taskItem){
         val checkBox: CheckBox = taskItem.findViewById(R.id.task_check_box)
         val card: CardView = taskItem.findViewById(R.id.task_card)
         val edit: ImageView= taskItem.findViewById(R.id.edit_icon)
         val delete: ImageView= taskItem.findViewById(R.id.delete_icon)

    }
}