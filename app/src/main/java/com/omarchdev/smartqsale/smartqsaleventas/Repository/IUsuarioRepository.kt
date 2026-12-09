package com.omarchdev.smartqsale.smartqsaleventas.Repository

import com.omarchdev.smartqsale.smartqsaleventas.Model.ActualizarRolProcesoRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.GuardarCambiosRolProcesoRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProcesoRol
import com.omarchdev.smartqsale.smartqsaleventas.Model.mRol
import com.omarchdev.smartqsale.smartqsaleventas.Model.mUsuario
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface IUsuarioRepository {

    @GET("api/Usuario/ObtenerUsuariosRegistrados")
    fun ObtenerUsuariosRegistrados(
        @Query("idCompany") idCompany: Int,
        @Query("idTienda") idTienda: Int
    ): Call<List<mUsuario>>

    @GET("api/Usuario/ObtenerUsuarioPorId")
    fun ObtenerUsuarioPorId(
        @Query("idCompany") idCompany: Int,
        @Query("idTienda") idTienda: Int,
        @Query("idUsuario") idUsuario: Int
    ): Call<mUsuario>

    @POST("api/Usuario/EditarUsuarioRegistrado")
    fun EditarUsuarioRegistrado(@Body solicitudEnvio: SolicitudEnvio<mUsuario>): Call<Byte>

    @POST("api/Usuario/EliminarUsuario")
    fun EliminarUsuario(@Body solicitudEnvio: SolicitudEnvio<Int>): Call<Byte>

    @GET("api/Usuario/ObtenerUsuariosRegistradosFiltro")
    fun ObtenerUsuariosRegistradosFiltro(
        @Query("idCompany") idCompany: Int,
        @Query("idTienda") idTienda: Int
    ): Call<List<mUsuario>>

    @GET("api/Usuario/ObtenerRoles")
    fun ObtenerRoles(): Call<List<mRol>>

    @GET("api/Usuario/ObtenerProcesosRol")
    fun ObtenerProcesosRol(
        @Query("idCompany") idCompany: Int,
        @Query("idRol") idRol: Int
    ): Call<List<mProcesoRol>>

    @POST("api/Usuario/ActualizarRolProceso")
    fun ActualizarRolProceso(@Body req: ActualizarRolProcesoRequest): Call<Boolean>

    @POST("api/Usuario/GuardarCambiosRolProceso")
    fun GuardarCambiosRolProceso(@Body sol: SolicitudEnvio<GuardarCambiosRolProcesoRequest>): Call<Byte>

    @POST("api/Usuario/IngresarNuevoUsuario")
    fun IngresarNuevoUsuario(@Body sol: SolicitudEnvio<NuevoUsuarioRequestDto>): Call<RetornoUsuarioDto>
}

data class NuevoUsuarioRequestDto(
    val nombreUsuario: String = "",
    val contrasena: String = "",
    val idRol: Int = 0,
    val idTienda: Int = 0
)

data class RetornoUsuarioDto(
    val numeroUsuario: Int = 0,
    val respuesta: Byte = 0
)
