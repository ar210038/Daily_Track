package com.example.noteapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.noteapp.databinding.HomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: HomeBinding
    private lateinit var viewModel: NoteViewModel
    private lateinit var adapter: NoteAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = HomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        adapter = NoteAdapter(
            emptyList(),
            onEdit = { note ->
                val intent = Intent(this, AddActivity::class.java)
                intent.putExtra("note_id", note.id)
                intent.putExtra("mode", "edit")
                startActivity(intent)
            },
            onView = { note ->
                val intent = Intent(this, AddActivity::class.java)
                intent.putExtra("note_id", note.id)
                intent.putExtra("mode", "view")
                startActivity(intent)
            },
            onDelete = { note ->
                viewModel.deleteNote(note)
            }
        )

        binding.recycle.layoutManager = LinearLayoutManager(this)
        binding.recycle.adapter = adapter

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }

        viewModel.notesLiveData.observe(this) { notes ->
            adapter.updateData(notes)
            val count = notes.size
            binding.totalnotes.text = "Total Notes: $count"
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadNotes()
    }

}