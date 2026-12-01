package com.alanep.hyrulewiki.pantallas

import android.view.View
import android.widget.ImageView
import androidx.core.view.isVisible
import com.alanep.hyrulewiki.R
import com.alanep.hyrulewiki.databinding.VistaEstadoCargaBinding
import com.bumptech.glide.Glide
import java.util.Locale

fun String.nombreVisible(): String = replaceFirstChar { it.titlecase(Locale.ENGLISH) }

fun ImageView.cargarImagenEntrada(url: String?) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.ic_sin_imagen)
        .error(R.drawable.ic_sin_imagen)
        .fallback(R.drawable.ic_sin_imagen)
        .into(this)
}

fun VistaEstadoCargaBinding.mostrar(estado: EstadoPantalla<*>, contenido: View) {
    root.isVisible = estado !is EstadoPantalla.Contenido
    progreso.isVisible = estado is EstadoPantalla.Cargando
    grupoError.isVisible = estado is EstadoPantalla.Error
    contenido.isVisible = estado is EstadoPantalla.Contenido
    if (estado is EstadoPantalla.Error) mensaje.setText(estado.mensaje)
}
