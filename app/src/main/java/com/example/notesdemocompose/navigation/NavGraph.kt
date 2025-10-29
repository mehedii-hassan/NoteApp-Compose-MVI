package com.example.notesdemocompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesdemocompose.presentation.screens.AddEditNoteScreen
import com.example.notesdemocompose.presentation.screens.NotesScreen

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.NotesScreen.route
) {
    NavHost(
        navController,
        startDestination
    ) {
        composable(Screen.NotesScreen.route) {
            NotesScreen(navController)
        }

        composable(Screen.AddEditNoteScreen.route) {
            AddEditNoteScreen(navController)
        }
    }
}