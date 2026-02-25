package com.example.noteapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.databinding.NotesListBinding

class NoteAdapter(private var list: List<Note>,
                  private val onEdit: (Note) -> Unit,
                  private val onView: (Note) -> Unit,
                  private val onDelete: (Note) -> Unit) : RecyclerView.Adapter<NoteAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: NotesListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
       val binding = NotesListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
       val note = list[position]
        holder.binding.tvTitle.text = note.title
        holder.binding.tvDate.text = note.date
        holder.binding.tvTime.text = note.time
        holder.binding.tvNote.text = note.description

        holder.binding.card.setOnClickListener {
            onView(note)


        }
        holder.binding.btnEdit.setOnClickListener {
            onEdit(note)

        }
        holder.binding.btnDelete.setOnClickListener {
           onDelete(note)
        }

    }

    override fun getItemCount(): Int = list.size
    fun updateData(newList: List<Note>) {
        list = newList         // ✅ update mutable list
        notifyDataSetChanged()  // refresh RecyclerView
    }




}