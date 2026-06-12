package com.example.ojsuteq.adapters

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ojsuteq.R
import com.example.ojsuteq.models.Pub
import com.google.android.material.button.MaterialButton

class PubAdapter(
    private var pubs: List<Pub>
) : RecyclerView.Adapter<PubAdapter.PubViewHolder>() {

    class PubViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtSection: TextView = view.findViewById(R.id.txtSection)
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        val txtAuthors: TextView = view.findViewById(R.id.txtAuthors)
        val txtAbstract: TextView = view.findViewById(R.id.txtAbstract)
        val btnPdf: MaterialButton = view.findViewById(R.id.btnPdf)
        val btnHtml: MaterialButton = view.findViewById(R.id.btnHtml)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PubViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pub, parent, false)
        return PubViewHolder(view)
    }

    override fun onBindViewHolder(holder: PubViewHolder, position: Int) {
        val pub = pubs[position]

        holder.txtSection.text = pub.section
        holder.txtTitle.text = pub.title
        holder.txtAuthors.text = pub.getAuthorsString()
        holder.txtAbstract.text = pub.abstractText

        val pdfGalley = pub.galeys.find { it.label == "PDF" }
        val htmlGalley = pub.galeys.find { it.label == "HTML" }

        if (pdfGalley != null) {
            holder.btnPdf.visibility = View.VISIBLE
            holder.btnPdf.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(pdfGalley.urlViewGalley))
                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.btnPdf.visibility = View.GONE
        }

        if (htmlGalley != null) {
            holder.btnHtml.visibility = View.VISIBLE
            holder.btnHtml.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(htmlGalley.urlViewGalley))
                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.btnHtml.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = pubs.size

    fun updatePubs(newPubs: List<Pub>) {
        pubs = newPubs
        notifyDataSetChanged()
    }
}
