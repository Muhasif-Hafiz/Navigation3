package com.muhasib.navigation3.auth

import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.muhasib.navigation3.navigation.Routes

@Composable
fun AuthNavigation(
    onLogin : () ->Unit
) {

    val authBackStack = rememberNavBackStack(Routes.Auth.Login)
    val sharedViewModel : SharedViewModel = viewModel { SharedViewModel() }

    NavDisplay(
        backStack = authBackStack,
        entryDecorators = listOf(

            rememberSaveableStateHolderNavEntryDecorator()
        ),

        entryProvider = entryProvider {
            entry<Routes.Auth.Login> {
                LoginScreen(
                    viewModel = viewModel { LoginViewModel() },
                    sharedViewModel = sharedViewModel,
                    onLogin = { onLogin() },
                    onRegister = {
                        authBackStack.add(Routes.Auth.Registration)
                    }

                )
            }

            entry<Routes.Auth.Registration> {

                RegisterScreen(
                    viewModel = viewModel { RegisterViewModel() },
                    sharedViewModel = sharedViewModel,
                )
            }
        }

    )
}