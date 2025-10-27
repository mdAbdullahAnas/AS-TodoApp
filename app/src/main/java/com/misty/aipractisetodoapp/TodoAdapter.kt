package com.misty.aipractisetodoapp

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.misty.aipractisetodoapp.databinding.ItemTodoBinding

class TodoAdapter(
    private var todos: List<Todo>,
    private val onItemClicked: (Todo) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(val binding: ItemTodoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todos[position]
        holder.binding.checkBox.apply {
            text = todo.title
            isChecked = todo.isChecked
            paintFlags = if (isChecked) paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            else paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

            setOnClickListener {
                onItemClicked(todo)  // pass object
            }
        }
    }

    override fun getItemCount(): Int = todos.size

    fun updateList(newList: List<Todo>) {
        todos = newList
        notifyDataSetChanged()
    }
}
