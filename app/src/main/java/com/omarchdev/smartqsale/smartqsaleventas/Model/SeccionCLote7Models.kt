package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName
import java.math.BigDecimal

data class GuardarProductoDetallePedidoRequest(
    @SerializedName("idCabeceraPedido")
    val idCabeceraPedido: Int,
    @SerializedName("numeroItem")
    val numeroItem: Int,
    @SerializedName("idProducto")
    val idProducto: Int,
    @SerializedName("nombreProducto")
    val nombreProducto: String,
    @SerializedName("cantidad")
    val cantidad: Int,
    @SerializedName("precioUnidad")
    val precioUnidad: BigDecimal,
    @SerializedName("subtotalUnidad")
    val subtotalUnidad: BigDecimal,
    @SerializedName("metodo")
    val metodo: String
)
