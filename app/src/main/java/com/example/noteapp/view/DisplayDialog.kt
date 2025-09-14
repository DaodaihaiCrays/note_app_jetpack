package com.example.noteapp.view

import androidx.activity.ComponentDialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.example.noteapp.viewmodel.NoteViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.noteapp.roomdb.Note

@Composable
fun CreateNoteDialog(viewModel: NoteViewModel, showDialog: Boolean, onDismiss: () -> Unit) {
    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var selectedColor by remember {
        mutableStateOf(Color.Green)
    }

    if(showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text(text = "Enter Note")
            },
            text = {
                Column {
                    TextField(
                        value = title,
                        onValueChange = {title = it},
                        label = {
                            Text(text = "Note title")
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = description,
                        onValueChange = {description = it},
                        label = {
                            Text(text = "Note description")
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ColorPicker {
                        selectedColor = it
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    var note = Note(
                        0,
                        title,
                        description,
                        selectedColor.toArgb(),
                        System.currentTimeMillis()
                    )

                    viewModel.insertNote(note)
                    onDismiss()
                    title = ""
                    description = ""

                }) {
                    Text(
                        text = "Save Note"
                    )

                }
            },
            dismissButton = {
                Button(onClick = onDismiss) {
                    Text(
                        text = "Cancel"
                    )
                }
            }
        )
    }


}