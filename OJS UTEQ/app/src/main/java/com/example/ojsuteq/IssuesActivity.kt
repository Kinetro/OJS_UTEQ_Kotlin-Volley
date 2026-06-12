package com.example.ojsuteq

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.example.ojsuteq.adapters.IssueAdapter
import com.example.ojsuteq.models.Issue
import com.google.android.material.appbar.MaterialToolbar

class IssuesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var txtJournalName: TextView
    private lateinit var adapter: IssueAdapter
    private lateinit var requestQueue: RequestQueue
    private val issues = mutableListOf<Issue>()

    private var journalId: String = ""
    private var journalName: String = ""

    companion object {
        const val ISSUES_URL = "https://revistas.uteq.edu.ec/ws/issues.php?j_id="
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_issues)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        journalId = intent.getStringExtra("journal_id") ?: ""
        journalName = intent.getStringExtra("journal_name") ?: ""

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        txtJournalName = findViewById(R.id.txtJournalName)
        txtJournalName.text = journalName

        recyclerView = findViewById(R.id.recyclerViewIssues)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = IssueAdapter(issues) { issue ->
            val intent = Intent(this, PubsActivity::class.java).apply {
                putExtra("issue_id", issue.issueId)
                putExtra("issue_title", issue.title)
                putExtra("volume_info", issue.getVolumeInfo())
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        requestQueue = Volley.newRequestQueue(this)
        loadIssues()
    }

    private fun loadIssues() {
        progressBar.visibility = View.VISIBLE

        val url = ISSUES_URL + journalId
        val jsonArrayRequest = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                progressBar.visibility = View.GONE
                issues.clear()
                for (i in 0 until response.length()) {
                    val issueJson = response.getJSONObject(i)
                    issues.add(Issue.fromJson(issueJson))
                }
                adapter.updateIssues(issues)
            },
            { error ->
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this,
                    "Error al cargar volúmenes: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        requestQueue.add(jsonArrayRequest)
    }
}
