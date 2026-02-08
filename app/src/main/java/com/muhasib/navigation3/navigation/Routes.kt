package com.muhasib.navigation3.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes : NavKey {

    @Serializable
    data object Auth : Routes, NavKey {

        @Serializable
        data object Login :Routes, NavKey

        @Serializable
        data object Registration : Routes, NavKey

    }


    @Serializable
    data object Todo : Routes, NavKey {

        @Serializable
        data object ToDoList : Routes, NavKey

        @Serializable
        data class ToDoDetail(val todo: String) : Routes, NavKey
    }

}