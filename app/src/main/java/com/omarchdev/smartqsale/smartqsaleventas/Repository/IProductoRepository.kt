package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.*
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.math.BigDecimal

interface IProductoRepository {

    @GET("api/producto/GetProductosVentaPedido")
    fun GetProductosVenta(
        @Query("tipoConsulta") tipoMov: String,
        @Query("codeCia") nombreCia: String,
        @Query("tipoBusqueda") tipoBusqueda: Int,
        @Query("idCategoria") idCategoria: Int,
        @Query("descripcion") descripcion: String
    ): Call<List<mProduct>>



    @GET("api/producto/GenerarCodigoNumericoProducto")
    fun GenerarCodigoNumericoProducto(
        @Query("tipoConsulta") tipoMov: String,
        @Query("codeCia") nombreCia: String
    ): Call<ResponseCodProducto>






    @GET("api/producto/GetProductosConfig")
    fun GetProductosConfig(
        @Query("codeCia") codeCia: String, @Query("tipoConsulta") codeTipo: String,
        @Query("param") param: String
    ): Call<List<mProduct>>

    @GET("api/producto/ObtenerPreciosAdiccionales")
    fun ObtenerPreciosAdiccionales(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String,
        @Query("idProducto") idProducto: Int
    ): Call<List<AdditionalPriceProduct>>


    @GET("api/producto/BuscarProductoCodigoBarra")
    fun BuscarProductoCodigoBarra(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String,
        @Query("codigoBarra") codigoBarra: String,
        @Query("idCabeceraPedido") idCabeceraPedido: Int,
        @Query("idTerminal") idTerminal: Int,
        @Query("idUsuario") idUsuario: Int
    ): Call<ProductoEnVenta>

    @POST("api/producto/AgregarComboRapidoDetallePedido")
    fun AgregarComboRapidoDetallePedido(@Body sol: SolicitudEnvio<ComboRapidoSol>): Call<RespuestaProductoVenta>


    @GET("api/producto/ObtenerPackProductos")
    fun GetContenidoPack(  @Query("tipoConsulta") tipoMov: String,
                           @Query("codeCia") nombreCia: String,
                           @Query("idProducto")idProducto:Int):Call<ResultPack>

    @POST("api/producto/AgregaComboPedido")
    fun GuardarPackDetallePedido(@Body sol: SolicitudEnvio<PackElemento>):Call<PackElemento>



    @GET("api/producto/CantidadMaximaPedidoWeb")
    fun CantidadMaximaPedidoWeb(
        @Query("ciaCode") codeCia: String,
        @Query("tipoConsulta") codeTipo: String
    ): Call<BigDecimal>

    /*
    *    [HttpGet("[action]")]
   public IActionResult GetPreciosListaProducto(string codeCia, string tipoConsulta, int idProduct) {

    * */
    @GET("api/producto/GetPreciosListaProducto")
    fun GetPreciosListaProducto(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProduct") idProduct: Int,
    ): Call<List<ListaPrecioVenta>>

    @GET("api/producto/ObtenerProductosVentasMonto")
    fun ObtenerProductosVentasMonto(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("fechaInicio") fechaInicio: String,
        @Query("fechaFinal") fechaFinal: String
    ): Call<List<mProduct>>

    @GET("api/producto/ObtenerProductosVentasCantidad")
    fun ObtenerProductosVentasCantidad(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("fechaInicio") fechaInicio: String,
        @Query("fechaFinal") fechaFinal: String
    ): Call<List<mProduct>>

    @GET("api/producto/GetVisibilidadEnTiendasProducto")
    fun GetVisibilidadEnTiendasProducto(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProduct") idProduct: Int
    ): Call<ProductVisibilidadEnTiendas>

    @POST("api/producto/ActualizarVisibilidadProductoTienda")
    fun ActualizarVisibilidadProductoTienda(
        @Body sol: SolicitudEnvio<ActualizarVisibilidadProductoTiendaRequest>
    ): Call<ResultProcces>

    @GET("api/producto/VerificarExistenciaNombreArticulo")
    fun VerificarExistenciaNombreArticulo(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProducto") idProducto: Int,
        @Query("nombreProducto") nombreProducto: String
    ): Call<ResultProcesoVerificarNombre>

    @GET("api/producto/GetProductsConTiempo")
    fun GetProductsConTiempo(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String
    ): Call<List<mProduct>>

    @GET("api/producto/ObtenerProductoVentaPorId")
    fun ObtenerProductoVentaPorId(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProducto") idProducto: Int,
        @Query("conImagen") conImagen: Boolean
    ): Call<mProduct>

    @POST("api/producto/EliminarProducto")
    fun EliminarProducto(@Body sol: SolicitudEnvio<Int>): Call<Byte>

    @GET("api/producto/VerificarCodigoProducto")
    fun VerificarCodigoProducto(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codigo") codigo: String
    ): Call<Byte>

    @POST("api/producto/GuardarNuevoProducto")
    fun GuardarNuevoProducto(@Body sol: SolicitudEnvio<ProductCrudDto>): Call<ResultProcces>

    @POST("api/producto/ActualizarProducto")
    fun ActualizarProducto(@Body sol: SolicitudEnvio<ActualizarProductoRequestDto>): Call<Byte>

    @GET("api/producto/ObtenerProductoId")
    fun ObtenerProductoId(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProduct") idProduct: Int
    ): Call<ProductCrudDto>

    @GET("api/producto/ObtenerProductosConfigAvanzada")
    fun ObtenerProductosConfigAvanzada(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("descripcion") descripcion: String,
        @Query("metodo") metodo: Int
    ): Call<List<ProductCrudDto>>

