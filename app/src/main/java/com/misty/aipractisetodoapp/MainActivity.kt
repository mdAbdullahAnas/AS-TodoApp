package com.misty.aipractisetodoapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.misty.aipractisetodoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TodoViewModel by viewModels()

    private lateinit var pendingAdapter: TodoAdapter
    private lateinit var completedAdapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        pendingAdapter = TodoAdapter(emptyList()) { todo ->
            viewModel.toggleTodo(todo)
        }

        completedAdapter = TodoAdapter(emptyList()) { todo ->
            viewModel.toggleTodo(todo)
        }


        binding.recyclerViewPending.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewPending.adapter = pendingAdapter

        binding.recyclerViewCompleted.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCompleted.adapter = completedAdapter

        binding.buttonAdd.setOnClickListener {
            val taskTitle = binding.editTextTask.text.toString()
            if (taskTitle.isNotBlank()) {
                viewModel.addTodo(Todo(taskTitle))
                binding.editTextTask.text.clear()
                refreshAdapters()
            }
        }

        viewModel.todos.observe(this) {
            refreshAdapters()
        }
    }

    private fun refreshAdapters() {
        pendingAdapter.updateList(viewModel.getPendingTasks())
        completedAdapter.updateList(viewModel.getCompletedTasks())
    }
}
