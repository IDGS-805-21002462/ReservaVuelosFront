package com.diegop.reservavuelosapp.Modelo

import com.google.gson.annotations.SerializedName

data class ResponseMensaje(
    @SerializedName("mensaje") val mensaje: String,
    @SerializedName("id") val id: Int? = null
)