package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Model.ConfiguracionEmpresa
import com.omarchdev.smartqsale.smartqsaleventas.Model.Control1Cliente
import com.omarchdev.smartqsale.smartqsaleventas.Model.Control2Cliente
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoAtencion
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoDocumento
import com.omarchdev.smartqsale.smartqsaleventas.Model.mDocPago
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoTienda
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

data class CredencialUsuarioDto(
    val usuario: String = "",
    val contrasenia: String = ""
)

data class TiendaSimpleDto(
    val idTienda: Int = 0,
    val nombreTienda: String = ""
)

data class LogUserResultDto(
    val nombreTienda: String = "",
    val razonSocial: String = "",
    val direccion: String = "",
    val numRuc: String = "",
    val nombreRegistro: String = "",
    val nombreComercial: String = "",
    val idCompany: Int = 0,
    val host: String = "",
    val dbName: String = "",
    val userDbName: String = "",
    val passDbName: String = "",
    val estadoCredencial: Boolean = false,
    val codeResult: Int = 0,
    val mensajeResult: String = "",
    val numTiendas: Int = 0,
    val idLincencia: Int = 0,
    val tiendas: List<TiendaSimpleDto> = emptyList()
)

data class ValidarUsuarioResponseDto(
    val respuesta: Byte = 0,
    val idLicencia: Int = 0,
    val idCompany: Int = 0,
    val nombreTienda: String = "",
    val numRuc: String = "",
    val razonSocial: String = "",
    val direccion: String = "",
    val tiendas: List<TiendaSimpleDto> = emptyList()
)

data class PermisoProcesoDto(
    val idProceso: Int = 0,
    val acceso: Boolean = false
)

data class TipoDocumentoAppDto(
    val idTipoDocumento: Int = 0,
    val idDocSunat: Int = 0,
    val cDescripcionCorta: String = "",
    val bVerificarDireccion: Boolean = false,
    val longitudNumeroDoc: Int = 0,
    val denominacionNumero: String = "",
    val denominacionCliente: String = "",
    val verificaRuc: Boolean = false
)

data class TipoDocPagoAppDto(
    val idDoc: Int = 0,
    val idEnvio: Int = 0,
    val cDescripcion: String = "",
    val generaDocPago: Boolean = false
)

data class TipoAtencionDto(
    val idTipoAtencion: Int = 0,
    val descripcion: String = ""
)

data class LogPinV2RequestDto(
    val idCompany: Int = 0,
    val pinUser: String = "",
    val imei: String = "",
    val marcaTerminal: String = "",
    val modeloTerminal: String = "",
    val versionAndroid: String = "",
    val idUser: Int = 0,
    val reingreso: Boolean = false,
    val numTiendas: Int = 0,
    val defaultTiendaId: Int = 0,
    val defaultTiendaNombre: String = ""
)

data class LogPinV2ResponseDto(
    val code: Byte = 0,
    val messageResult: String = "",
    val accesoDirecto: Boolean = false,
    val idUsuario: Int = 0,
    val nombrePropietario: String = "",
    val esAdministrador: Boolean = false,
    val idTerminal: Int = 0,
    val idTienda: Int = 0,
    val nombreTienda: String = "",
    val esPrincipal: Boolean = false,
    val rutaApi: String = "",
    val tokenEnvio: String = "",
    val tokenP2: String = "",
    val serviceJson: String = "",
    val configEmpresa: ConfiguracionEmpresa? = null,
    val tiposAtencion: List<TipoAtencionDto> = emptyList(),
    val tiposDocumento: List<TipoDocumentoAppDto> = emptyList(),
    val tiposDocPago: List<TipoDocPagoAppDto> = emptyList(),
    val permisos: List<PermisoProcesoDto> = emptyList()
)

data class LogPinLegacyRequestDto(
    val idCompany: Int = 0,
    val pinUser: String = "",
    val imei: String = "",
    val marcaTerminal: String = "",
    val modeloTerminal: String = "",
    val versionAndroid: String = ""
)

data class LogPinLegacyResponseDto(
    val resultado: Byte = 0,
    val idUsuario: Int = 0,
    val nombrePropietario: String = "",
    val esAdministrador: Boolean = false,
    val idTienda: Int = 0,
    val nombreTienda: String = "",
    val esPrincipal: Boolean = false,
    val rutaApi: String = "",
    val tokenEnvio: String = "",
    val tokenP2: String = "",
    val configEmpresa: ConfiguracionEmpresa? = null,
    val permisos: List<PermisoProcesoDto> = emptyList()
)

data class RegistroEmpresaRequestDto(
    val nombreUsuario: String = "",
    val nombreTienda: String = "",
    val email: String = "",
    val contrasena: String = "",
    val telefono: String = "",
    val idSegmento: Int = 0,
    val cDireccion: String = "",
    val cNumRuc: String = ""
)

