package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName
import java.sql.Time

class Tiempo{

    @SerializedName("fecha")
    var fecha=""
    @SerializedName("hora")
    var hora=""
    var tiempo= Time(0,0,0)
}

data class FechaFinalProductoResponse(
    @SerializedName("horaFinal")
    val horaFinal: String = "",
    @SerializedName("cantidad")
    val cantidad: Float = 0f
)