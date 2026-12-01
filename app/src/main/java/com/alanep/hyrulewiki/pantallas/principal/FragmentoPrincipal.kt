package com.alanep.hyrulewiki.pantallas.principal

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.alanep.hyrulewiki.R
import com.alanep.hyrulewiki.databinding.ElementoCategoriaBinding
import com.alanep.hyrulewiki.databinding.FragmentoPrincipalBinding

class FragmentoPrincipal : Fragment(R.layout.fragmento_principal) {
    override fun onViewCreated(vista: View, estadoGuardado: Bundle?) {
        val vistas = FragmentoPrincipalBinding.bind(vista)
        Categoria.entries.forEach { categoria ->
            val elemento = ElementoCategoriaBinding.inflate(layoutInflater, vistas.categorias, false)
            elemento.nombre.setText(categoria.titulo)
            elemento.icono.setImageResource(categoria.icono)
            elemento.root.setOnClickListener {
                val navegador = findNavController()
                if (navegador.currentDestination?.id == R.id.fragmento_principal) {
                    navegador.navigate(FragmentoPrincipalDirections.irPrincipalALista(categoria.clave))
                }
            }
            vistas.categorias.addView(elemento.root)
        }
    }
}