data class ResultRegisterUserDto(
    val code: Int = 0,
    val message: String = ""
)

data class ConfigTiendaAdminResponseDto(
    val respuesta: Byte = 0,
    val nombreTienda: String = "",
    val esPrincipal: Boolean = false,
    val rutaApi: String = "",
    val tokenEnvio: String = "",
    val tokenP2: String = "",
    val configEmpresa: ConfiguracionEmpresa? = null,
    val tiposAtencion: List<TipoAtencionDto> = emptyList()
)

data class VersionDto(
    val link: String = "",
    val name: String = "",
    val extend: String = "",
    val code: Int = 0
)

fun applyConfigEmpresaToConstantes(cfg: ConfiguracionEmpresa?) {
    if (cfg == null) return
    Constantes.IGV.valorIgv = java.math.BigDecimal.valueOf(cfg.valorIgv)
    Constantes.DivisaPorDefecto.idDivisaSunat = cfg.idDivisaSunat
    Constantes.DivisaPorDefecto.SimboloDivisa = cfg.simboloDivisa ?: ""
    Constantes.ConfigTienda.tieneAreaDespacho = cfg.tieneAreaDespacho
    Constantes.ConfigTienda.nombreConCategoria = cfg.nombreConCategoria
    Constantes.ConfigTienda.precioConIgv = cfg.precioConIgv
    Constantes.ConfigTienda.bUsa_Facturacion = cfg.bUsa_Facturacion
    Constantes.PieImpresion.pieNotaVenta = cfg.pieNotaVenta ?: ""
    Constantes.PieImpresion.pieFactura = cfg.pieFactura ?: ""
    Constantes.PieImpresion.pieBoleta = cfg.pieBoleta ?: ""
    Constantes.Tienda.ZonasAtencion = cfg.ZonasAtencion
    Constantes.ConfigTienda.idTipoZonaServicio = cfg.idTipoZonaServicio
    Constantes.Tienda.cTipoZonaServicio = cfg.cTipoZonaServicio ?: ""
    Constantes.ConfigTienda.visibleNumDocumento = cfg.visibleNumDocumento
    Constantes.ConfigTienda.visibleBusquedaAvanzadaCliente = cfg.visibleBusquedaAvanzadaCliente
    Constantes.ConfigTienda.ObtenerControlClientes = cfg.ObtenerControlClientes
    Constantes.ConfigTienda.pagoUnico = cfg.pagoUnico
    Constantes.ConfigTienda.usaPromocion = cfg.usaPromocion
    Constantes.ConfigTienda.bUsaTipoAtencion = cfg.bUsaTipoAtencion
    Constantes.ConfigTienda.CodeFacturacion = cfg.codeFacturacion ?: ""
    Constantes.ConfigTienda.CabeceraPieTicketAdicional = cfg.CabeceraPieTicketAdicional
    Constantes.ConfigTienda.ContenidoPieTicketAdicional = cfg.contenidoPieTicketAdicional ?: ""
    Constantes.ConfigTienda.bPieTicketAdicional = cfg.bPieTicketAdicional
    Constantes.ConfigTienda.LinkTicket = cfg.linkTicket
    Constantes.ConfigTienda.bCategoriaImpresion = cfg.bCategoriaImpresion
    Constantes.ConfigTienda.bVentaCredito = cfg.bVentaCredito
    Constantes.ConfigTienda.idDocumentoPagoDefecto = cfg.idDocumentoPagoDefecto
    Constantes.ConfigTienda.bUsaFechaEntrega = cfg.bUsaFechaEntrega
    Constantes.ConfigTienda.bImprimePagosPrecuenta = cfg.bImprimePagosPrecuenta
    Constantes.ConfigTienda.bImprimePrecuentaAutomatica = cfg.bImprimePrecuentaAutomatica
    Constantes.ConfigTienda.cMensajePrecuenta = cfg.cMensajePrecuenta
    Constantes.ConfigTienda.bCategoriaDefecto = cfg.bCategoriaDefecto
    Constantes.ConfigTienda.idCategoriaDefecto = cfg.idCategoriaDefecto
    Constantes.ConfigTienda.cLinkBaseWeb = cfg.cLinkBaseWeb
    Constantes.ConfigTienda.cLinkAddPedidoNuevo = cfg.cLinkAddPedidoNuevo
    Constantes.ConfigTienda.cLinkAddPedidoExistente = cfg.cLinkAddPedidoExistente
    Constantes.ConfigTienda.cLinkAddPedidoConsulta = cfg.cLinkAddPedidoConsulta
    Constantes.ConfigTienda.iTiempoLecturaPedido = cfg.iTiempoLecturaPedido
    Constantes.ConfigTienda.bUsaAdelantoPagoPedido = cfg.bUsaAdelantoPagoPedido
    Constantes.ConfigTienda.cTipoPantallaPedido =
        if (cfg.cTipoPantallaPedido.isNullOrBlank()) Constantes.TipoPantallaPedido.NORMAL else cfg.cTipoPantallaPedido!!.trim()
    Constantes.ConfigTienda.cConfiguracionPantallaPedido = cfg.cConfiguracionPantallaPedido
    Constantes.ConfigTienda.bVisibleBtnCambioPantalla = cfg.bVisibleBtnCambioPantalla
    Constantes.ConfigTienda.bUsaAforo = cfg.bUsaAforo
    Constantes.ConfigTienda.cCodigo_detraccion_default = cfg.cCodigo_detraccion_default
    Constantes.ConfigTienda.bUsaDetraccion = cfg.bUsaDetraccion
    Constantes.ConfigTienda.nMonto_minimo_uso_detraccion = cfg.nMonto_minimo_uso_detraccion.toFloat()
    Constantes.ConfigTienda.iTipoListaProductosPantallaPedido = cfg.iTipoListaProductosPantallaPedido
    Constantes.ConfigTienda.bUsaListaPrecios = cfg.bUsaListaPrecios
    Constantes.ConfigTienda.bMantenerVendedorEntreVentas = cfg.bMantenerVendedorEntreVentas
    Constantes.ConfigTienda.bSeleccionar_cliente_iniciar_pedido = cfg.bSeleccionar_cliente_iniciar_pedido
    Constantes.ConfigTienda.bCliente_usa_codigo_adicional1 = cfg.bCliente_usa_codigo_adicional1
    Constantes.ConfigTienda.bsolicitar_clave_anulacion = cfg.bsolicitar_clave_anulacion

    val ctrl1Todos = Control1Cliente().apply {
        idControl = 0
        descripcionControl = "Todos"
    }
    val ctrl2Todos = Control2Cliente().apply {
        idControl1Cliente = 0
        idControl2Cliente = 0
        descripcicionControl2Cliente = "Todos"
    }
    Constantes.ControlCliente.control1Clientes = arrayListOf(ctrl1Todos)
    Constantes.ControlCliente.control2Clientes = arrayListOf(ctrl2Todos)
}

