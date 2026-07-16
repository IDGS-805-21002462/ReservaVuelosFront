package com.diegop.reservavuelosapp.Network

import com.diegop.reservavuelosapp.Modelo.ResponseMensaje
import com.diegop.reservavuelosapp.Modelo.Vuelo
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface VueloApiService {

    @GET("api/vuelos")
    suspend fun obtenerVuelos(): List<Vuelo>

    @POST("api/vuelos")
    suspend fun agregarVuelo(@Body vuelo: Vuelo): ResponseMensaje

    @PUT("api/vuelos/{id}")
    suspend fun modificarVuelo(@Path("id") id: Int, @Body vuelo: Vuelo): ResponseMensaje

    @DELETE("api/vuelos/{id}")
    suspend fun eliminarVuelo(@Path("id") id: Int): ResponseMensaje
}