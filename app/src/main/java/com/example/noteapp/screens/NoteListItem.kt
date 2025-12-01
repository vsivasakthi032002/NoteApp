package com.example.noteapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColor
import com.example.noteapp.roomdb.Note
import com.example.noteapp.viewmodel.NoteViewModel

@Composable
fun NoteListItem(note: Note, viewModel: NoteViewModel){
    var showDialog by remember {
        mutableStateOf(false)
    }
    DisplayDeleteDialog(
        note = note,
        viewModel = viewModel,
        showDialog = showDialog
    ) {
        showDialog = false
    }

    var stateNoteIndex=remember {
        mutableStateOf(0)
    }

    var stateColor=remember {
        mutableStateOf(Color.White)
    }

    var showUpdateDialog by remember {
        mutableStateOf(false)
    }

    var noteId = remember {
        mutableStateOf(0)
    }

    if (showUpdateDialog){
        DisplayUpdateDialog(
            note = note,
            viewModel = viewModel,
            selectedColor = stateColor.value,
            noteIndex = noteId
        ) {
            showUpdateDialog = false
        }
    }

    Card(
        elevation = CardDefaults.cardElevation(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(note.color)),
        border = BorderStroke(2.dp, Color.Black),
        modifier = Modifier.padding(5.dp).combinedClickable(
            onClick = {
            showDialog = true
        },
            onDoubleClick = {
                showUpdateDialog = true
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)
            .fillMaxSize()) {
            Text(text = "${note.title}",
                fontSize = 20.sp,
                textDecoration = TextDecoration.Underline,
                fontWeight = FontWeight.Bold,
               )

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "${note.desc}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                )

            Text(text = "${note.date}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                )
        }
    }
}