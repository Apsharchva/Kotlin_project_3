package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(private val dataSource: TodoDataSource) : TodoRepository {

    private var cache: MutableList<TodoItem>? = null

    private suspend fun items(): MutableList<TodoItem> {
        cache?.let { return it }
        val loaded = withContext(Dispatchers.IO) {
            dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }
        cache = loaded
        return loaded
    }

    override suspend fun getTodos(): List<TodoItem> = items().toList()

    // Статус меняется только локально, в памяти
    override suspend fun toggleTodo(id: Int) {
        val list = items()
        val index = list.indexOfFirst { it.id == id }
        if (index >= 0) {
            list[index] = list[index].copy(isCompleted = !list[index].isCompleted)
        }
    }
}

private fun TodoItemDto.toDomain() = TodoItem(id, title, description, isCompleted)