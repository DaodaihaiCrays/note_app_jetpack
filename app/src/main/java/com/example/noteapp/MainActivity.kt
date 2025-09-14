package com.example.noteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.ViewModelProvider
import com.example.noteapp.repository.NotesRepository
import com.example.noteapp.roomdb.db.NoteDB
import com.example.noteapp.ui.theme.NoteAppTheme
import com.example.noteapp.viewmodel.NoteViewModel
import com.example.noteapp.viewmodel.factory.NoteViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt
import com.example.noteapp.roomdb.Note
import com.example.noteapp.view.CreateNoteDialog
import com.example.noteapp.view.DisplayNoteList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = NoteDB.getInstanceDB(applicationContext)

        val notesRepository = NotesRepository(database.notesDao)

        val viewModelFactory = NoteViewModelFactory(notesRepository)
        val noteViewModel = ViewModelProvider(
            this,
            viewModelFactory
        )[NoteViewModel::class.java]


        setContent {
            NoteAppTheme {
//                val notes by noteViewModel.allNotes.observeAsState(emptyList())

                val notes by noteViewModel.allNotes.collectAsState(initial = emptyList())
                Scaffold (
                    floatingActionButton = { customFloatingActionButton(noteViewModel) }
                ) {
                    DisplayNoteList(noteList = notes)
                }


            }
        }
    }
}

@Composable
fun customFloatingActionButton(viewModel: NoteViewModel) {
    var showDialog by remember {
        mutableStateOf(false)
    }

    CreateNoteDialog(viewModel, showDialog) {
        showDialog = false
    }

    FloatingActionButton(
        onClick = { showDialog = true },
        containerColor = Color.Blue,
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add A Note"
        )
    }
}
