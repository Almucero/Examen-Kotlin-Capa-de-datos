package com.turingalan.examen.data.remote.model

data class Docs(
    val q: String,
    val docs: List<DocsInterno>
)

data class DocsInterno(
    val key: String,
    val title: String,
    val first_publish_year: Int,
    val author_name: List<String>
)


/*
val id:String = "",
val title:String = "",
val publicationYear:String = "",
val authors: List<String> = listOf(),
*/
