package com.example.todoapp.repository

import com.example.todoapp.models.TodoItem

class TodoRepository {
    private val todos = mutableListOf<TodoItem>()
    private var nextId = 0

    fun getTodos(): List<TodoItem> = todos

    fun addTodo(text: String) {
        if (text.isNotBlank()) {
            todos.add(TodoItem(nextId++, text))
        }
    }

    fun removeTodo(item: TodoItem) {
        todos.remove(item)
    }

    fun getTodoById(id: Int): TodoItem? {
        return todos.find { it.id == id }
    }

    fun updateTodo(id: Int, newText: String) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1 && newText.isNotBlank()) {
            todos[index] = todos[index].copy(text = newText)
        }
    }

}