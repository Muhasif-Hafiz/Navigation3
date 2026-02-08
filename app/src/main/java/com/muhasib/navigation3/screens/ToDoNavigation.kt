package com.muhasib.navigation3.screens

import androidx.compose.runtime.Composable

import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

import com.muhasib.navigation3.navigation.Routes

@Composable
fun ToDoNavigation() {
    val toDoBackStack = rememberNavBackStack(Routes.Todo.ToDoList)

    NavDisplay(
        backStack = toDoBackStack, entryProvider = entryProvider {
            entry<Routes.Todo.ToDoList> {

                ToDoListScreen(
                    onTodoClick = {
                        toDoBackStack.add(Routes.Todo.ToDoDetail(it))
                    }
                )

            }

            entry<Routes.Todo.ToDoDetail> { key ->
                ToDoDetailScreen(
                    todo = key.todo
                )
            }
        }

    )
}