package com.diegop.reservavuelosapp.Modelo

import com.google.gson.annotations.SerializedName

data class Vuelo(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("origen") val origen: String,
    @SerializedName("destino") val destino: String,
    @SerializedName("fecha") val fecha: String,
    @SerializedName("aerolinea") val aerolinea: String,
    @SerializedName("precio") val precio: Double
)