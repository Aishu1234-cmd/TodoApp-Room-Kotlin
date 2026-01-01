package com.example.todoapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.data.Task
import com.example.todoapp.viewmodel.TaskViewModel

class MainActivity : AppCompatActivity() {

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTask = findViewById<EditText>(R.id.etTask)
        val btnAddTask = findViewById<Button>(R.id.btnAddTask)
        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)

        val adapter = TaskAdapter { task ->
            taskViewModel.delete(task)
        }

        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        taskViewModel.allTasks.observe(this) { tasks ->
            adapter.setTasks(tasks)
        }

        btnAddTask.setOnClickListener {
            val taskText = etTask.text.toString().trim()

            if (taskText.isEmpty()) {
                etTask.error = "Task cannot be empty"
            } else {
                taskViewModel.insert(Task(title = taskText))
                etTask.text.clear()
            }
        }
    }
}