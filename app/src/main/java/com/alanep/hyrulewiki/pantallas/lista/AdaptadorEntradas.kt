package com.alanep.hyrulewiki.pantallas.lista

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.alanep.hyrulewiki.databinding.ElementoEntradaBinding
import com.alanep.hyrulewiki.datos.Entrada
import com.alanep.hyrulewiki.pantallas.cargarImagenEntrada
import com.alanep.hyrulewiki.pantallas.nombreVisible
import com.bumptech.glide.Glide

class AdaptadorEntradas(private val alSeleccionar: (Entrada) -> Unit) :
    ListAdapter<Entrada, AdaptadorEntradas.VistaEntrada>(ComparadorEntradas) {

    init {
        stateRestorationPolicy = StateRestorationPolicy.PREVENT_WHEN_EMPTY
    }

    override fun onCreateViewHolder(contenedor: ViewGroup, tipoVista: Int): VistaEntrada =
        VistaEntrada(ElementoEntradaBinding.inflate(LayoutInflater.from(contenedor.context), contenedor, false))

    override fun onBindViewHolder(vistaEntrada: VistaEntrada, posicion: Int) {
        val entrada = getItem(posicion)
        vistaEntrada.vistas.nombre.text = entrada.nombre.nombreVisible()
        vistaEntrada.vistas.imagen.cargarImagenEntrada(entrada.imagen)
        vistaEntrada.vistas.root.setOnClickListener { alSeleccionar(entrada) }
    }

    override fun onViewRecycled(vistaEntrada: VistaEntrada) {
        Glide.with(vistaEntrada.vistas.imagen).clear(vistaEntrada.vistas.imagen)
        super.onViewRecycled(vistaEntrada)
    }

    class VistaEntrada(val vistas: ElementoEntradaBinding) : RecyclerView.ViewHolder(vistas.root)

    private object ComparadorEntradas : DiffUtil.ItemCallback<Entrada>() {
        override fun areItemsTheSame(anterior: Entrada, actual: Entrada): Boolean = anterior.id == actual.id

        override fun areContentsTheSame(anterior: Entrada, actual: Entrada): Boolean = anterior == actual
    }
}
