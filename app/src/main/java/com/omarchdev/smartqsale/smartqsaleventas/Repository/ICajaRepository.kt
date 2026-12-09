package com.omarchdev.smartqsale.smartqsaleventas.Repository
import com.omarchdev.smartqsale.smartqsaleventas.Model.AgregarIngresoRetiroRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.RetornoApertura
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mMedioPago
import com.omarchdev.smartqsale.smartqsaleventas.Model.mMotivo_Ingreso_Retiro
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.math.BigDecimal

interface ICajaRepository {


    @POST("api/caja/AperturarCaja")
    fun AperturarCaja(@Body solicitudEnvio: SolicitudEnvio<BigDecimal>): Call<RetornoApertura>



    @POST("api/caja/AperturarCajaV2")
    fun AperturarCajaV2(@Body solicitudEnvio: SolicitudEnvio<BigDecimal>): Call<RetornoApertura>

    @POST("api/Caja/AgregarIngresoRetiro")
    fun AgregarIngresoRetiro(@Body solicitudEnvio: SolicitudEnvio<AgregarIngresoRetiroRequest>): Call<Byte>

    @GET("api/Caja/GetMedioPagoEfectivo")
    fun GetMedioPagoEfectivo(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String
    ): Call<List<mMedioPago>>

    @GET("api/Caja/GetMotivoIngresoRetiro")
    fun GetMotivoIngresoRetiro(
        @Query("codeCia") codeCia: String,
        @Query("tipoConsulta") tipoConsulta: String,
        @Query("tipo") tipo: String
    ): Call<List<mMotivo_Ingreso_Retiro>>

}