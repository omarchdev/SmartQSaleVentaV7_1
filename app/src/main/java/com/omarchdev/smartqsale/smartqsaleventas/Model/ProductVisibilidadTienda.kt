package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class ProductVisibilidadTienda(
    @SerializedName("idProductConfigTienda")
    val idProductConfigTienda: Int,
    @SerializedName("tienda")
    var tienda: Tienda,
    @SerializedName("visible")
    var visible: Boolean,
    @SerializedName("idProducto")
    var idProducto: Int
)

class ProductVisibilidadEnTiendas {

    @SerializedName("idProduct")
    var idProduct: Int = 0
    @SerializedName("listadoVisibilidad")
    var listadoVisibilidad = ArrayList<ProductVisibilidadTienda>()

}

data class ActualizarVisibilidadProductoTiendaRequest(
    @SerializedName("idProductTienda")
    val idProductTienda: Int,
    @SerializedName("visible")
    val visible: Boolean
)