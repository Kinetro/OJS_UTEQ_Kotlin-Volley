package com.example.ojsuteq.models

data class Issue(
    val issueId: String,
    val volume: String,
    val number: String,
    val year: String,
    val datePublished: String,
    val title: String,
    val doi: String,
    val cover: String
) {
    companion object {
        fun fromJson(json: org.json.JSONObject): Issue {
            return Issue(
                issueId = json.optString("issue_id", ""),
                volume = json.optString("volume", ""),
                number = json.optString("number", ""),
                year = json.optString("year", ""),
                datePublished = json.optString("date_published", ""),
                title = json.optString("title", ""),
                doi = json.optString("doi", ""),
                cover = json.optString("cover", "")
            )
        }
    }

    fun getVolumeInfo(): String {
        return "Vol. $volume No. $number ($year)"
    }
}
