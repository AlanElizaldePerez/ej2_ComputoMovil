package com.alanep.hyrulewiki.pantallas.detalle

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.alanep.hyrulewiki.R
import com.alanep.hyrulewiki.databinding.FragmentoDetalleBinding
import com.alanep.hyrulewiki.datos.Entrada
import com.alanep.hyrulewiki.pantallas.EstadoPantalla
import com.alanep.hyrulewiki.pantallas.cargarImagenEntrada
import com.alanep.hyrulewiki.pantallas.mostrar
import com.alanep.hyrulewiki.pantallas.nombreVisible
import com.alanep.hyrulewiki.pantallas.principal.Categoria

class FragmentoDetalle : Fragment(R.layout.fragmento_detalle) {
    private val modelo: ModeloDetalle by viewModels()

    override fun onViewCreated(vista: View, estadoGuardado: Bundle?) {
        val vistas = FragmentoDetalleBinding.bind(vista)
        vistas.estadoCarga.reintentar.setOnClickListener { modelo.reintentar() }
        modelo.estado.observe(viewLifecycleOwner) { estado ->
            vistas.estadoCarga.mostrar(estado, vistas.contenido)
            if (estado is EstadoPantalla.Contenido) mostrarEntrada(vistas, estado.datos)
        }
    }

    private fun mostrarEntrada(vistas: FragmentoDetalleBinding, entrada: Entrada) {
        val categoria = Categoria.desdeClave(entrada.categoria)
        vistas.categoria.text = categoria?.let { getText(it.titulo) } ?: entrada.categoria.nombreVisible()
        vistas.nombre.text = entrada.nombre.nombreVisible()
        vistas.imagen.cargarImagenEntrada(entrada.imagen)
        vistas.descripcion.text = entrada.descripcion?.takeIf { it.isNotBlank() }
            ?: getText(R.string.descripcion_desconocida)

        val ubicaciones = entrada.ubicacionesComunes.orEmpty().filterNotNull().filter { it.isNotBlank() }
        vistas.ubicaciones.text = if (ubicaciones.isEmpty()) {
            getText(R.string.ubicaciones_desconocidas)
        } else {
            ubicaciones.joinToString("\n") { getString(R.string.linea_ubicacion, it) }
        }
    }
}
