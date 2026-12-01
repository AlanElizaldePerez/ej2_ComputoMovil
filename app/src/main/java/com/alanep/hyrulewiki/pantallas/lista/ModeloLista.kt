package com.alanep.hyrulewiki.pantallas.lista

import androidx.lifecycle.SavedStateHandle
import com.alanep.hyrulewiki.datos.Entrada
import com.alanep.hyrulewiki.datos.Repositorio
import com.alanep.hyrulewiki.pantallas.ModeloCarga

class ModeloLista(estadoGuardado: SavedStateHandle) : ModeloCarga<List<Entrada>>() {
    private val categoria = FragmentoListaArgs.fromSavedStateHandle(estadoGuardado).categoria

    init {
        reintentar()
    }

    override suspend fun consultar(): List<Entrada> = Repositorio.obtenerCategoria(categoria)
}
