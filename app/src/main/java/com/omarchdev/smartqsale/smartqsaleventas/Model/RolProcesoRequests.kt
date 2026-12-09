package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class ActualizarRolProcesoRequest(
    @SerializedName("idProceso")
    val idProceso: Int,
    @SerializedName("estado")
    val estado: Boolean
)

data class GuardarCambiosRolProcesoRequest(
    @SerializedName("idRol")
    val idRol: Int,
    @SerializedName("lista")
    val lista: List<mProcesoRol>
)
