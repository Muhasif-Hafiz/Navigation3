package com.muhasib.navigation3.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ToDoListViewModel : ViewModel() {

    private val _todos = MutableStateFlow(
        (1..100).map { "Todo $it" }
    )
    val todos = _todos.asStateFlow()
}