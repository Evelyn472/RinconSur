
package com.example.rinconsur

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.rinconsur.data.local.movimiento.MovimientoDao
import com.example.rinconsur.data.local.movimiento.MovimientoEntity
import com.example.rinconsur.data.local.movimiento.MovimientoRepository
import com.example.rinconsur.data.local.movimiento.RinconSurDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MovimientoRepositoryTest {

    private lateinit var database: RinconSurDatabase
    private lateinit var repository: MovimientoRepository

    @Before
    fun preparar() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        database = Room.inMemoryDatabaseBuilder(
            context,
            RinconSurDatabase::class.java
        ).allowMainThreadQueries().build()

        val dao: MovimientoDao = database.movimientoDao()
        repository = MovimientoRepository(dao)
    }

    @After
    fun cerrar() {
        database.close()
    }

    private fun crearMovimiento() = MovimientoEntity(
        accesoEntrada = 1,
        accesoSalida = 2,
        sexo = "Femenino",
        rangoEdad = "18-30",
        tipoFlujo = "Compra",
        acompanantes = 1,
        fechaHora = 1000L
    )

    @Test
    fun insertarMovimientoCorrectamente() = runBlocking {
        val id = repository.insertar(crearMovimiento())
        assertTrue(id > 0)
    }

    @Test
    fun consultarMovimientoPorId() = runBlocking {
        val id = repository.insertar(crearMovimiento())

        val movimiento = repository.obtenerPorId(id.toInt())

        assertNotNull(movimiento)
        assertEquals("Compra", movimiento?.tipoFlujo)
    }

    @Test
    fun consultarTodosLosMovimientos() = runBlocking {
        repository.insertar(crearMovimiento())

        val movimientos = repository.obtenerTodos().first()

        assertEquals(1, movimientos.size)
    }

    @Test
    fun actualizarMovimientoCorrectamente() = runBlocking {
        val id = repository.insertar(crearMovimiento())
        val original = repository.obtenerPorId(id.toInt())!!

        val actualizado = original.copy(tipoFlujo = "Tránsito")
        repository.actualizar(actualizado)

        val resultado = repository.obtenerPorId(id.toInt())

        assertEquals("Tránsito", resultado?.tipoFlujo)
    }

    @Test
    fun eliminarMovimientoCorrectamente() = runBlocking {
        val id = repository.insertar(crearMovimiento())
        val movimiento = repository.obtenerPorId(id.toInt())!!

        repository.eliminar(movimiento)

        assertNull(repository.obtenerPorId(id.toInt()))
    }

    @Test
    fun reemplazarTodosLosMovimientos() = runBlocking {
        repository.insertar(crearMovimiento())

        val nuevo = crearMovimiento().copy(
            tipoFlujo = "Tránsito",
            fechaHora = 2000L
        )

        repository.reemplazarTodos(listOf(nuevo))

        val resultado = repository.obtenerTodos().first()

        assertEquals(1, resultado.size)
        assertEquals("Tránsito", resultado.first().tipoFlujo)
    }
}
