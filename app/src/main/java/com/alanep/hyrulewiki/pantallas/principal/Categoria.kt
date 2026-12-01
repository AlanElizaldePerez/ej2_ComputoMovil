package com.alanep.hyrulewiki.pantallas.principal

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.alanep.hyrulewiki.R

enum class Categoria(val clave: String, @StringRes val titulo: Int, @DrawableRes val icono: Int) {
    CRIATURAS("creatures", R.string.categoria_criaturas, R.drawable.ic_criaturas),
    EQUIPO("equipment", R.string.categoria_equipo, R.drawable.ic_equipo),
    MATERIALES("materials", R.string.categoria_materiales, R.drawable.ic_materiales),
    MONSTRUOS("monsters", R.string.categoria_monstruos, R.drawable.ic_monstruos),
    TESORO("treasure", R.string.categoria_tesoro, R.drawable.ic_tesoro);

    companion object {
        fun desdeClave(clave: String?): Categoria? = entries.firstOrNull { it.clave == clave }
    }
}
