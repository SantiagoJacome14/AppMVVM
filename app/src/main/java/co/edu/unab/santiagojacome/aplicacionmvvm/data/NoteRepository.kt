package co.edu.unab.santiagojacome.aplicacionmvvm.data

class NoteRepository {
    private val notes = mutableListOf<Note>()

    fun getNotes(): List<Note> = notes

    fun addNote(text: String) {
        val note = Note(id = notes.size + 1, text = text)
        notes.add(note)
    }

    fun deleteNote(id: Int) {
        notes.removeAll { it.id == id }
    }
}