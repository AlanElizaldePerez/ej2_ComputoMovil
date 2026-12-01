package com.alanep.hyrulewiki.pantallas

import androidx.annotation.StringRes
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alanep.hyrulewiki.R
import com.google.gson.JsonParseException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.net.HttpURLConnection.HTTP_NOT_FOUND

sealed interface EstadoPantalla<out T> {
    data object Cargando : EstadoPantalla<Nothing>
    data class Contenido<T>(val datos: T) : EstadoPantalla<T>
    data class Error(@StringRes val mensaje: Int) : EstadoPantalla<Nothing>
}

abstract class ModeloCarga<T> : ViewModel() {
    private val estadoMutable = MutableLiveData<EstadoPantalla<T>>(EstadoPantalla.Cargando)
    val estado: LiveData<EstadoPantalla<T>> = estadoMutable
    private var solicitud: Job? = null

    protected abstract suspend fun consultar(): T

    fun reintentar() {
        if (solicitud?.isActive == true) return
        solicitud = viewModelScope.launch {
            estadoMutable.value = EstadoPantalla.Cargando
            estadoMutable.value = try {
                EstadoPantalla.Contenido(consultar())
            } catch (error: HttpException) {
                val mensaje = if (error.code() == HTTP_NOT_FOUND) {
                    R.string.error_no_encontrado
                } else {
                    R.string.error_servidor
                }
                EstadoPantalla.Error(mensaje)
            } catch (_: JsonParseException) {
                EstadoPantalla.Error(R.string.error_servidor)
            } catch (_: IOException) {
                EstadoPantalla.Error(R.string.error_conexion)
            }
        }
    }
}