fun applyTiposAtencionToConstantes(list: List<TipoAtencionDto>) {
    Constantes.TiposAtencion.lista = list.map {
        mTipoAtencion().apply {
            idTipoAtencion = it.idTipoAtencion
            descripcion = it.descripcion
        }
    }
}

interface ILoginRepository {

    @POST("api/Login/LoginEmpresaConnection")
    fun LoginEmpresaConnection(@Body credencial: CredencialUsuarioDto): Call<LogUserResultDto>

    @POST("api/Login/ValidarUsuarioConnection")
    fun ValidarUsuarioConnection(@Body credencial: CredencialUsuarioDto): Call<ValidarUsuarioResponseDto>

    @POST("api/Login/LogPinUserV2")
    fun LogPinUserV2(@Body req: LogPinV2RequestDto): Call<LogPinV2ResponseDto>

    @POST("api/Login/LoginPinLegacy")
    fun LoginPinLegacy(@Body req: LogPinLegacyRequestDto): Call<LogPinLegacyResponseDto>

    @GET("api/Login/ObtenerTiposTienda")
    fun ObtenerTiposTienda(): Call<List<mTipoTienda>>

    @POST("api/Login/RegistrarEmpresaV2")
    fun RegistrarEmpresaV2(@Body req: RegistroEmpresaRequestDto): Call<ResultRegisterUserDto>

    @POST("api/Login/RegistrarEmpresa")
    fun RegistrarEmpresa(@Body req: RegistroEmpresaRequestDto): Call<String>

    @GET("api/StartApp/VerificarPinReinicio")
    fun VerificarPinReinicio(@Query("pin") pin: String): Call<Int>

    @GET("api/StartApp/VerificarVersion")
    fun VerificarVersion(
        @Query("nameVersion") nameVersion: String,
        @Query("idVersion") idVersion: Int,
        @Query("idApp") idApp: String
    ): Call<Long>

    @GET("api/StartApp/ObtenerUrlDescarga")
    fun ObtenerUrlDescarga(@Query("packageName") packageName: String): Call<VersionDto>

    @GET("api/StartApp/GetHttpNewVersion")
    fun GetHttpNewVersion(
        @Query("packageName") packageName: String,
        @Query("versionName") versionName: String,
        @Query("versionCode") versionCode: Int
    ): Call<String>
}
