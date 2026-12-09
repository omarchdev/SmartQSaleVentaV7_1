package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.DetalleModificador
import com.omarchdev.smartqsale.smartqsaleventas.Model.Modificador
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.math.BigDecimal

data class ProductoModificadorConfigDto(
    val tipo: Int = 0,
    val idPri: Int = 0,
    val idSec: Int = 0,
    val descripcion: String = "",
    val estado: Boolean = false
)

data class ModificadorProductoRequestDto(
    val idProducto: Int = 0,
    val idModificador: Int = 0,
    val idModificadorProducto: Int = 0,
    val estado: Boolean = false,
    val descripcion: String = ""
)

data class DetalleModificadorEditRequestDto(
    val idModificador: Int = 0,
    val idDetalleModificador: Int = 0,
    val descripcionModificador: String = "",
    val monto: BigDecimal = BigDecimal.ZERO,
    val factorModificador: Int = 1
)

interface IModificadorRepository {

    @GET("api/Modificador/ObtenerModificadoresProductoVenta")
    fun ObtenerModificadoresProductoVenta(
        @Query("codeCia") codeCia: String,
        @Query("tipoBusqueda") tipoConsulta: String,
        @Query("idproducto") idProducto: Int
    ): Call<List<Modificador>>

    @POST("api/Modificador/InsertarModificador")
    fun InsertarModificador(
        @Body sol: SolicitudEnvio<String>
    ): Call<Modificador>

    @POST("api/Modificador/GuardarDetalleModificador")
    fun GuardarDetalleModificador(
        @Body sol: SolicitudEnvio<DetalleModificador>
    ): Call<DetalleModificador>

    @GET("api/Modificador/ObtenerConfigModificadorProducto")
    fun ObtenerConfigModificadorProducto(
        @Query("codeCia") codeCia: String,
        @Query("tipoBusqueda") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<List<ProductoModificadorConfigDto>>

    @POST("api/Modificador/AgregarModificadorProducto")
    fun AgregarModificadorProducto(
        @Body sol: SolicitudEnvio<ModificadorProductoRequestDto>
    ): Call<Modificador>

    @POST("api/Modificador/EliminarModificadorProducto")
    fun EliminarModificadorProducto(
        @Body sol: SolicitudEnvio<ModificadorProductoRequestDto>
    ): Call<Byte>

    @POST("api/Modificador/ActualizarEstadoModificadorProducto")
    fun ActualizarEstadoModificadorProducto(
        @Body sol: SolicitudEnvio<ModificadorProductoRequestDto>
    ): Call<Byte>

    @GET("api/Modificador/BuscarModificadores")
    fun BuscarModificadores(
        @Query("codeCia") codeCia: String,
        @Query("tipoBusqueda") tipoConsulta: String,
        @Query("parametro") parametro: String
    ): Call<List<Modificador>>

    @GET("api/Modificador/ObtenerModificadoresCompany")
    fun ObtenerModificadoresCompany(
        @Query("codeCia") codeCia: String,
        @Query("tipoBusqueda") tipoConsulta: String
    ): Call<List<Modificador>>

    @POST("api/Modificador/EliminarModificador")
    fun EliminarModificador(
        @Body sol: SolicitudEnvio<Int>
    ): Call<Modificador>

    @POST("api/Modificador/EditarModificador")
    fun EditarModificador(
        @Body sol: SolicitudEnvio<ModificadorProductoRequestDto>
    ): Call<Modificador>

    @POST("api/Modificador/EliminarDetalleModificador")
    fun EliminarDetalleModificador(
        @Body sol: SolicitudEnvio<DetalleModificadorEditRequestDto>
    ): Call<DetalleModificador>

    @POST("api/Modificador/EditarDetalleModificador")
    fun EditarDetalleModificador(
        @Body sol: SolicitudEnvio<DetalleModificadorEditRequestDto>
    ): Call<DetalleModificador>

}