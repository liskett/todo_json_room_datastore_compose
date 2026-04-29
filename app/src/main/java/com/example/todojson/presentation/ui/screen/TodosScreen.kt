package com.example.todojson.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.todojson.presentation.factory.provideTodosViewModel
import com.example.todojson.presentation.ui.component.TodoCard
import com.example.todojson.presentation.viewmodel.TodosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodosScreen(
    navController: NavController
) {
    val context = LocalContext.current
    val viewModel: TodosViewModel = viewModel(
        factory = provideTodosViewModel(context)
    )

    val todos by viewModel.todos.collectAsStateWithLifecycle()

    val completedColorEnabled by viewModel.completedColorEnabled.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Todo List") },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text("Цвет завершенных", modifier = Modifier.padding(end = 8.dp))
                        Switch(
                            checked = completedColorEnabled,
                            onCheckedChange = { viewModel.toggleCompletedColor() }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("add_edit_todo/0")
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        }
    ) { paddingValues ->
        if (todos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Нет задач",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = todos,
                    key = { todo -> todo.id }
                ) { todo ->
                    TodoCard(
                        todo = todo,
                        onCheckedChange = { viewModel.toggleTodo(todo.id) },
                        onClick = {
                            navController.navigate("todo_detail/${todo.id}")
                        },
                        highlightCompleted = completedColorEnabled
                    )
                }
            }
        }
    }
}