package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ILoginRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncSoporte {

    private val repo = Retrofit.Builder()
        .baseUrl(Constantes.BASECONN.BASE_URL_API)
        .client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ILoginRepository::class.java)

    var respuestaPin: RespuestaPin? = null

    interface RespuestaPin {
        fun PermitirReinicio()
        fun NoPermitirReinicio()
        fun ErrorProcedimient()
        fun ErrorConexion()
    }

    fun VerificarPinReinicio(pin: String) {
        GlobalScope.launch {
            val respuesta = try {
                repo.VerificarPinReinicio(pin).execute().body() ?: 99
            } catch (e: Exception) {
                e.printStackTrace()
                98
            }
            launch(Dispatchers.Main) {
                when (respuesta) {
                    Constantes.ResultadoPinReset.PermitirReinicio -> respuestaPin?.PermitirReinicio()
                    Constantes.ResultadoPinReset.NoReinicio -> respuestaPin?.NoPermitirReinicio()
                    Constantes.ResultadoPinReset.errorConexion -> respuestaPin?.ErrorProcedimient()
                    Constantes.ResultadoPinReset.errorVerificar -> respuestaPin?.ErrorConexion()
                }
            }
        }
    }
}