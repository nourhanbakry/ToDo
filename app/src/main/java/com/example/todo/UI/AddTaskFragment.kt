package com.example.todo.UI

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.example.todo.Logic.TasksSavedListener
import com.example.todo.Models.TaskModel
import com.example.todo.R
import com.example.todo.databinding.FragmentAddTaskBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class AddTaskFragment: BottomSheetDialogFragment(){
    lateinit var binding: FragmentAddTaskBinding
    private var listener: TasksSavedListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as? TasksSavedListener
    }

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddTaskBinding.inflate(inflater,container,false)
        dialog?.window?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (!isNew && task != null) {
            binding.addTaskEt.setText(task!!.title)
            binding.saveBtn.text = "Update"
        }
        binding.addTaskEt.addTextChangedListener{
            binding.saveBtn.isEnabled = it?.isNotEmpty() == true
        }

        binding.saveBtn.setOnClickListener {
            val title = binding.addTaskEt.text.toString()
            if (isNew){
                val newTask= TaskModel(title)
                listener?.onTaskSaved(newTask)
            } else {
                val updatedTask = task!!.copy(title = title)
                listener?.onTaskUpdated(updatedTask)
            }
            dismiss()
        }
    }



    companion object {
        fun newInstance(isNew: Boolean, task: TaskModel? = null): AddTaskFragment {
            val addTaskFragment = AddTaskFragment()
            val bundle = Bundle().apply {
                putBoolean("isNew", isNew)
                putSerializable("task", task)
            }
            addTaskFragment.arguments = bundle
            return addTaskFragment
        }
    }

    private val isNew by lazy { arguments?.getBoolean("isNew") ?: true }
    private val task by lazy { arguments?.getSerializable("task") as? TaskModel }

}