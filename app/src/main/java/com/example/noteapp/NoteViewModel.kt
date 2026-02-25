package com.example.noteapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class NoteViewModel(application: Application): AndroidViewModel(application) {

    private val repository: NoteRepository

    val notesLiveData = MutableLiveData<List<Note>>()

    init {
        val dao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        loadNotes()
    }

    fun loadNotes() {
        notesLiveData.value = repository.getAllData()
    }

    fun getNoteById(id: Int): Note {
        return repository.getNoteById(id)
    }

    fun insertNote(note: Note) {
        repository.insertData(note)
        loadNotes()
    }

    fun updateNote(note: Note) {
        repository.updateData(note)
        loadNotes()
    }

    fun deleteNote(note: Note) {
        repository.deleteData(note)
        loadNotes()
    }
}