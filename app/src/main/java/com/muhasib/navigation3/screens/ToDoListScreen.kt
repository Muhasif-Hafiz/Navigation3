package com.muhasib.navigation3.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.muhasib.navigation3.viewmodels.ToDoListViewModel

@Composable
fun ToDoListScreen(
     viewModel : ToDoListViewModel =viewModel(),
     onTodoClick: (String) -> Unit
) {

    val todoList by viewModel.todos.collectAsState()


    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Heading("My Todo List")
            }

            LazyColumn(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(todoList) { todo ->
                    EachTodo(todo){
                        onTodoClick(it)
                    }
                }
            }
        }
    }
}

@Composable
fun Heading(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(16.dp),
        fontSize = 26.sp,
        fontFamily = FontFamily.Cursive,
        fontWeight = FontWeight.Bold,
        color = Color(0xFFB71C1C)
    )
}

@Composable
fun EachTodo(title: String, onTodoClick : (String) ->Unit) {

    var isChecked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().clickable{onTodoClick(title)},
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = isChecked,
                onCheckedChange = { isChecked = it }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = if (isChecked) "Completed" else "Pending",
                    fontSize = 14.sp,
                    color = if (isChecked) Color(0xFF273bd2) else Color.Gray
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun PreviewTodo() {
    ToDoListScreen(){

    }
}
