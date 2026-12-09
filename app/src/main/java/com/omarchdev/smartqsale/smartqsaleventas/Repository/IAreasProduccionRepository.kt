package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mAreaProduccion
import com.omarchdev.smartqsale.smartqsaleventas.Model.mImpresora
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface IAreasProduccionRepository {


    @GET("api/AreaProduccion/GetAreasProduccion")
    fun GetAreasProduccion(@Query("TipoMovimientoPedido") tipoMov: String,
                              @Query("nombreCia") nombreCia: String): Call<List<mAreaProduccion>>

    @GET("api/AreaProduccion/GetAreaPorId")
    fun GetAreaPorId(
        @Query("nombreCia") nombreCia: String,
        @Query("tipoMovimientoPedido") tipoMov: String,
        @Query("idArea") idArea: Int
    ): Call<mAreaProduccion>

    @POST("api/AreaProduccion/GuardarAreaProduccion")
    fun GuardarAreaProduccion(@Body sol: SolicitudEnvio<mAreaProduccion>): Call<Byte>

    @PUT("api/AreaProduccion/EditarAreaProduccion")
    fun EditarAreaProduccion(@Body sol: SolicitudEnvio<mAreaProduccion>): Call<Byte>

    @DELETE("api/AreaProduccion/EliminarAreaProduccion")
    fun EliminarAreaProduccion(
        @Query("nombreCia") nombreCia: String,
        @Query("tipoMovimientoPedido") tipoMov: String,
        @Query("idArea") idArea: Int,
        @Query("idTerminal") idTerminal: Int,
        @Query("idUsuario") idUsuario: Int
    ): Call<Byte>

    @GET("api/AreaProduccion/ObtenerImpresoras")
    fun ObtenerImpresoras(
        @Query("nombreCia") nombreCia: String,
        @Query("tipoMovimientoPedido") tipoMov: String
    ): Call<List<mImpresora>>

    @GET("api/AreaProduccion/ObtenerImpresora")
    fun ObtenerImpresora(
        @Query("nombreCia") nombreCia: String,
        @Query("tipoMovimientoPedido") tipoMov: String,
        @Query("idImpresora") idImpresora: Int
    ): Call<mImpresora>

    @POST("api/AreaProduccion/GuardarNuevaImpresora")
    fun GuardarNuevaImpresora(@Body sol: SolicitudEnvio<mImpresora>): Call<Byte>

    @PUT("api/AreaProduccion/EditarImpresora")
    fun EditarImpresora(@Body sol: SolicitudEnvio<mImpresora>): Call<Byte>

    @DELETE("api/AreaProduccion/EliminarImpresora")
    fun EliminarImpresora(
        @Query("nombreCia") nombreCia: String,
        @Query("tipoMovimientoPedido") tipoMov: String,
        @Query("idImpresora") idImpresora: Int
    ): Call<Byte>

}