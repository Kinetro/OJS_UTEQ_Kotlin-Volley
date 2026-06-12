package com.example.ojsuteq.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ojsuteq.R
import com.example.ojsuteq.models.Issue

class IssueAdapter(
    private var issues: List<Issue>,
    private val onIssueClick: (Issue) -> Unit
) : RecyclerView.Adapter<IssueAdapter.IssueViewHolder>() {

    class IssueViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCover: ImageView = view.findViewById(R.id.imgCover)
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        val txtVolumeInfo: TextView = view.findViewById(R.id.txtVolumeInfo)
        val txtDate: TextView = view.findViewById(R.id.txtDate)
        val txtDoi: TextView = view.findViewById(R.id.txtDoi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IssueViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_issue, parent, false)
        return IssueViewHolder(view)
    }

    override fun onBindViewHolder(holder: IssueViewHolder, position: Int) {
        val issue = issues[position]

        holder.txtTitle.text = issue.title
        holder.txtVolumeInfo.text = issue.getVolumeInfo()
        holder.txtDate.text = issue.datePublished.substring(0, 10)
        holder.txtDoi.text = issue.doi

        if (issue.cover.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(issue.cover)
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .centerCrop()
                .into(holder.imgCover)
        }

        holder.itemView.setOnClickListener {
            onIssueClick(issue)
        }
    }

    override fun getItemCount(): Int = issues.size

    fun updateIssues(newIssues: List<Issue>) {
        issues = newIssues
        notifyDataSetChanged()
    }
}
