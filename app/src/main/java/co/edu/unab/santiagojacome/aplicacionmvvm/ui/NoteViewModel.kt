package co.edu.unab.santiagojacome.aplicacionmvvm.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import co.edu.unab.santiagojacome.aplicacionmvvm.data.NoteRepository

class NoteViewModel : ViewModel() {

    private val repository = NoteRepository()
    val notes = MutableLiveData(repository.getNotes())

    fun addNote(text: String) {
        repository.addNote(text)
        notes.value = repository.getNotes()
    }

    fun deleteNote(id: Int) {
        repository.deleteNote(id)
        notes.value = repository.getNotes()
    }
}