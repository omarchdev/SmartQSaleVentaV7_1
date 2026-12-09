package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.mVendedor
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IVendedorRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncVendedor{

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iVendedorRepository = retro.create(IVendedorRepository::class.java)
    var listenerVendedores: AsyncVendedores.ListenerVendedores? = null

    fun ObtenerVendedoresTienda(idTienda:Int){

         GlobalScope.launch  {

            val lista: List<mVendedor>? = try {
                iVendedorRepository.GetVendedoresTienda(codeCia, TIPO_CONSULTA, idTienda).execute().body()
            } catch (e: Exception) {
                null
            }
           launch(Dispatchers.Main){

                if(lista!=null){
                    listenerVendedores?.ObtenerVendedores(lista)
                }else{
                    listenerVendedores?.ErrorObtener()
                }

            }

        }

    }

}
