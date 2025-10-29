package com.example.notesdemocompose.presentation.screens

import android.annotation.SuppressLint
import android.util.Log
import android.widget.Toast
import androidx.compose.animation.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.notesdemocompose.R
import com.example.notesdemocompose.domain.model.Note
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AddEditNoteScreen(
    navController: NavController

) {

    val context = LocalContext.current
    //val viewModel: AddEditNoteViewModel = viewModel()
    val viewModel = hiltViewModel<AddEditNoteViewModel>()

    val noteBGAnimatable = remember {
        Animatable(Color(viewModel.noteColor.value))
    }

    val scope = rememberCoroutineScope()


    LaunchedEffect(true) {
        Log.d("ExampleScreen", "Composable launched!")

        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                is AddEditNoteViewModel.UiEvent.ShowSnackBar -> {
                    Toast.makeText(context, "$event", Toast.LENGTH_SHORT).show()
                }

                is AddEditNoteViewModel.UiEvent.SaveNote ->{
                    Toast.makeText(context, "Successfully note saved", Toast.LENGTH_SHORT).show()
                    navController.navigateUp()
                }
            }
        }
    }

    //var count = 0
    var count by remember { mutableIntStateOf(0) }
    // var title by remember { mutableStateOf("") }
    //var desc by remember { mutableStateOf("") }

    val title = viewModel.noteTitle.value
    val desc = viewModel.noteDesc.value



    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.onEvent(AddEditNoteEvent.SaveNote)
                },
                containerColor = Color(0xFF9C27B0)
            ) {
                Icon(
                    painter = painterResource(R.drawable.save),
                    "",
                    modifier = Modifier
                        .height(30.dp)
                        .width(30.dp),
                    tint = Color(0xE1FF9800)

                )
            }
        },
        containerColor = noteBGAnimatable.value,
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Note.noteColors.forEach { color ->
                    val colorInt = color.toArgb()
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .shadow(15.dp, CircleShape)
                            .clip(CircleShape)
                            .background(color)
                            .clickable {
                                count++
                                scope.launch {
                                    noteBGAnimatable.animateTo(
                                        targetValue = Color(colorInt),
                                        animationSpec = tween(
                                            durationMillis = 500
                                        )
                                    )
                                }
                                viewModel.onEvent(AddEditNoteEvent.ChangeColor(colorInt))
                                Log.d("TAG", "colorInt: $colorInt count: $count")
                            }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = title,
                onValueChange = { newValue ->
                    viewModel.onEvent(AddEditNoteEvent.EnteredTitle(newValue))
                },
                placeholder = { Text("Enter Title") },
                label = { Text("Title") },
                modifier = Modifier
                    .padding(start = 15.dp, end = 15.dp)
                    .fillMaxWidth(),
                maxLines = 1,
                singleLine = true,
                textStyle = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = desc,
                onValueChange = { newValue ->
                    viewModel.onEvent(AddEditNoteEvent.EnteredDesc(newValue))
                },
                label = { Text("Desc") },
                modifier = Modifier
                    .padding(start = 15.dp, end = 15.dp, bottom = 100.dp)
                    .fillMaxHeight()
                    .fillMaxWidth()
            )

        }
    }
}


@Composable
@Preview(showSystemUi = true)
fun AddEditNoteScreenPreview(

) {
    AddEditNoteScreen(rememberNavController())
}
