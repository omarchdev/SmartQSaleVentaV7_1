package com.omarchdev.smartqsale.smartqsaleventas.Model

import com.google.gson.annotations.SerializedName

data class GuardarCabeceraPedidoRequest(
    @SerializedName("idCabeceraPedido")
    val idCabeceraPedido: Int,
    @SerializedName("idVendedor")
    val idVendedor: Int,
    @SerializedName("nombreVendedor")
    val nombreVendedor: String,
    @SerializedName("idCliente")
    val idCliente: Int,
    @SerializedName("nombreCliente")
    val nombreCliente: String,
    @SerializedName("idTipoDocSunat")
    val idTipoDocSunat: Int,
    @SerializedName("numDocCliente")
    val numDocCliente: String,
    @SerializedName("direccionCliente")
    val direccionCliente: String,
    @SerializedName("idTipoDocumento")
    val idTipoDocumento: Int
)

data class NotificacionPedidoResponse(
    @SerializedName("mensaje_notificacion")
    val mensajeNotificacion: String = "",
    @SerializedName("nro_pedidos_nuevo")
    val nroPedidosNuevo: Int = 0,
    @SerializedName("tienePedidosNuevos")
    val tienePedidosNuevos: Boolean = false,
    @SerializedName("idPedidoUnico")
    val idPedidoUnico: Int = 0
)

data class ReportePeriodoDataResponse(
    @SerializedName("productos")
    val productos: List<ProductoEnVenta> = emptyList(),
    @SerializedName("totalesPorTienda")
    val totalesPorTienda: List<TotalPorTienda> = emptyList(),
    @SerializedName("pagosDocumentos")
    val pagosDocumentos: List<PagosDocPago> = emptyList(),
    @SerializedName("pagosPorTipo")
    val pagosPorTipo: List<PagoPorTipoPago> = emptyList(),
    @SerializedName("descuentos")
    val descuentos: List<DescuentoPorTienda> = emptyList(),
    @SerializedName("movimientos")
    val movimientos: List<MovCajaTienda> = emptyList()
)
