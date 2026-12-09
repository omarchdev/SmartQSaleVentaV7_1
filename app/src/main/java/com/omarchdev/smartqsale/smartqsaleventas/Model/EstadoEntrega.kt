package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class EstadoEntrega(
    @SerializedName("bestado")
    var bestado: Boolean,
    @SerializedName("fechaEntrega")
    var fechaEntrega: String
)

data class VerificadoPedidoRequest(
    @SerializedName("idPedido")
    val idPedido: Int,
    @SerializedName("bEstado")
    val bEstado: Boolean
)