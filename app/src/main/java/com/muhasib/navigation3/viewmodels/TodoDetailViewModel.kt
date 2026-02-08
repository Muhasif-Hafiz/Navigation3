package com.muhasib.navigation3.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoDetailViewModel(
    private val todo : String
) : ViewModel() {


    init {

        println("TodoDetailViewModel initialized with todo: $todo")
    }
    private val _state = MutableStateFlow(TodoDetail(todo = todo))
    val state = _state.asStateFlow()

    override fun onCleared() {
        super.onCleared()
        println("TodoDetailViewModel Closed")

    }
}



data class  TodoDetail(
    val todo : String
)