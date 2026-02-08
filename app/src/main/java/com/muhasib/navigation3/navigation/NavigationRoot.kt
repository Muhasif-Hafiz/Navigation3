package com.muhasib.navigation3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.muhasib.navigation3.auth.AuthNavigation
import com.muhasib.navigation3.screens.ToDoNavigation


@Composable
fun NavigationRoot() {

    val rootBackStack = rememberNavBackStack(Routes.Auth)

    NavDisplay(
        backStack = rootBackStack, entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
        ),

        entryProvider = entryProvider {

            entry<Routes.Auth> {

                AuthNavigation{
                    rootBackStack.remove(Routes.Auth)
                    rootBackStack.add(Routes.Todo)
                }

            }
            entry<Routes.Todo> {

                ToDoNavigation()
            }
        }
    )
}