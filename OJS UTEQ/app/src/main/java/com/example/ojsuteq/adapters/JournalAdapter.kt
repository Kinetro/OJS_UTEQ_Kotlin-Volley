package com.example.ojsuteq.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ojsuteq.R
import com.example.ojsuteq.models.Journal

class JournalAdapter(
    private var journals: List<Journal>,
    private val onJournalClick: (Journal) -> Unit
) : RecyclerView.Adapter<JournalAdapter.JournalViewHolder>() {

    class JournalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtNombre: TextView = view.findViewById(R.id.txtNombre)
        val txtAbreviatura: TextView = view.findViewById(R.id.txtAbreviatura)
        val txtDescripcion: TextView = view.findViewById(R.id.txtDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JournalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_journal, parent, false)
        return JournalViewHolder(view)
    }

    override fun onBindViewHolder(holder: JournalViewHolder, position: Int) {
        val journal = journals[position]

        holder.txtNombre.text = journal.name
        holder.txtAbreviatura.text = journal.abbreviation
        holder.txtDescripcion.text = journal.description

        if (journal.portada.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(journal.portada)
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .centerCrop()
                .into(holder.imgPortada)
        }

        holder.itemView.setOnClickListener {
            onJournalClick(journal)
        }
    }

    override fun getItemCount(): Int = journals.size

    fun updateJournals(newJournals: List<Journal>) {
        journals = newJournals
        notifyDataSetChanged()
    }
}
