package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto

interface TodoDataSource {
    fun getTodos(): List<TodoItemDto>
}