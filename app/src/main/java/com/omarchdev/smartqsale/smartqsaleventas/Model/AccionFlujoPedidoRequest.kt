package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class AccionFlujoPedidoRequest(
    @SerializedName("idAccionFlujo")
    val idAccionFlujo: Int,
    @SerializedName("idEstadoEntrega")
    val idEstadoEntrega: Int,
    @SerializedName("idPedido")
    val idPedido: Int,
    @SerializedName("mensaje")
    val mensaje: String,
    @SerializedName("marcado")
    val marcado: Boolean
)

data class AccionFlujoPagoPedidoRequest(
    @SerializedName("idAccionFlujo")
    val idAccionFlujo: Int,
    @SerializedName("idEstadoPago")
    val idEstadoPago: Int,
    @SerializedName("idPedido")
    val idPedido: Int
)
