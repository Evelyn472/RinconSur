
package com.example.rinconsur.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.rinconsur.data.local.movimiento.MovimientoEntity
import com.example.rinconsur.data.local.movimiento.MovimientoRepository
import com.example.rinconsur.data.local.movimiento.RinconSurDatabase
import com.example.rinconsur.data.remote.MovimientoDto
import com.example.rinconsur.data.remote.MovimientoRemoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MovimientoViewModel(application: Application) : AndroidViewModel(application) {

    private val database = RinconSurDatabase.obtenerInstancia(application)
    private val repository = MovimientoRepository(database.movimientoDao())
    private val remoteRepository = MovimientoRemoteRepository()

    val movimientos: StateFlow<List<MovimientoEntity>> =
        repository.obtenerTodos().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    var ultimoMovimiento by mutableStateOf<MovimientoEntity?>(null)
        private set

    var movimientosServidor by mutableStateOf<List<MovimientoDto>>(emptyList())
        private set

    var mensajeServidor by mutableStateOf("")
        private set

    init {
        sincronizarMovimientos()
    }

    suspend fun obtenerMovimiento(id: Int): MovimientoEntity? {
        return withContext(Dispatchers.IO) {
            repository.obtenerPorId(id)
        }
    }

    // Guardar solamente en Room
    suspend fun guardarMovimiento(
        movimiento: MovimientoEntity
    ): MovimientoEntity {
        val movimientoGuardado = withContext(Dispatchers.IO) {
            val id = repository.insertar(movimiento)
            movimiento.copy(id = id.toInt())
        }

        ultimoMovimiento = movimientoGuardado
        return movimientoGuardado
    }

    // Guardar en MySQL y Room
    suspend fun guardarMovimientoCompleto(
        movimiento: MovimientoEntity
    ): MovimientoEntity {

        val dto = MovimientoDto(
            accesoEntrada = movimiento.accesoEntrada,
            accesoSalida = movimiento.accesoSalida,
            sexo = movimiento.sexo,
            rangoEdad = movimiento.rangoEdad,
            tipoFlujo = movimiento.tipoFlujo,
            acompanantes = movimiento.acompanantes,
            fechaHora = movimiento.fechaHora
        )

        val respuestaServidor = withContext(Dispatchers.IO) {
            remoteRepository.guardar(dto)
        }

        val idServidor = respuestaServidor.id
            ?: throw Exception("El servidor no devolvió el ID del movimiento")

        val movimientoGuardado = withContext(Dispatchers.IO) {
            val nuevoMovimiento = movimiento.copy(
                id = 0,
                idServidor = idServidor
            )

            val idLocal = repository.insertar(nuevoMovimiento)

            nuevoMovimiento.copy(id = idLocal.toInt())
        }

        ultimoMovimiento = movimientoGuardado
        mensajeServidor = "Movimiento guardado en MySQL y Room"

        sincronizarMovimientos()

        return movimientoGuardado
    }

    // Actualizar en MySQL y Room
    suspend fun actualizarMovimientoCompleto(
        movimiento: MovimientoEntity
    ) {

        val idServidor = movimiento.idServidor
            ?: throw Exception("Este movimiento no tiene un ID de MySQL asociado")

        val dto = MovimientoDto(
            id = idServidor,
            accesoEntrada = movimiento.accesoEntrada,
            accesoSalida = movimiento.accesoSalida,
            sexo = movimiento.sexo,
            rangoEdad = movimiento.rangoEdad,
            tipoFlujo = movimiento.tipoFlujo,
            acompanantes = movimiento.acompanantes,
            fechaHora = movimiento.fechaHora
        )

        withContext(Dispatchers.IO) {
            remoteRepository.actualizar(idServidor, dto)
            repository.actualizar(movimiento)
        }

        mensajeServidor = "Movimiento actualizado en MySQL y Room"

        sincronizarMovimientos()
    }

    // Eliminar en MySQL y Room
    suspend fun eliminarMovimientoCompleto(
        movimiento: MovimientoEntity
    ) {

        val idServidor = movimiento.idServidor
            ?: throw Exception("Este movimiento no tiene un ID de MySQL asociado")

        val eliminado = withContext(Dispatchers.IO) {
            remoteRepository.eliminar(idServidor)
        }

        if (!eliminado) {
            throw Exception("No se pudo eliminar el movimiento del servidor")
        }

        withContext(Dispatchers.IO) {
            repository.eliminar(movimiento)
        }

        mensajeServidor = "Movimiento eliminado de MySQL y Room"

        sincronizarMovimientos()
    }

    // Actualizar solamente en Room
    fun actualizarMovimiento(movimiento: MovimientoEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.actualizar(movimiento)
        }
    }

    // Eliminar solamente de Room
    fun eliminarMovimiento(movimiento: MovimientoEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.eliminar(movimiento)
        }
    }

    // Consultar movimientos de MySQL
    fun obtenerMovimientosServidor() {
        viewModelScope.launch {
            try {
                movimientosServidor = withContext(Dispatchers.IO) {
                    remoteRepository.obtenerTodos()
                }

                mensajeServidor = "Movimientos consultados correctamente"

            } catch (e: Exception) {
                mensajeServidor = "Error al consultar: ${e.message}"
            }
        }
    }

    // Sincronizar MySQL con Room sin borrar registros locales
    fun sincronizarMovimientos() {
        viewModelScope.launch {
            try {
                val datosServidor = withContext(Dispatchers.IO) {
                    remoteRepository.obtenerTodos()
                }

                withContext(Dispatchers.IO) {

                    val registrosLocales = repository.obtenerTodos().first()

                    datosServidor.forEach { dto ->

                        val idServidor = dto.id ?: return@forEach

                        val registroExistente = registrosLocales.find {
                            it.idServidor == idServidor
                        }

                        val movimiento = MovimientoEntity(
                            id = registroExistente?.id ?: 0,
                            idServidor = idServidor,
                            accesoEntrada = dto.accesoEntrada,
                            accesoSalida = dto.accesoSalida,
                            sexo = dto.sexo,
                            rangoEdad = dto.rangoEdad,
                            tipoFlujo = dto.tipoFlujo,
                            acompanantes = dto.acompanantes,
                            fechaHora = dto.fechaHora
                        )

                        repository.insertar(movimiento)
                    }
                }

                movimientosServidor = datosServidor
                mensajeServidor = "Sincronización completada correctamente"

            } catch (e: Exception) {
                mensajeServidor = "Error al sincronizar: ${e.message}"
            }
        }
    }

    // Guardar directamente en el servidor
    fun guardarMovimientoServidor(movimiento: MovimientoDto) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    remoteRepository.guardar(movimiento)
                }

                mensajeServidor = "Movimiento guardado en el servidor"
                obtenerMovimientosServidor()

            } catch (e: Exception) {
                mensajeServidor = "Error al guardar: ${e.message}"
            }
        }
    }

    // Actualizar directamente en el servidor
    fun actualizarMovimientoServidor(
        id: Int,
        movimiento: MovimientoDto
    ) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    remoteRepository.actualizar(id, movimiento)
                }

                mensajeServidor = "Movimiento actualizado en el servidor"
                obtenerMovimientosServidor()

            } catch (e: Exception) {
                mensajeServidor = "Error al actualizar: ${e.message}"
            }
        }
    }

    // Eliminar directamente del servidor
    fun eliminarMovimientoServidor(id: Int) {
        viewModelScope.launch {
            try {
                val eliminado = withContext(Dispatchers.IO) {
                    remoteRepository.eliminar(id)
                }

                mensajeServidor = if (eliminado) {
                    "Movimiento eliminado del servidor"
                } else {
                    "No se pudo eliminar el movimiento"
                }

                obtenerMovimientosServidor()

            } catch (e: Exception) {
                mensajeServidor = "Error al eliminar: ${e.message}"
            }
        }
    }
}
