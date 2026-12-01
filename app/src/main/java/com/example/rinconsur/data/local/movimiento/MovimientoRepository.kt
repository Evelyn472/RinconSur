
package com.example.rinconsur.data.local.movimiento

import kotlinx.coroutines.flow.Flow

class MovimientoRepository(
    private val movimientoDao: MovimientoDao
) {

    // READ: obtener todos los registros
    fun obtenerTodos(): Flow<List<MovimientoEntity>> {
        return movimientoDao.obtenerTodos()
    }

    // READ: obtener un registro por ID
    suspend fun obtenerPorId(id: Int): MovimientoEntity? {
        return movimientoDao.obtenerPorId(id)
    }

    // CREATE: insertar un registro
    suspend fun insertar(movimiento: MovimientoEntity): Long {
        return movimientoDao.insertar(movimiento)
    }

    // UPDATE: actualizar un registro
    suspend fun actualizar(movimiento: MovimientoEntity) {
        movimientoDao.actualizar(movimiento)
    }

    // DELETE: eliminar un registro
    suspend fun eliminar(movimiento: MovimientoEntity) {
        movimientoDao.eliminar(movimiento)
    }

    // SINCRONIZACIÓN: reemplazar registros locales
    suspend fun reemplazarTodos(movimientos: List<MovimientoEntity>) {
        movimientoDao.reemplazarTodos(movimientos)
    }
}
