package com.example.noteapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.noteapp.databinding.ActivityAddBinding
import java.text.SimpleDateFormat
import java.util.*

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var viewModel: NoteViewModel
    private var noteId: Int = -1
    private var currentNote: Note? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        val mode = intent.getStringExtra("mode")
        noteId = intent.getIntExtra("note_id", -1)

        if (noteId != -1) {
            // Edit or View Mode
            currentNote = viewModel.getNoteById(noteId)
            currentNote?.let {
                binding.title.setText(it.title)
                binding.date.setText(it.date)
                binding.time.setText(it.time)
                binding.description.setText(it.description)
            }
        } else {
            // New Note Mode - Set default date and time
            val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())

            binding.date.setText(currentDate)
            binding.time.setText(currentTime)
        }

        binding.btnBack.setOnClickListener {
            if (mode != "view") {
                Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show()
            }
            finish()
        }

        if (mode == "view") {
            binding.title.isEnabled = false
            binding.time.isEnabled = false
            binding.date.isEnabled = false
            binding.description.isEnabled = false
        }
    }

    private fun saveNote() {
        val mode = intent.getStringExtra("mode")
        if (mode == "view") return

        val title = binding.title.text.toString().trim()
        val date = binding.date.text.toString().trim()
        val time = binding.time.text.toString().trim()
        val description = binding.description.text.toString().trim()

        // Don't save if both title and description are empty
        if (title.isEmpty() && description.isEmpty()) {
            return
        }

        if (noteId == -1) {
            val note = Note(
                title = title,
                date = date,
                time = time,
                description = description
            )
            viewModel.insertNote(note)
        } else {
            val updateNotes = Note(
                id = noteId,
                title = title,
                date = date,
                time = time,
                description = description
            )
            viewModel.updateNote(updateNotes)
        }
    }

    override fun onPause() {
        super.onPause()
        if (!isChangingConfigurations) {
            saveNote()
        }
    }
}