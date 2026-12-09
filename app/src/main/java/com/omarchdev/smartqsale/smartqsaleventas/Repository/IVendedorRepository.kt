package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mVendedor
import com.omarchdev.smartqsale.smartqsaleventas.Model.mVendedorProducto
import com.omarchdev.smartqsale.smartqsaleventas.Model.mVentasVendedor
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface IVendedorRepository {

    @GET("api/vendedor/GetVendedores")
    fun GetVendedores(@Query("codecia")codeCia:String,
                      @Query("tipoconsulta")tipoConsulta:String,
                      @Query("param")param:String): Call<List<mVendedor>>

    @GET("api/Vendedor/GetVendedoresTienda")
    fun GetVendedoresTienda(
        @Query("codecia") codeCia: String,
        @Query("tipoconsulta") tipoConsulta: String,
        @Query("idTienda") idTienda: Int
    ): Call<List<mVendedor>>

    @GET("api/Vendedor/ObtenerVendedorPorId")
    fun ObtenerVendedorPorId(
        @Header("idVendedor") idVendedor: Int,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codeCia") codeCia: String
    ): Call<mVendedor>

    @POST("api/Vendedor/RegistroVendedor")
    fun RegistroVendedor(@Body solicitudEnvio: SolicitudEnvio<mVendedor>): Call<Byte>

    @POST("api/Vendedor/EliminarVendedor")
    fun EliminarVendedor(@Body solicitudEnvio: SolicitudEnvio<Int>): Call<Byte>

    @GET("api/Vendedor/GetReporteVendedorVentaAcumulado")
    fun GetReporteVendedorVentaAcumulado(
        @Query("idVendedor") idVendedor: Int,
        @Query("desde") desde: String,
        @Query("hasta") hasta: String,
        @Query("idTienda") idTienda: Int,
        @Query("codecia") codeCia: String,
        @Query("tipoconsulta") tipoConsulta: String
    ): Call<List<mVendedorProducto>>

    @GET("api/Vendedor/GetReporteVendedorVentaTodasTiendasAcumulado")
    fun GetReporteVendedorVentaTodasTiendasAcumulado(
        @Query("desde") desde: String,
        @Query("hasta") hasta: String,
        @Query("codecia") codeCia: String,
        @Query("tipoconsulta") tipoConsulta: String
    ): Call<List<mVendedorProducto>>

    @GET("api/Vendedor/GetReporteDetalleTodasTiendas")
    fun GetReporteDetalleTodasTiendas(
        @Query("desde") desde: String,
        @Query("hasta") hasta: String,
        @Query("codecia") codeCia: String,
        @Query("tipoconsulta") tipoConsulta: String
    ): Call<List<mVendedorProducto>>

    @GET("api/Vendedor/GetReporteVendedorVenta")
    fun GetReporteVendedorVenta(
        @Query("idVendedor") idVendedor: Int,
        @Query("desde") desde: String,
        @Query("hasta") hasta: String,
        @Query("idTienda") idTienda: Int,
        @Query("codecia") codeCia: String,
        @Query("tipoconsulta") tipoConsulta: String
    ): Call<List<mVendedorProducto>>

    @GET("api/Vendedor/ObtenerVentasPorVendedor")
    fun ObtenerVentasPorVendedor(
        @Query("idVendedor") idVendedor: Int,
        @Query("desde") desde: String,
        @Query("hasta") hasta: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codeCia") codeCia: String
    ): Call<List<mVentasVendedor>>

    @GET("api/Vendedor/ObtenerVentasPorCierre")
    fun ObtenerVentasPorCierre(
        @Query("idCierre") idCierre: Int,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codeCia") codeCia: String
    ): Call<List<mVentasVendedor>>

    @GET("api/Vendedor/ObtenerAcumuladoVentasCierre")
    fun ObtenerAcumuladoVentasCierre(
        @Query("idCierre") idCierre: Int,
        @Query("idVendedor") idVendedor: Int,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codeCia") codeCia: String
    ): Call<List<mVendedorProducto>>

    @GET("api/Vendedor/ObtenerDetalleVentasCierre")
    fun ObtenerDetalleVentasCierre(
        @Query("idCierre") idCierre: Int,
        @Query("idVendedor") idVendedor: Int,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("codeCia") codeCia: String
    ): Call<List<mVendedorProducto>>
}