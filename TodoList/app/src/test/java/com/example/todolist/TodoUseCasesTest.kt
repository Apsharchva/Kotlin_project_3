package com.example.todolist

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class FakeTodoDataSource(private val dtos: List<TodoItemDto>) : TodoDataSource {
    override fun getTodos(): List<TodoItemDto> = dtos
}

class TodoUseCasesTest {

    private val sample = listOf(
        TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    private fun repository() = TodoRepositoryImpl(FakeTodoDataSource(sample))

    @Test
    fun getTodosUseCase_returnsThreeTasks() = runTest {
        val getTodos = GetTodosUseCase(repository())
        assertEquals(3, getTodos().size)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repository = repository()
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)

        val before = getTodos().first { it.id == 1 }.isCompleted
        toggleTodo(1)
        val after = getTodos().first { it.id == 1 }.isCompleted

        assertNotEquals(before, after)
    }
}