package com.alanep.hyrulewiki.datos

import com.alanep.hyrulewiki.BuildConfig
import com.google.gson.JsonParseException
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object Repositorio {
    private val api = Retrofit.Builder()
        .baseUrl(BuildConfig.URL_API)
        .client(OkHttpClient.Builder().callTimeout(BuildConfig.ESPERA_SEGUNDOS, TimeUnit.SECONDS).build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiHyrule::class.java)

    suspend fun obtenerCategoria(categoria: String): List<Entrada> =
        api.obtenerCategoria(categoria, BuildConfig.JUEGO).datosRequeridos()

    suspend fun obtenerEntrada(id: Int): Entrada =
        api.obtenerEntrada(id, BuildConfig.JUEGO).datosRequeridos()

    private fun <T> RespuestaCompendio<T>.datosRequeridos(): T =
        datos ?: throw JsonParseException("Faltan los datos de la respuesta del compendio")
}
