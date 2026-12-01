package com.alanep.hyrulewiki.pantallas.detalle

import androidx.lifecycle.SavedStateHandle
import com.alanep.hyrulewiki.datos.Entrada
import com.alanep.hyrulewiki.datos.Repositorio
import com.alanep.hyrulewiki.pantallas.ModeloCarga

class ModeloDetalle(estadoGuardado: SavedStateHandle) : ModeloCarga<Entrada>() {
    private val id = FragmentoDetalleArgs.fromSavedStateHandle(estadoGuardado).id

    init {
        reintentar()
    }

    override suspend fun consultar(): Entrada = Repositorio.obtenerEntrada(id)
}
