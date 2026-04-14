package com.example.prac5_4.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.presentation.viewmodel.ITodoViewModel
import androidx.compose.foundation.layout.Arrangement

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoDetailScreen(
    todo: TodoItem,
    viewModel: ITodoViewModel,
    navController: NavController
) {
    var isEditing by remember { mutableStateOf(false) }
    var editedTitle by remember { mutableStateOf(todo.title) }
    var editedDescription by remember { mutableStateOf(todo.description) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Редактирование" else todo.title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Text("<-")
                    }
                },
                actions = {
                    if (!isEditing) {
                        IconButton(onClick = { isEditing = true }) {
                            Text("Edit")
                        }
                        IconButton(onClick = {
                            viewModel.deleteTodo(todo)
                            navController.popBackStack()
                        }) {
                            Text("Delete")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (isEditing) {
                OutlinedTextField(
                    value = editedTitle,
                    onValueChange = { editedTitle = it },
                    label = { Text("Название") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = editedDescription,
                    onValueChange = { editedDescription = it },
                    label = { Text("Описание") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { isEditing = false },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Отмена")
                    }
                    Button(
                        onClick = {
                            viewModel.updateTodo(
                                todo.copy(
                                    title = editedTitle,
                                    description = editedDescription
                                )
                            )
                            isEditing = false
                        },
                        modifier = Modifier.weight(1f),
                        enabled = editedTitle.isNotBlank()
                    ) {
                        Text("Сохранить")
                    }
                }
            } else {
                Text(
                    text = todo.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = todo.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (todo.isCompleted) "Выполнено" else "Не выполнено",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        viewModel.toggleTodo(todo.id)
                    }
                ) {
                    Text(if (todo.isCompleted) "Отметить как невыполненное" else "Отметить как выполненное")
                }
            }
        }
    }
}