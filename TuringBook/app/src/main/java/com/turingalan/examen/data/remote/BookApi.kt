package com.turingalan.examen.data.remote

import com.turingalan.examen.data.remote.model.Docs
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface BookApi {
    @GET("/search.json/{q}")
    @Headers("Accept: application/json")
    suspend fun search(@Query("q")q: String): Response<Docs>

    /**
     * TODO Método para buscar libros por título
     * Get al /search.json
     * Por ejemplo para buscar "The Two towers" tenemos que hacer
     * GET /search.json?q=title:The Two Towers
     *
     * Para forzar la respuesta en JSON pasarle la cabecera Accept: application/json
     * con la anotación Headers
     */
    fun createQuery(search:String) = "title:$search"

    fun getWorkId(key:String) = key.removePrefix("/works/")
}




