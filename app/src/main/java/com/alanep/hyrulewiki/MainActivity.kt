package com.alanep.hyrulewiki

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.fragment.NavHostFragment
import com.alanep.hyrulewiki.databinding.ActivityMainBinding
import com.alanep.hyrulewiki.pantallas.lista.FragmentoListaArgs
import com.alanep.hyrulewiki.pantallas.principal.Categoria

class MainActivity : AppCompatActivity() {
    override fun onCreate(estadoGuardado: Bundle?) {
        val preferencias = getSharedPreferences(PREFERENCIAS_APARIENCIA, MODE_PRIVATE)
        AppCompatDelegate.setDefaultNightMode(
            preferencias.getInt(CLAVE_MODO_TEMA, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        )
        val estadoCompatible = estadoGuardado?.takeIf { it.getBoolean(CLAVE_ESTADO_NAVEGACION) }
        super.onCreate(estadoCompatible)

        val modoOscuro = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val estiloOscuro = SystemBarStyle.dark(Color.TRANSPARENT)
        enableEdgeToEdge(
            statusBarStyle = if (modoOscuro) estiloOscuro else
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = if (modoOscuro) estiloOscuro else
                SystemBarStyle.light(Color.TRANSPARENT, getColor(R.color.fondo_lanzador))
        )
        val vistas = ActivityMainBinding.inflate(layoutInflater)
        setContentView(vistas.root)

        vistas.barra.menu.findItem(R.id.accion_tema).apply {
            setIcon(if (modoOscuro) R.drawable.ic_sol else R.drawable.ic_luna)
            setTitle(if (modoOscuro) R.string.cambiar_a_tema_claro else R.string.cambiar_a_tema_oscuro)
        }
        vistas.barra.setOnMenuItemClickListener { elemento ->
            if (elemento.itemId != R.id.accion_tema) return@setOnMenuItemClickListener false
            val nuevoModo = if (modoOscuro) AppCompatDelegate.MODE_NIGHT_NO
                else AppCompatDelegate.MODE_NIGHT_YES
            preferencias.edit().putInt(CLAVE_MODO_TEMA, nuevoModo).apply()
            AppCompatDelegate.setDefaultNightMode(nuevoModo)
            true
        }

        ViewCompat.setOnApplyWindowInsetsListener(vistas.root) { vista, margenes ->
            val zonaSegura = margenes.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout() or
                    WindowInsetsCompat.Type.ime()
            )
            vista.updatePadding(
                left = zonaSegura.left,
                top = zonaSegura.top,
                right = zonaSegura.right,
                bottom = zonaSegura.bottom
            )
            margenes
        }

        val contenedor = supportFragmentManager.findFragmentById(R.id.contenedor_navegacion) as NavHostFragment
        val navegador = contenedor.navController
        val iconoVolver = vistas.barra.navigationIcon
        vistas.barra.setNavigationOnClickListener { navegador.navigateUp() }
        navegador.addOnDestinationChangedListener { _, destino, argumentos ->
            val titulo = when (destino.id) {
                R.id.fragmento_lista -> {
                    val clave = argumentos?.let { FragmentoListaArgs.fromBundle(it).categoria }
                    Categoria.desdeClave(clave)?.titulo ?: R.string.titulo_categorias
                }
                R.id.fragmento_detalle -> R.string.titulo_detalle
                else -> null
            }
            vistas.barra.title = titulo?.let(::getText)
            vistas.barra.navigationIcon = iconoVolver.takeIf { titulo != null }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(CLAVE_ESTADO_NAVEGACION, true)
    }

    private companion object {
        const val PREFERENCIAS_APARIENCIA = "apariencia"
        const val CLAVE_MODO_TEMA = "modo_tema"
        const val CLAVE_ESTADO_NAVEGACION = "estado_navegacion_es"
    }
}
