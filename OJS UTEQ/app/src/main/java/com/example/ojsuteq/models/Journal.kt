package com.example.ojsuteq.models

data class Journal(
    val journalId: String,
    val portada: String,
    val abbreviation: String,
    val description: String,
    val name: String
) {
    companion object {
        fun fromJson(json: org.json.JSONObject): Journal {
            return Journal(
                journalId = json.optString("journal_id", ""),
                portada = json.optString("portada", ""),
                abbreviation = json.optString("abbreviation", ""),
                description = json.optString("description", "").replace(Regex("<[^>]*>"), ""),
                name = json.optString("name", "")
            )
        }
    }
}
