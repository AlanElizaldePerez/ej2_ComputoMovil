package com.alanep.hyrulewiki.datos

import com.google.gson.annotations.SerializedName

data class Entrada(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val nombre: String,
    @SerializedName("category") val categoria: String,
    @SerializedName("image") val imagen: String?,
    @SerializedName("description") val descripcion: String?,
    @SerializedName("common_locations") val ubicacionesComunes: List<String?>?
)

data class RespuestaCompendio<T>(@SerializedName("data") val datos: T?)
