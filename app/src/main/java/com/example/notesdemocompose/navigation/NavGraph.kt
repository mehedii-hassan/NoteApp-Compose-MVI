package com.example.notesdemocompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesdemocompose.presentation.screens.AddEditNoteScreen
import com.example.notesdemocompose.presentation.screens.NotesScreen

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = "note_screen"
) {
    NavHost(
        navController,
        startDestination
    ) {
        composable(route = "note_screen") {
            NotesScreen(navController)
        }

        composable("add_edit_note_screen") {
            AddEditNoteScreen()
        }
    }
}