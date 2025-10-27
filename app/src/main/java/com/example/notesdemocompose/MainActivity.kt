package com.example.notesdemocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.notesdemocompose.navigation.NavGraph
import com.example.notesdemocompose.presentation.screens.AddEditNoteScreen
import com.example.notesdemocompose.presentation.screens.NotesScreen
import com.example.notesdemocompose.ui.theme.NotesDemoComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotesDemoComposeTheme {

                //NotesScreen()
                NavGraph()
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
   /* NotesDemoComposeTheme {
        Greeting("Android")
    }*/
    NotesScreen(rememberNavController())
}