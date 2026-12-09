package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.AdditionalPriceProduct
import com.omarchdev.smartqsale.smartqsaleventas.Model.RespuestaExisVariante
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.VarianteBase
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProduct
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.math.BigDecimal

data class CambiarEstadoVarianteRequestDto(
    val idProduct: Int = 0,
    val estadoVariante: Boolean = false
)

data class GuardarValorVarianteRequestDto(
    val idProduct: Int = 0,
    val idItem: Int = 0,
    val valor: String = ""
)

data class ValorOpcionVarianteDto(
    val idValor: Int = 0,
    val descripcion: String = "",
    val iNumItem: Int = 0,
    val numItemPadre: Int = 0,
    val idOpcionVariante: Int = 0,
    val idProducto: Int = 0
)

data class OpcionVarianteRequestDto(
    val idOpcionVariante: Int = 0,
    val idProduct: Int = 0,
    val descripcion: String = "",
    val iNumIntem: Int = 0,
    val valores: String = "",
    val listValores: List<ValorOpcionVarianteDto> = emptyList()
)

data class VarianteDto(
    val idVariante: Int = 0,
    val codigoVariante: String = "",
    val stockProducto: Float = 0f,
    val precioCompra: BigDecimal = BigDecimal.ZERO,
    val precioVenta: BigDecimal = BigDecimal.ZERO,
    val nombreVariante: String = "",
    val estadoEliminado: String = "",
    val codigoBarra: String = "",
    val lista: List<AdditionalPriceProduct> = emptyList(),
    val pVMultiple: Boolean = false
)

data class ConfiguracionVarianteResponseDto(
    val idProduct: Int = 0,
    val estadoVariante: Boolean = false,
    val numVariantes: Int = 0,
    val opcionVarianteList: List<OpcionVarianteRequestDto> = emptyList(),
    val varianteList: List<VarianteDto> = emptyList()
)

interface IVarianteRepo {
    @GET("api/Variantes/GetVariantesBase")
    fun GetVariantesBase(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<VarianteBase>

    @GET("api/Variantes/ObtenerCantidadDisponibleVariante")
    fun ObtenerCantidadDisponibleVariante(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") tipoConsulta: String,
        @Query("idProducto") idProducto: Int,
        @Query("descripcion1") descripcion1: String,
        @Query("descripcion2") descripcion2: String,
        @Query("descripcion3") descripcion3: String
    ): Call<mProduct>

    @GET("api/Variantes/VerificarExistenciaVariante")
    fun VerificarExistenciaVariante(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<RespuestaExisVariante>

    @POST("api/Variantes/CambiarEstadoVariante")
    fun CambiarEstadoVariante(
        @Body sol: SolicitudEnvio<CambiarEstadoVarianteRequestDto>
    ): Call<Byte>

    @POST("api/Variantes/GuardarValorVariante")
    fun GuardarValorVariante(
        @Body sol: SolicitudEnvio<GuardarValorVarianteRequestDto>
    ): Call<Int>

    @POST("api/Variantes/GenerarVariantes")
    fun GenerarVariantes(
        @Body sol: SolicitudEnvio<Int>
    ): Call<List<VarianteDto>>

    @GET("api/Variantes/ObtenerConfiguracionVariante")
    fun ObtenerConfiguracionVariante(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<ConfiguracionVarianteResponseDto>

    @POST("api/Variantes/EliminarVariante")
    fun EliminarVariante(
        @Body sol: SolicitudEnvio<Int>
    ): Call<Byte>

    @POST("api/Variantes/GuardarValoresOpciones")
    fun GuardarValoresOpciones(
        @Body sol: SolicitudEnvio<OpcionVarianteRequestDto>
    ): Call<OpcionVarianteRequestDto>

    @POST("api/Variantes/EliminarOpcion")
    fun EliminarOpcion(
        @Body sol: SolicitudEnvio<OpcionVarianteRequestDto>
    ): Call<Byte>

    @POST("api/Variantes/GuardarOpcionProductoVariante")
    fun GuardarOpcionProductoVariante(
        @Body sol: SolicitudEnvio<OpcionVarianteRequestDto>
    ): Call<OpcionVarianteRequestDto>

    @GET("api/Variantes/GetVariantesProducto")
    fun GetVariantesProducto(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") tipoConsulta: String,
        @Query("idProducto") idProducto: Int
    ): Call<List<VarianteDto>>

    @POST("api/Variantes/ActualizarVariantePorId")
    fun ActualizarVariantePorId(
        @Body sol: SolicitudEnvio<VarianteDto>
    ): Call<Byte>
}
