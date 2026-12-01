
package com.example.rinconsur

import androidx.test.core.app.ApplicationProvider
import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.rinconsur.data.UsuarioRepository
import com.example.rinconsur.model.Usuario
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UsuarioRepositoryTest {

    private lateinit var repository: UsuarioRepository
    private lateinit var context: Context

    @Before
    fun preparar() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences(
            "usuarios_rincon_sur",
            Context.MODE_PRIVATE
        ).edit().clear().commit()

        repository = UsuarioRepository(context)
    }

    @Test
    fun registrarUsuarioCorrectamente() {
        val resultado = repository.registrar(
            Usuario("Evelyn", "1234")
        )
        assertTrue(resultado)
    }

    @Test
    fun noPermitirUsuariosDuplicados() {
        repository.registrar(Usuario("Evelyn", "1234"))

        val resultado = repository.registrar(
            Usuario("Evelyn", "5678")
        )

        assertFalse(resultado)
    }

    @Test
    fun buscarUsuarioRegistrado() {
        repository.registrar(Usuario("Evelyn", "1234"))

        val usuario = repository.buscarPorNombreUsuario("Evelyn")

        assertNotNull(usuario)
        assertEquals("1234", usuario?.contraseña)
    }

    @Test
    fun obtenerRolTrabajador() {
        repository.registrar(Usuario("Ana", "1234"))

        assertEquals("trabajador", repository.obtenerRol("Ana"))
    }

    @Test
    fun obtenerRolAdministrador() {
        repository.registrar(Usuario("Admin", "1234"), "administrador")

        assertEquals("administrador", repository.obtenerRol("Admin"))
    }

    @Test
    fun guardarYObtenerFoto() {
        repository.guardarFotoUsuario("Evelyn", "/fotos/evelyn.jpg")

        assertEquals(
            "/fotos/evelyn.jpg",
            repository.obtenerFotoUsuario("Evelyn")
        )
    }

    @Test
    fun eliminarUsuarioRegistrado() {
        repository.registrar(Usuario("Evelyn", "1234"))

        assertTrue(repository.eliminarUsuario("Evelyn"))
        assertNull(repository.buscarPorNombreUsuario("Evelyn"))
    }

    @Test
    fun listarTrabajadores() {
        repository.registrar(Usuario("Ana", "1234"))
        repository.registrar(Usuario("Admin", "1234"), "administrador")

        assertEquals(listOf("ana"), repository.obtenerTrabajadores())
    }
}

