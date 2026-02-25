package com.example.noteapp

class NoteRepository(private val noteDao: NoteDao) {

    fun getAllData(): List<Note> {
        return noteDao.getAllNotes()
    }

    fun getNoteById(id: Int): Note {
        return noteDao.getNoteById(id)
    }

    fun insertData(note: Note) {
        noteDao.insert(note)
    }

    fun updateData(note: Note) {
        noteDao.update(note)
    }

    fun deleteData(note: Note) {
        noteDao.delete(note)
    }
}