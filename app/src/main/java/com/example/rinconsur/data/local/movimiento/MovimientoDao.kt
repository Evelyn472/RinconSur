
package com.example.rinconsur.data.local.movimiento

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimientoDao {

    // READ: consultar todos los registros
    @Query("SELECT * FROM movimientos ORDER BY fechaHora DESC")
    fun obtenerTodos(): Flow<List<MovimientoEntity>>

    // READ: consultar un registro por su ID local
    @Query("SELECT * FROM movimientos WHERE id = :id")
    suspend fun obtenerPorId(id: Int): MovimientoEntity?

    // CREATE: insertar un registro
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(movimiento: MovimientoEntity): Long

    // CREATE: insertar varios registros
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(movimientos: List<MovimientoEntity>)

    // UPDATE: modificar un registro
    @Update
    suspend fun actualizar(movimiento: MovimientoEntity)

    // DELETE: eliminar un registro
    @Delete
    suspend fun eliminar(movimiento: MovimientoEntity)

    // DELETE: eliminar todos los registros locales
    @Query("DELETE FROM movimientos")
    suspend fun eliminarTodos()

    // SINCRONIZACIÓN: reemplazar los registros dentro de una transacción
    @Transaction
    suspend fun reemplazarTodos(movimientos: List<MovimientoEntity>) {
        eliminarTodos()
        insertarTodos(movimientos)
    }
}
