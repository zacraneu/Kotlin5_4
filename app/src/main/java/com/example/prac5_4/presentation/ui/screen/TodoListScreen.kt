package com.example.prac5_4.presentation.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.presentation.viewmodel.ITodoViewModel
import androidx.compose.ui.platform.testTag
import com.example.prac5_4.presentation.ui.component.AddTodoDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(viewModel: ITodoViewModel, navController: NavController) {
    val todos by viewModel.todos.collectAsState()
    val completedColorEnabled by viewModel.isCompletedColorEnabled.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Задачи") },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Цвет завершенных")
                        Spacer(modifier = Modifier.width(8.dp))
                        Switch(
                            checked = completedColorEnabled,
                            onCheckedChange = { viewModel.setCompletedColorEnabled(it) }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("+")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(todos) { todo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { navController.navigate("detail/${todo.id}") },
                    shape = MaterialTheme.shapes.medium,
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (completedColorEnabled && todo.isCompleted) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = todo.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = todo.description,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Checkbox(
                            checked = todo.isCompleted,
                            onCheckedChange = { viewModel.toggleTodo(todo.id) },
                            modifier = Modifier.testTag("todoCheckbox_${todo.id}")
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddTodoDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { title: String, description: String ->
                viewModel.addTodo(
                    TodoItem(
                        id = 0,
                        title = title,
                        description = description,
                        isCompleted = false
                    )
                )
                showAddDialog = false
            }
        )
    }
}