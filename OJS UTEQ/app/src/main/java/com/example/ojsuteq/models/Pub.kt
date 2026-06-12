package com.example.ojsuteq.models

import org.json.JSONArray

data class Pub(
    val publicationId: String,
    val section: String,
    val title: String,
    val doi: String,
    val abstractText: String,
    val datePublished: String,
    val authors: List<String>,
    val keywords: List<String>,
    val galeys: List<Galley>
) {
    data class Galley(
        val galleyId: String,
        val label: String,
        val urlViewGalley: String
    )

    companion object {
        fun fromJson(json: org.json.JSONObject): Pub {
            val authorsList = mutableListOf<String>()
            val authorsArray = json.optJSONArray("authors")
            if (authorsArray != null) {
                for (i in 0 until authorsArray.length()) {
                    val author = authorsArray.getJSONObject(i)
                    authorsList.add(author.optString("nombres", ""))
                }
            }

            val keywordsList = mutableListOf<String>()
            val keywordsArray = json.optJSONArray("keywords")
            if (keywordsArray != null) {
                for (i in 0 until keywordsArray.length()) {
                    val keyword = keywordsArray.getJSONObject(i)
                    keywordsList.add(keyword.optString("keyword", ""))
                }
            }

            val galeysList = mutableListOf<Galley>()
            val galeysArray = json.optJSONArray("galeys")
            if (galeysArray != null) {
                for (i in 0 until galeysArray.length()) {
                    val galley = galeysArray.getJSONObject(i)
                    galeysList.add(
                        Galley(
                            galleyId = galley.optString("galley_id", ""),
                            label = galley.optString("label", ""),
                            urlViewGalley = galley.optString("UrlViewGalley", "")
                        )
                    )
                }
            }

            return Pub(
                publicationId = json.optString("publication_id", ""),
                section = json.optString("section", ""),
                title = json.optString("title", ""),
                doi = json.optString("doi", ""),
                abstractText = json.optString("abstract", "").replace(Regex("<[^>]*>"), ""),
                datePublished = json.optString("date_published", ""),
                authors = authorsList,
                keywords = keywordsList,
                galeys = galeysList
            )
        }
    }

    fun getAuthorsString(): String {
        return authors.joinToString(", ")
    }

    fun getKeywordsString(): String {
        return keywords.joinToString(", ")
    }
}
