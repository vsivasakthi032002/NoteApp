package com.example.noteapp

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import com.example.noteapp.repository.NoteRepository
import com.example.noteapp.roomdb.NotesDB
import com.example.noteapp.screens.DisplayNoteList
import com.example.noteapp.screens.MyFab
import com.example.noteapp.ui.theme.NoteAppTheme
import com.example.noteapp.viewmodel.NoteViewModel
import com.example.noteapp.viewmodel.NoteViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NoteyAppActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = NotesDB.getInstance(applicationContext)
        val repository = NoteRepository(database.noteDAO)
        val viewModelFactory = NoteViewModelFactory(repository)
        val noteViewModel = ViewModelProvider(
            this, viewModelFactory
        )[NoteViewModel::class.java]

        setContent {
            NoteAppTheme {
                Scaffold(
                    topBar = {
                        MyTopAppBar()
                    },
                    floatingActionButton = { MyFab(viewModel = noteViewModel) }
                ) { padding ->
                    val notes by noteViewModel.allNotes.observeAsState(emptyList())
                    DisplayNoteList(padding=padding,notes = notes, viewModel = noteViewModel)
                }


            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(){
    TopAppBar(
        expandedHeight = 50.dp,
        title = {
            Text(text = "Note App")
                },
        navigationIcon = {
                Icon(painter = painterResource(R.drawable.noteapp) ,
                    tint = Color.White,
                    modifier = Modifier.padding(start = 10.dp, end = 10.dp, bottom = 10.dp).size(30.dp),
                    contentDescription = "icon")

        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(R.color.black),
            titleContentColor = Color.White),
    )
}