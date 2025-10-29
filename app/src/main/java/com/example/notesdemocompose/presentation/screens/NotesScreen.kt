package com.example.notesdemocompose.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.notesdemocompose.domain.model.Note
import kotlinx.coroutines.launch

@Composable
fun NotesScreen(
    navController: NavController,
    noteList: List<Note> = emptyList()
) {
    val context = LocalContext.current
    val viewmodel = hiltViewModel<HomeViewmodel>()
    viewmodel.onEvent(NotesEvent.ShowNotes)



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFEB3B)),
        contentAlignment = Alignment.BottomEnd
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF9F7FC))
                .padding(15.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Your Note",
                    style = MaterialTheme.typography.titleLarge
                )


                IconButton(
                    onClick = {

                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = null
                    )
                }
            }


            LazyColumn {

                items(viewmodel.noteList.value) { noteItem ->
                    NoteItem(
                        note = noteItem,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                /* navController.navigate(
                                     Screen.AddEditNoteScreen.route +
                                             "?noteId=${note.id}&noteColor=${note.color}"
                                 )*/
                                Toast.makeText(context, "Clicked pos  $noteItem", Toast.LENGTH_SHORT).show()
                            },
                        onDeleteClick = {
                            /* viewModel?.onEvent(NotesEvent.DeleteNote(note))
                             scope.launch {
                                 val result = scaffoldState.snackbarHostState.showSnackbar(
                                     message = "Note deleted",
                                     actionLabel = "Undo"
                                 )
                                 if (result == SnackbarResult.ActionPerformed) {
                                     viewModel?.onEvent(NotesEvent.RestoreNote)
                                 }
                             }*/
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }


        }

        FloatingActionButton(
            onClick = {
                navController.navigate("add_edit_note_screen")
            },
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 40.dp, end = 20.dp)
        ) {
            Icon(Icons.Default.Add, "Add note")
        }
    }


}

@Composable
@Preview(showSystemUi = true)
fun NotesScreenPreview() {
    NotesScreen(rememberNavController())
}