package com.example.ojsuteq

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
import com.example.ojsuteq.adapters.PubAdapter
import com.example.ojsuteq.models.Pub
import com.google.android.material.appbar.MaterialToolbar

class PubsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var txtIssueTitle: TextView
    private lateinit var adapter: PubAdapter
    private lateinit var requestQueue: RequestQueue
    private val pubs = mutableListOf<Pub>()

    private var issueId: String = ""
    private var issueTitle: String = ""
    private var volumeInfo: String = ""

    companion object {
        const val PUBS_URL = "https://revistas.uteq.edu.ec/ws/pubs.php?i_id="
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pubs)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        issueId = intent.getStringExtra("issue_id") ?: ""
        issueTitle = intent.getStringExtra("issue_title") ?: ""
        volumeInfo = intent.getStringExtra("volume_info") ?: ""

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        txtIssueTitle = findViewById(R.id.txtIssueTitle)
        txtIssueTitle.text = "$volumeInfo - $issueTitle"

        recyclerView = findViewById(R.id.recyclerViewPubs)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PubAdapter(pubs)
        recyclerView.adapter = adapter

        requestQueue = Volley.newRequestQueue(this)
        loadPubs()
    }

    private fun loadPubs() {
        progressBar.visibility = View.VISIBLE

        val url = PUBS_URL + issueId
        val jsonArrayRequest = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                progressBar.visibility = View.GONE
                pubs.clear()
                for (i in 0 until response.length()) {
                    val pubJson = response.getJSONObject(i)
                    pubs.add(Pub.fromJson(pubJson))
                }
                adapter.updatePubs(pubs)
            },
            { error ->
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this,
                    "Error al cargar artículos: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        requestQueue.add(jsonArrayRequest)
    }
}
