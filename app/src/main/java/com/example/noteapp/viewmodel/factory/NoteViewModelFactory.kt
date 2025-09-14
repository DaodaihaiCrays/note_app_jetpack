package com.example.noteapp.viewmodel.factory

import android.widget.ViewSwitcher
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.noteapp.repository.NotesRepository
import com.example.noteapp.viewmodel.NoteViewModel

class NoteViewModelFactory(private var repository: NotesRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if(modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            return NoteViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknow View Model Exception")
    }
}