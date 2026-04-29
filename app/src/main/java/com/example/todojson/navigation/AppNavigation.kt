package com.example.todojson.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todojson.presentation.ui.screen.AddEditTodoScreen
import com.example.todojson.presentation.ui.screen.TodoDetailScreen
import com.example.todojson.presentation.ui.screen.TodosScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "todos"
    ) {
        composable("todos") {
            TodosScreen(navController = navController)
        }

        composable(
            "todo_detail/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: 0
            TodoDetailScreen(
                todoId = todoId,
                onBack = { navController.popBackStack() },
                onEditClick = {
                    navController.navigate("add_edit_todo/$todoId")
                }
            )
        }

        composable(
            "add_edit_todo/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: 0
            AddEditTodoScreen(
                todoId = todoId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}