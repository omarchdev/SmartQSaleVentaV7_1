package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Interface.ListenerResultadosGeneric
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoDocumento
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICompanyRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncTiposDocumento(){

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iCompanyRepository = retro.create(ICompanyRepository::class.java)
    var listenerBusquedaTipoDoc:ListenerResultadosGeneric<ArrayList<mTipoDocumento>>?=null
    fun obtenerTiposDocumento(){
            GlobalScope.launch  {
            val lista: MutableList<mTipoDocumento>? = try {
                iCompanyRepository.ObtenerTiposDocumentoIdentificacion(codeCia, TIPO_CONSULTA).execute().body()?.toMutableList()
            } catch (e: Exception) {
                null
            }
           launch(Dispatchers.Main){
                if(lista!=null) {
                    listenerBusquedaTipoDoc?.ObtenerResultadosBusqueda(ArrayList(lista))
                }else{
                    listenerBusquedaTipoDoc?.ErrorBusqueda()
                }
            }
        }
    }

}