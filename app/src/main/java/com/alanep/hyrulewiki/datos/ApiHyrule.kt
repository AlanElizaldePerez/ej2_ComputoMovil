package com.alanep.hyrulewiki.datos

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiHyrule {
    @GET("compendium/category/{category}")
    suspend fun obtenerCategoria(
        @Path("category") categoria: String,
        @Query("game") juego: String
    ): RespuestaCompendio<List<Entrada>>

    @GET("compendium/entry/{id}")
    suspend fun obtenerEntrada(
        @Path("id") id: Int,
        @Query("game") juego: String
    ): RespuestaCompendio<Entrada>
}
