package com.example.prac5_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.prac5_4.data.local.TodoDatabase
import com.example.prac5_4.data.local.TodoJsonDataSource
import com.example.prac5_4.data.local.preferences.PreferencesDataStore
import com.example.prac5_4.data.repository.TodoRepositoryImpl
import com.example.prac5_4.domain.usecase.*
import com.example.prac5_4.presentation.viewmodel.TodoViewModel
import com.example.prac5_4.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = TodoDatabase.getDatabase(this)
        val dao = database.todoDao()
        val jsonDataSource = TodoJsonDataSource(this)
        val preferencesDataStore = PreferencesDataStore(this)

        val repository = TodoRepositoryImpl(dao, jsonDataSource, preferencesDataStore)

        val getTodosUseCase = GetTodosUseCase(repository)
        val insertTodoUseCase = InsertTodoUseCase(repository)
        val updateTodoUseCase = UpdateTodoUseCase(repository)
        val deleteTodoUseCase = DeleteTodoUseCase(repository)
        val toggleTodoUseCase = ToggleTodoUseCase(repository)
        val loadInitialTodosUseCase = LoadInitialTodosUseCase(repository)
        val getCompletedColorEnabledUseCase = GetCompletedColorEnabledUseCase(repository)
        val setCompletedColorEnabledUseCase = SetCompletedColorEnabledUseCase(repository)

        val viewModel = TodoViewModel(
            getTodosUseCase,
            insertTodoUseCase,
            updateTodoUseCase,
            deleteTodoUseCase,
            toggleTodoUseCase,
            loadInitialTodosUseCase,
            getCompletedColorEnabledUseCase,
            setCompletedColorEnabledUseCase
        )

        setContent {
            AppNavGraph(viewModel)
        }
    }
}