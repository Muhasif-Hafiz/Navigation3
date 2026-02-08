package com.muhasib.navigation3.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.muhasib.navigation3.viewmodels.TodoDetailViewModel

@Composable
fun ToDoDetailScreen(
    todo : String,
    viewModel: TodoDetailViewModel = viewModel{
        TodoDetailViewModel(todo)
    }
) {


    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.secondaryContainer),
        contentAlignment = Alignment.Center
    ) {

        Text(todo)


    }

}