
package com.example.rinconsur.viewmodel

object UsuarioValidator {

    fun validarUsuario(nombre: String): String? {
        if (nombre.isBlank()) {
            return "Ingresa un nombre de usuario"
        }

        if (nombre.length < 4) {
            return "El usuario debe tener al menos 4 caracteres"
        }

        if (!nombre.matches(Regex("^[a-zA-Z0-9_.]+$"))) {
            return "Usa solo letras, números, punto o guion bajo"
        }

        return null
    }

    fun validarContraseña(contraseña: String): String? {
        if (!contraseña.matches(Regex("^[0-9]{4}$"))) {
            return "La contraseña debe tener exactamente 4 números"
        }

        return null
    }
}
