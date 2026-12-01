
package com.example.rinconsur

import androidx.test.core.app.ApplicationProvider
import android.app.Application
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.rinconsur.viewmodel.UsuarioViewModel
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UsuarioViewModelTest {

    private lateinit var viewModel: UsuarioViewModel
    private lateinit var application: Application

    @Before
    fun preparar() {
        application = ApplicationProvider.getApplicationContext()

        application.getSharedPreferences(
            "usuarios_rincon_sur",
            android.content.Context.MODE_PRIVATE
        ).edit().clear().commit()

        viewModel = UsuarioViewModel(application)
    }

    @Test
    fun registrarUsuarioCorrectamente() {
        val resultado = viewModel.registrarUsuario(
            "Evelyn",
            "1234",
            "1234"
        )

        assertEquals("Cuenta creada exitosamente", resultado)
    }

    @Test
    fun noPermitirRegistroConUsuarioInvalido() {
        val resultado = viewModel.registrarUsuario(
            "Ana",
            "1234",
            "1234"
        )

        assertEquals(
            "El usuario debe tener al menos 4 caracteres",
            resultado
        )
    }

    @Test
    fun noPermitirRegistroConContrasenasDiferentes() {
        val resultado = viewModel.registrarUsuario(
            "Evelyn",
            "1234",
            "5678"
        )

        assertEquals("Las contraseñas no coinciden", resultado)
    }

    @Test
    fun registrarAdministradorConCodigoCorrecto() {
        val resultado = viewModel.registrarAdministrador(
            "Admin",
            "1234",
            "1234",
            "RINCON2026"
        )

        assertEquals("Cuenta creada exitosamente", resultado)
    }

    @Test
    fun rechazarCodigoAdministradorIncorrecto() {
        val resultado = viewModel.registrarAdministrador(
            "Admin",
            "1234",
            "1234",
            "INCORRECTO"
        )

        assertEquals("Código de autorización incorrecto", resultado)
    }

    @Test
    fun iniciarSesionCorrectamente() {
        viewModel.registrarUsuario("Evelyn", "1234", "1234")

        assertTrue(viewModel.iniciarSesion("Evelyn", "1234"))
        assertEquals("evelyn", viewModel.usuarioActual)
        assertEquals("trabajador", viewModel.rolActual)
    }

    @Test
    fun rechazarInicioSesionConContrasenaIncorrecta() {
        viewModel.registrarUsuario("Evelyn", "1234", "1234")

        assertFalse(viewModel.iniciarSesion("Evelyn", "5678"))
    }

    @Test
    fun reconocerRolAdministrador() {
        viewModel.registrarAdministrador(
            "Admin",
            "1234",
            "1234",
            "RINCON2026"
        )

        assertTrue(viewModel.iniciarSesion("Admin", "1234"))
        assertTrue(viewModel.esAdministrador())
    }

    @Test
    fun cerrarSesionDebeLimpiarUsuarioActual() {
        viewModel.registrarUsuario("Evelyn", "1234", "1234")
        viewModel.iniciarSesion("Evelyn", "1234")

        viewModel.cerrarSesion()

        assertEquals("", viewModel.usuarioActual)
        assertEquals("", viewModel.rolActual)
    }

    @Test
    fun trabajadorNoPuedeEliminarUsuarios() {
        viewModel.registrarUsuario("Evelyn", "1234", "1234")
        viewModel.iniciarSesion("Evelyn", "1234")

        assertFalse(viewModel.eliminarUsuario("Ana"))
    }

    @Test
    fun administradorPuedeEliminarTrabajador() {
        viewModel.registrarUsuario("Evelyn", "1234", "1234")
        viewModel.registrarAdministrador(
            "Admin",
            "1234",
            "1234",
            "RINCON2026"
        )

        viewModel.iniciarSesion("Admin", "1234")

        assertTrue(viewModel.eliminarUsuario("Evelyn"))
    }

    @Test
    fun administradorNoPuedeEliminarseASiMismo() {
        viewModel.registrarAdministrador(
            "Admin",
            "1234",
            "1234",
            "RINCON2026"
        )

        viewModel.iniciarSesion("Admin", "1234")

        assertFalse(viewModel.eliminarUsuario("Admin"))
    }
}
