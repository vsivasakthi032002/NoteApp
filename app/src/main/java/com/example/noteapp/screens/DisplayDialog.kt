package com.example.noteapp.screens

import android.app.Dialog
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteapp.R
import com.example.noteapp.roomdb.Note
import com.example.noteapp.viewmodel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DisplayDialog(viewModel: NoteViewModel, showDialog: Boolean, onDismiss: ()-> Unit){
    var title by remember {
        mutableStateOf("")
    }

    var desc by remember {
        mutableStateOf("")
    }

    var selectedColor by remember {
        mutableStateOf(Color.White)
    }

    val currentDate = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        .format(Date())

    if (showDialog){
        AlertDialog(
            containerColor = selectedColor,
            onDismissRequest = { onDismiss },

            title = { Text(text = "Enter Note",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.custom_font))
                )
                    },
            text = {
                Column {
                    OutlinedTextField(
                        value = title ,
                        onValueChange = {title = it},
                        label = {
                            Text(text = "Title")
                        },
                        supportingText = {
//                            if (!supportingTitle.equals("hello")){
                            if (title.isEmpty()){
                                Text(text = "Please enter a title",
                                    color = Color.Red,
                                    fontFamily = FontFamily(Font(R.font.custom_font)),
                                    fontWeight = FontWeight.Bold)
                            }

//                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = desc ,
                        onValueChange = {desc = it},
                        label = {
                            Text(text = "Description")
                        },
                        supportingText = {
                            if (desc.isEmpty()){
                                Text(text = "Please enter a description",
                                    color = Color.Red,
                                    fontFamily = FontFamily(Font(R.font.custom_font)),
                                    fontWeight = FontWeight.Bold)
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    MyColorPicker(selectedColor = selectedColor,
                        onColorSelected = { selectedColor = it })
                }
            },

            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                    if (title.isNotEmpty() && desc.isNotEmpty()){
                        var note = Note(0, title, desc, selectedColor.toArgb(), currentDate)
                        viewModel.insert(note)
                        title = ""
                        desc = ""
                        selectedColor = Color.White
                        onDismiss()
                    }


                }) {
                    Text(text = "Save Note",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                    title = ""
                    desc = ""
                    selectedColor = Color.White
                    onDismiss()
                }
                ) {
                    Text(text = "Cancel",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
fun DisplayUpdateDialog(note: Note, viewModel: NoteViewModel,
                        selectedColor: Color, noteIndex: MutableState<Int>, onDismiss: ()-> Unit){
    var title by remember {
        mutableStateOf(note.title)
    }
    var desc by remember {
        mutableStateOf(note.desc)
    }

    var selectedColor by remember {
        mutableStateOf(selectedColor)
    }

        AlertDialog(
            containerColor = selectedColor,
            onDismissRequest = { onDismiss },

            title = { Text(text = "Update Note",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.custom_font))
            )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = title ,
                        onValueChange = {title = it},
                        label = {
                            Text(text = "Title")
                        },
                        supportingText = {
                            if (title.isEmpty()){
                                Text(text = "Please enter a title",
                                    color = Color.Red,
                                    fontFamily = FontFamily(Font(R.font.custom_font)),
                                    fontWeight = FontWeight.Bold)
                            }

                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = desc ,
                        onValueChange = {desc = it},
                        label = {
                            Text(text = "Description")
                        },
                        supportingText = {
                            if (desc.isEmpty()){
                                Text(text = "Please enter a description",
                                    color = Color.Red,
                                    fontFamily = FontFamily(Font(R.font.custom_font)),
                                    fontWeight = FontWeight.Bold)
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }
            },
            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                        if (title.isNotEmpty() && desc.isNotEmpty()){
                            var note = Note(noteIndex.value, title, desc, selectedColor.toArgb(), note.date)
                            viewModel.update(note)
                            title = ""
                            desc = ""
                            selectedColor = Color.White
                            onDismiss()
                        }


                    }) {
                    Text(text = "Update Note",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                        title = ""
                        desc = ""
                        selectedColor = Color.White
                        onDismiss()
                    }
                ) {
                    Text(text = "Cancel",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            }
        )

}


@Composable
fun DisplayDeleteDialog(note: Note,viewModel: NoteViewModel,showDialog: Boolean, onDismiss: ()-> Unit){
    if (showDialog){
        AlertDialog(
            onDismissRequest = { onDismiss },
            title = { Text(text = "Delete Note",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.custom_font))
                )
                    },
            text = {
                Text(text = "Are you sure you want to delete this note?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    fontFamily = FontFamily(Font(R.font.custom_font))
                )
            },
            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                        var note = Note(note.id, note.title, note.desc, note.color, note.date)
                        viewModel.delete(note)
                        onDismiss()
                }) {
                    Text(text = "Delete Note",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(colors = ButtonDefaults.buttonColors(Color.Black),
                    onClick = {
                    onDismiss()
                }
                ) {
                    Text(text = "Cancel",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
fun MyFab( viewModel: NoteViewModel){
    var showDialog by remember {
        mutableStateOf(false)
    }
    DisplayDialog(
        viewModel = viewModel,
        showDialog = showDialog,
    ) {
        showDialog = false
    }
    FloatingActionButton(modifier = Modifier
        .width(65.dp)
        .height(65.dp), onClick = {
       showDialog = true
    },
        containerColor = colorResource(R.color.black),
        contentColor = Color.White) {
        Icon(modifier = Modifier.padding(18.dp), painter = painterResource(R.drawable.plus_icon),
            contentDescription = "fab icon")
    }
}