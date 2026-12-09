package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.*
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ICompanyRepository {

    /*
      [HttpGet("[action]")]
        public IActionResult GetConfiguracionEmpresa(string codeCia, string codeTipo)
  */
    @GET("api/Compania/GetConfiguracionEmpresa")
    fun GetConfiguracionEmpresa(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<ConfiguracionEmpresa>

    @POST("api/Compania/GuardarConfigDiaSemana")
    fun GuardarConfigDiaSemana(@Body sol: SolicitudEnvio<ConfigDiaSemana>): Call<ResultProcces>

    @GET("api/Compania/GetSemanaConfig")
    fun GetSemanaConfig(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<List<DiaSemanaConfig>>

    @GET("api/Compania/GetConfiguracionWhatsappWeb")
    fun GetConfiguracionWhatsappWeb(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<ConfigWhatsappTienda>

    @POST("api/Compania/GuardarConfiguracionCelularWeb")
    fun GuardarConfiguracionCelularWeb(@Body sol: SolicitudEnvio<ConfigWhatsappTienda>): Call<ResultProcces>

    @GET("api/Compania/GetIntervaloEntrega")
    fun GetIntervaloEntrega(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<List<TimeHour>>

    @POST("api/Compania/GuardarHorasIntervaloEntrega")
    fun GuardarHorasIntervaloEntrega(
        @Body sol: SolicitudEnvio<IntervaloHorasEntrega>
    ): Call<ResultProcces>

    @GET("api/Compania/GetCodeWeb")
    fun GetCodeWeb(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<ResultProcces>

    @POST("api/Compania/GuardarUrlCompanyTienda")
    fun GuardarUrlCompanyTienda(
        @Body sol: SolicitudEnvio<String>
    ): Call<ResultProcces>

    @GET("api/Compania/GetLogoCompany")
    fun GetLogoCompany(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<ResultProcces>

    @POST("api/Compania/UpdateLogoCompany")
    fun UpdateLogoCompany(
        @Body sol: SolicitudEnvio<String>
    ): Call<ResultProcces>

    @GET("api/StartApp/GetNumeroSoporte")
    fun GetNumeroSoporte(): Call<mNumServicioConsulta>

    @GET("api/Compania/ObtenerTiposDocumentoIdentificacion")
    fun ObtenerTiposDocumentoIdentificacion(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<List<mTipoDocumento>>

    @GET("api/Tienda/ObtenerTiendaId")
    fun ObtenerTiendaId(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String,
        @Query("idTienda") idTienda: Int
    ): Call<mTienda>

    @POST("api/Tienda/GuardarTienda")
    fun GuardarTienda(@Body sol: SolicitudEnvio<mTienda>): Call<mTienda>

    @PUT("api/Tienda/ActualizarTienda")
    fun ActualizarTienda(@Body sol: SolicitudEnvio<mTienda>): Call<mTienda>

    @GET("api/Tienda/ObtenerConfigTiendaAdmin1")
    fun ObtenerConfigTiendaAdmin1(
        @Query("codeCia") codeCia: String,
        @Query("codeTipo") codeTipo: String
    ): Call<ConfigTiendaAdminResponseDto>

}