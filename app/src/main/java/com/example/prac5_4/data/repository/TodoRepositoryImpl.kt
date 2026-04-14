package com.example.prac5_4.data.repository

import com.example.prac5_4.data.local.TodoDao
import com.example.prac5_4.data.local.TodoJsonDataSource
import com.example.prac5_4.data.local.preferences.PreferencesDataStore
import com.example.prac5_4.data.model.TodoEntity
import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    private val dao: TodoDao,
    private val jsonDataSource: TodoJsonDataSource,
    private val preferencesDataStore: PreferencesDataStore
) : TodoRepository {

    override fun getTodos(): Flow<List<TodoItem>> {
        return dao.getAllTodos().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun insertTodo(todo: TodoItem) {
        dao.insertTodo(todo.toEntity())
    }

    override suspend fun updateTodo(todo: TodoItem) {
        dao.updateTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: TodoItem) {
        dao.deleteTodo(todo.toEntity())
    }

    override suspend fun toggleTodo(id: Int) {
        val todo = dao.getTodoById(id)
        todo?.let {
            dao.updateTodo(it.copy(isCompleted = !it.isCompleted))
        }
    }

    override suspend fun loadInitialTodosFromJson() {
        if (dao.getCount() == 0) {
            val todos = jsonDataSource.getTodos().map { dto ->
                TodoEntity(
                    title = dto.title,
                    description = dto.description,
                    isCompleted = dto.isCompleted
                )
            }
            if (todos.isNotEmpty()) {
                dao.insertAll(todos)
            }
        }
    }

    override fun isCompletedColorEnabled(): Flow<Boolean> {
        return preferencesDataStore.isCompletedColorEnabled
    }

    override suspend fun setCompletedColorEnabled(enabled: Boolean) {
        preferencesDataStore.setCompletedColorEnabled(enabled)
    }

    private fun TodoItem.toEntity(): TodoEntity {
        return TodoEntity(
            id = this.id,
            title = this.title,
            description = this.description,
            isCompleted = this.isCompleted
        )
    }

    private fun TodoEntity.toDomainModel(): TodoItem {
        return TodoItem(
            id = this.id,
            title = this.title,
            description = this.description,
            isCompleted = this.isCompleted
        )
    }
}