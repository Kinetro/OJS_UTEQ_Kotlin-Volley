package com.example.ojsuteq

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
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
import com.example.ojsuteq.adapters.JournalAdapter
import com.example.ojsuteq.models.Journal
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: JournalAdapter
    private lateinit var requestQueue: RequestQueue
    private val journals = mutableListOf<Journal>()

    companion object {
        const val BASE_URL = "https://revistas.uteq.edu.ec/ws/journals.php"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        recyclerView = findViewById(R.id.recyclerViewJournals)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = JournalAdapter(journals) { journal ->
            val intent = Intent(this, IssuesActivity::class.java).apply {
                putExtra("journal_id", journal.journalId)
                putExtra("journal_name", journal.name)
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        requestQueue = Volley.newRequestQueue(this)
        loadJournals()
    }

    private fun loadJournals() {
        progressBar.visibility = View.VISIBLE

        val jsonArrayRequest = JsonArrayRequest(
            Request.Method.GET,
            BASE_URL,
            null,
            { response ->
                progressBar.visibility = View.GONE
                journals.clear()
                for (i in 0 until response.length()) {
                    val journalJson = response.getJSONObject(i)
                    journals.add(Journal.fromJson(journalJson))
                }
                adapter.updateJournals(journals)
            },
            { error ->
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this,
                    "Error al cargar revistas: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        requestQueue.add(jsonArrayRequest)
    }
}
