package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail/{todoId}"
    fun detail(id: Int) = "detail/$id"
}

@Composable
fun AppNavigation(
    viewModel: TodoViewModel,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val todos by viewModel.todos.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST,
        modifier = modifier
    ) {
        composable(Routes.LIST) {
            TodoListScreen(
                todos = todos,
                onTodoClick = { navController.navigate(Routes.detail(it)) },
                onToggle = viewModel::onToggle
            )
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("todoId")
            TodoDetailScreen(
                todo = todos.find { it.id == id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}