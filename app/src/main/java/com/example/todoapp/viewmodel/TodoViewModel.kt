package com.example.todoapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.todoapp.models.TodoItem
import com.example.todoapp.repository.TodoRepository

class TodoViewModel(
    private val repository: TodoRepository = TodoRepository()
) : ViewModel() {

    var todoList = mutableStateListOf<TodoItem>()
        private set

    init {
        todoList.addAll(repository.getTodos())
    }

    fun addTodo(text: String) {
        repository.addTodo(text)
        refreshList()
    }

    fun removeTodo(item: TodoItem) {
        repository.removeTodo(item)
        refreshList()
    }

    fun updateTodo(id: Int, newText: String) {
        repository.updateTodo(id, newText)
        refreshList()
    }

    private fun refreshList() {
        todoList.clear()
        todoList.addAll(repository.getTodos())
    }
}