    @GET("api/producto/ObtenerProductosConfiguracion")
    fun ObtenerProductosConfiguracion(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idCategoria") idCategoria: Int,
        @Query("parametroBusqueda") parametroBusqueda: String,
        @Query("metodoBusqueda") metodoBusqueda: Int
    ): Call<List<ProductCrudDto>>

    @GET("api/producto/BusquedaProductoConfigPack")
    fun BusquedaProductoConfigPack(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idCategoria") idCategoria: Int,
        @Query("parametro") parametro: String
    ): Call<List<ProductCrudDto>>

    @GET("api/producto/GetProductosPack")
    fun GetProductosPack(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<List<ConfigPackDto>>

    @POST("api/producto/IngresarProductoPack")
    fun IngresarProductoPack(@Body sol: SolicitudEnvio<ConfigPackDto>): Call<ProductCrudDto>

    @POST("api/producto/EliminarProductoPack")
    fun EliminarProductoPack(@Body sol: SolicitudEnvio<ConfigPackDto>): Call<Byte>

    @GET("api/producto/GetTipoModificadoresPack")
    fun GetTipoModificadoresPack(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String
    ): Call<List<TipoModificadorPack>>

    @GET("api/producto/ConfigProduct")
    fun ConfigProduct(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<ProductCrudDto>

    @POST("api/producto/ActualizarEstadoVentaRapida")
    fun ActualizarEstadoVentaRapida(@Body sol: SolicitudEnvio<ActualizarEstadoVentaRapidaRequestDto>): Call<Byte>

    @POST("api/producto/GuardarPrecioCategoria")
    fun GuardarPrecioCategoria(@Body sol: SolicitudEnvio<GuardarPrecioCategoriaRequestDto>): Call<Int>

    @GET("api/producto/ProductosEnAlmacenSeleccionado")
    fun ProductosEnAlmacenSeleccionado(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idAlmacenOrigen") idAlmacenOrigen: Int,
        @Query("descripcion") descripcion: String
    ): Call<List<ProductCrudDto>>

    @GET("api/producto/ProductosParaCompra")
    fun ProductosParaCompra(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("descripcion") descripcion: String
    ): Call<List<ProductCrudDto>>

    @GET("api/producto/ObtenerDatosCompraProducto")
    fun ObtenerDatosCompraProducto(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<DatosCompraProductoResponseDto>

}

data class ProductCrudDto(
    val idProduct: Int = 0,
    val cKey: String = "",
    val codigoBarra: String = "",
    val cProductName: String = "",
    val stockDisponible: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val stockReserva: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val dQuantity: Float = 0f,
    val cantidadReserva: Float = 0f,
    val precioVenta: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val precioCompra: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val cAdditionalInformation: String = "",
    val observacionProducto: String = "",
    val estadoActivo: String = "A",
    val estadoVisible: String = "V",
    val esFavorito: Boolean = false,
    val controlStock: Boolean = false,
    val controlPeso: Boolean = false,
    val idCategoria: Int = 0,
    val bImageBase64: String? = null,
    val tipoRepresentacionImagen: Byte = 0,
    val codigoColor: String = "",
    val codigoForma: String = "",
    val idProductImage: Int = 0,
    val estadoVariante: Boolean = false,
    val tipoPack: Boolean = false,
    val estadoModificador: Boolean = false,
    val unidadMedida: String = "",
    val multiplePVenta: Boolean = false,
    val idSubCategoria: Int = 0,
    val idUnidadMedida: Int = 0,
    val idAreaProduccion: Int = 0,
    val pVentaLibre: Boolean = false,
    val bControlTiempo: Boolean = false,
    val bSeModificoImagen: Boolean = false,
    val bVisibleWeb: Boolean = false,
    val comboSimple: Boolean = false,
    val dCantidadMaximaPedido: java.math.BigDecimal = java.math.BigDecimal.TEN,
    val descripcionCategoria: String = "",
    val descripcionSubCategoria: String = "",
    val priceProductList: List<AdditionalPriceProduct> = emptyList()
)

data class ActualizarProductoRequestDto(
    val product: ProductCrudDto = ProductCrudDto(),
    val estadoConfigVaria: Boolean = false
)

data class ActualizarEstadoVentaRapidaRequestDto(
    val idProducto: Int = 0,
    val estado: Boolean = false
)

data class ConfigPackDto(
    val idPack: Int = 0,
    val idItem: Int = 0,
    val numItem: Int = 0,
    val idTipo: Int = 0,
    val cDescripcion: String = "",
    val codigoProducto: String = "",
    val precio: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val cantidad: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val metodoGuardado: Byte = 0,
    val montoModifica: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val idTipoModifica: Int = 0
)

data class CategoriaPackPrecioItemDto(
    val idCategoriaPack: Int = 0,
    val idCategoria: Int = 0,
    val precio: java.math.BigDecimal = java.math.BigDecimal.ZERO
)

data class GuardarPrecioCategoriaRequestDto(
    val idPack: Int = 0,
    val list: List<CategoriaPackPrecioItemDto> = emptyList()
)

data class AlmacenProductoDto(
    val idAlmacen: Int = 0,
    val descripcionAlmacen: String = "",
    val esTienda: Boolean = false,
    val cantidad: Float = 0f,
    val idTiendaUbicacion: Int = 0
)

data class DatosCompraProductoResponseDto(
    val precioCompra: java.math.BigDecimal = java.math.BigDecimal.ZERO,
    val almacenes: List<AlmacenProductoDto> = emptyList()
)