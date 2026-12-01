
package com.example.rinconsur

import com.example.rinconsur.viewmodel.UsuarioValidator
import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    // VALIDACIÓN DE USUARIO

    @Test
    fun usuarioVacioDebeMostrarError() {
        assertEquals(
            "Ingresa un nombre de usuario",
            UsuarioValidator.validarUsuario("")
        )
    }

    @Test
    fun usuarioDemasiadoCortoDebeMostrarError() {
        assertEquals(
            "El usuario debe tener al menos 4 caracteres",
            UsuarioValidator.validarUsuario("Ana")
        )
    }

    @Test
    fun usuarioConCaracteresInvalidosDebeMostrarError() {
        assertEquals(
            "Usa solo letras, números, punto o guion bajo",
            UsuarioValidator.validarUsuario("Ana@123")
        )
    }

    @Test
    fun usuarioValidoNoDebeMostrarError() {
        assertNull(UsuarioValidator.validarUsuario("Evelyn_123"))
    }

    // VALIDACIÓN DE CONTRASEÑA

    @Test
    fun contraseñaConMenosDeCuatroNumerosDebeMostrarError() {
        assertEquals(
            "La contraseña debe tener exactamente 4 números",
            UsuarioValidator.validarContraseña("123")
        )
    }

    @Test
    fun contraseñaConMasDeCuatroNumerosDebeMostrarError() {
        assertEquals(
            "La contraseña debe tener exactamente 4 números",
            UsuarioValidator.validarContraseña("12345")
        )
    }

    @Test
    fun contraseñaConLetrasDebeMostrarError() {
        assertEquals(
            "La contraseña debe tener exactamente 4 números",
            UsuarioValidator.validarContraseña("12a4")
        )
    }

    @Test
    fun contraseñaValidaNoDebeMostrarError() {
        assertNull(UsuarioValidator.validarContraseña("1234"))
    }
}
