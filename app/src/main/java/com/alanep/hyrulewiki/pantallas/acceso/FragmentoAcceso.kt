package com.alanep.hyrulewiki.pantallas.acceso

import android.content.Context
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.alanep.hyrulewiki.BuildConfig
import com.alanep.hyrulewiki.R
import com.alanep.hyrulewiki.databinding.FragmentoAccesoBinding

class FragmentoAcceso : Fragment(R.layout.fragmento_acceso) {
    override fun onViewCreated(vista: View, estadoGuardado: Bundle?) {
        val vistas = FragmentoAccesoBinding.bind(vista)
        vistas.correo.doAfterTextChanged {
            vistas.campoCorreo.error = null
            vistas.errorAcceso.text = null
        }
        vistas.contrasena.doAfterTextChanged {
            vistas.campoContrasena.error = null
            vistas.errorAcceso.text = null
        }
        vistas.botonEntrar.setOnClickListener { iniciarSesion(vistas) }
        vistas.contrasena.setOnEditorActionListener { _, accion, _ ->
            if (accion == EditorInfo.IME_ACTION_DONE) {
                iniciarSesion(vistas)
                true
            } else {
                false
            }
        }
    }

    private fun iniciarSesion(vistas: FragmentoAccesoBinding) {
        val correo = vistas.correo.text.toString().trim()
        val contrasena = vistas.contrasena.text.toString()
        val errorCorreo = when {
            correo.isEmpty() -> R.string.error_correo_requerido
            !Patterns.EMAIL_ADDRESS.matcher(correo).matches() -> R.string.error_correo_invalido
            else -> null
        }
        val errorContrasena = if (contrasena.isBlank()) R.string.error_contrasena_requerida else null

        vistas.campoCorreo.error = errorCorreo?.let(::getText)
        vistas.campoContrasena.error = errorContrasena?.let(::getText)
        if (errorCorreo != null) {
            vistas.correo.requestFocus()
            return
        }
        if (errorContrasena != null) {
            vistas.contrasena.requestFocus()
            return
        }
        if (!correo.equals(BuildConfig.CORREO_DEMO, ignoreCase = true) ||
            contrasena != BuildConfig.CONTRASENA_DEMO
        ) {
            vistas.errorAcceso.setText(R.string.error_credenciales)
            return
        }

        val navegador = findNavController()
        if (navegador.currentDestination?.id == R.id.fragmento_acceso) {
            val teclado = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            teclado.hideSoftInputFromWindow(vistas.root.windowToken, 0)
            navegador.navigate(FragmentoAccesoDirections.irAccesoAPrincipal())
        }
    }
}
