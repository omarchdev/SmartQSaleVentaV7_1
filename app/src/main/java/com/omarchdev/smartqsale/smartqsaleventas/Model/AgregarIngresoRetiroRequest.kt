package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName
import java.math.BigDecimal

data class AgregarIngresoRetiroRequest(
    @SerializedName("tipoRegistro")
    val tipoRegistro: Byte,
    @SerializedName("monto")
    val monto: BigDecimal,
    @SerializedName("idMotivo")
    val idMotivo: Int,
    @SerializedName("idMedioPago")
    val idMedioPago: Int,
    @SerializedName("descripcion")
    val descripcion: String,
    @SerializedName("idCierre")
    val idCierre: Int
)
