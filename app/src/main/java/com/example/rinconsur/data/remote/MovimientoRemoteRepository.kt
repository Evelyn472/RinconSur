
package com.example.rinconsur.data.remote

class MovimientoRemoteRepository(
    private val api: MovimientoApi = RetrofitClient.api
) {

    suspend fun obtenerTodos(): List<MovimientoDto> {
        return api.obtenerTodos()
    }

    suspend fun obtenerPorId(id: Int): MovimientoDto {
        return api.obtenerPorId(id)
    }

    suspend fun guardar(movimiento: MovimientoDto): MovimientoDto {
        val respuesta = api.guardar(movimiento)

        if (respuesta.isSuccessful) {
            return respuesta.body()
                ?: throw Exception("No se recibió el movimiento guardado")
        } else {
            throw Exception("Error al guardar: ${respuesta.code()}")
        }
    }

    suspend fun actualizar(
        id: Int,
        movimiento: MovimientoDto
    ): MovimientoDto {
        val respuesta = api.actualizar(id, movimiento)

        if (respuesta.isSuccessful) {
            return respuesta.body()
                ?: throw Exception("No se recibió el movimiento actualizado")
        } else {
            throw Exception("Error al actualizar: ${respuesta.code()}")
        }
    }

    suspend fun eliminar(id: Int): Boolean {
        val respuesta = api.eliminar(id)
        return respuesta.isSuccessful
    }
}
