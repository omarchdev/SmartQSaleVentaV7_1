package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class GuardarDetallePedidoCwRequest(
    @SerializedName("idCabeceraPedido")
    val idCabeceraPedido: Int,
    @SerializedName("observacion")
    val observacion: String,
    @SerializedName("fechaInicio")
    val fechaInicio: String,
    @SerializedName("fechaFinal")
    val fechaFinal: String,
    @SerializedName("idOperario")
    val idOperario: Int,
    @SerializedName("idZonaServicio")
    val idZonaServicio: Int,
    @SerializedName("idMarca")
    val idMarca: Int,
    @SerializedName("desColor")
    val desColor: String
)

data class DatosPedidoCwResponse(
    @SerializedName("cabeceraPedido")
    val cabeceraPedido: mCabeceraPedido? = null,
    @SerializedName("operarios")
    val operarios: List<mOperario> = emptyList()
)
