package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class GeneraPromocionRequest(
    @SerializedName("idPedido")
    val idPedido: Int,
    @SerializedName("nroPlaca")
    val nroPlaca: String
)

data class ActualizarPedidoProductoUnicoRequest(
    @SerializedName("idZonaServicio")
    val idZonaServicio: Int,
    @SerializedName("cDescripcionZona")
    val cDescripcionZona: String,
    @SerializedName("cHoraInicio")
    val cHoraInicio: String,
    @SerializedName("cHoraFinal")
    val cHoraFinal: String,
    @SerializedName("cObservacion")
    val cObservacion: String,
    @SerializedName("idPedido")
    val idPedido: Int,
    @SerializedName("idDetallePedido")
    val idDetallePedido: Int,
    @SerializedName("idProducto")
    val idProducto: Int
)
