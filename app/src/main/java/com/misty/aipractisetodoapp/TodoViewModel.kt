package com.misty.aipractisetodoapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {
    private val _todos = MutableLiveData<MutableList<Todo>>(mutableListOf())
    val todos: LiveData<MutableList<Todo>> = _todos

    fun addTodo(todo: Todo) {
        _todos.value?.add(todo)
        _todos.value = _todos.value
    }

    fun toggleTodo(todo: Todo) {
        val currentList = _todos.value ?: return
        val index = currentList.indexOfFirst { it.title == todo.title }
        if (index != -1) {
            currentList[index].isChecked = !currentList[index].isChecked
            _todos.value = currentList
        }
    }


    fun getPendingTasks(): List<Todo> {
        return _todos.value?.filter { !it.isChecked } ?: emptyList()
    }

    fun getCompletedTasks(): List<Todo> {
        return _todos.value?.filter { it.isChecked } ?: emptyList()
    }
}
