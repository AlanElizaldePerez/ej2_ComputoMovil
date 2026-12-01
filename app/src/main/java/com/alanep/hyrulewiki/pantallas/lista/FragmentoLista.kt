package com.alanep.hyrulewiki.pantallas.lista

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.alanep.hyrulewiki.R
import com.alanep.hyrulewiki.databinding.FragmentoListaBinding
import com.alanep.hyrulewiki.pantallas.EstadoPantalla
import com.alanep.hyrulewiki.pantallas.mostrar

class FragmentoLista : Fragment(R.layout.fragmento_lista) {
    private val modelo: ModeloLista by viewModels()

    override fun onViewCreated(vista: View, estadoGuardado: Bundle?) {
        val vistas = FragmentoListaBinding.bind(vista)
        val adaptador = AdaptadorEntradas { entrada ->
            val navegador = findNavController()
            if (navegador.currentDestination?.id == R.id.fragmento_lista) {
                navegador.navigate(FragmentoListaDirections.irListaADetalle(entrada.id))
            }
        }
        vistas.listadoEntradas.layoutManager = LinearLayoutManager(requireContext())
        vistas.listadoEntradas.adapter = adaptador
        vistas.estadoCarga.reintentar.setOnClickListener { modelo.reintentar() }

        modelo.estado.observe(viewLifecycleOwner) { estado ->
            vistas.estadoCarga.mostrar(estado, vistas.listadoEntradas)
            val entradas = (estado as? EstadoPantalla.Contenido)?.datos.orEmpty()
            vistas.avisoVacio.isVisible = estado is EstadoPantalla.Contenido && entradas.isEmpty()
            adaptador.submitList(entradas)
        }
    }
}
