package com.muhasib.navigation3.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    sharedViewModel: SharedViewModel,
    onLogin : ()->Unit,
    onRegister : ()->Unit
) {

    val localCounter by viewModel.counter.collectAsStateWithLifecycle()
    val sharedCounter by sharedViewModel.counter.collectAsStateWithLifecycle()


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {


        Button(
            onClick = sharedViewModel::bump
        ){

            Text("Shared Counter $sharedCounter")
        }

        Button(
            onClick = viewModel::bump
        ){

            Text("Local Counter $localCounter")
        }

        Button(
            onClick = onLogin
        ){

            Text("Login")
        }
        Button(
            onClick = onRegister
        ){

            Text("Register")
        }

    }

}