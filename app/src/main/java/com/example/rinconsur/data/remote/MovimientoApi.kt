
package com.example.rinconsur.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

data class MovimientoDto(
    val id: Int? = null,
    val accesoEntrada: Int,
    val accesoSalida: Int,
    val sexo: String,
    val rangoEdad: String,
    val tipoFlujo: String,
    val acompanantes: Int,
    val fechaHora: Long
)

interface MovimientoApi {

    @GET("api/movimientos")
    suspend fun obtenerTodos(): List<MovimientoDto>

    @GET("api/movimientos/{id}")
    suspend fun obtenerPorId(
        @Path("id") id: Int
    ): MovimientoDto

    @POST("api/movimientos")
    suspend fun guardar(
        @Body movimiento: MovimientoDto
    ): Response<MovimientoDto>

    @PUT("api/movimientos/{id}")
    suspend fun actualizar(
        @Path("id") id: Int,
        @Body movimiento: MovimientoDto
    ): Response<MovimientoDto>

    @DELETE("api/movimientos/{id}")
    suspend fun eliminar(
        @Path("id") id: Int
    ): Response<Unit>
}
