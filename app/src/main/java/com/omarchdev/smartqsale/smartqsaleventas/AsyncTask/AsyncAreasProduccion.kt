package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import android.content.Context
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorProcesoCargar
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mAreaProduccion
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IAreasProduccionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncAreasProduccion{

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iAreasProduccionRepository = retro.create(IAreasProduccionRepository::class.java)

    var listenerAreasProduccion:ListenerAreasProduccion?=null
    var listenerObtenerAreaProduccion:ListenerObtenerAreaProduccion?=null
    var listenerGuardarAreaProduccion:ListenerGuardarAreaProduccion?=null
    var listenerEliminarArea:ListenerEliminarArea?=null
    var context: Context?=null

    interface ListenerObtenerAreaProduccion{
        fun ResultadoObtenerArea(area:mAreaProduccion)
        fun ErrorConsultaArea()
    }
    interface ListenerAreasProduccion{
        fun ResultadosBusquedaArea(result:MutableList<mAreaProduccion>)
        fun ErrorConsultaAreas()
    }

    interface ListenerGuardarAreaProduccion{
        fun GuardarExito()
        fun ErrorGuardar()
    }

    interface ListenerEliminarArea{
        fun EliminarExito()
        fun ErrorEliminar()
    }
    fun EditarAreaProduccion(area: mAreaProduccion?){

        var controladorProcesoCargar=ControladorProcesoCargar(context)
        controladorProcesoCargar.IniciarDialogCarga("Editando Area")
         GlobalScope.launch  {

            val respuesta: Byte? = try {
                if (area != null) {
                    val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, area, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario)
                    iAreasProduccionRepository.EditarAreaProduccion(sol).execute().body() ?: 99.toByte()
                } else {
                    99.toByte()
                }
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar.FinalizarDialogCarga()
                if(respuesta==100.toByte()) {
                    listenerGuardarAreaProduccion?.GuardarExito()
                }else if(respuesta==99.toByte()){
                    listenerGuardarAreaProduccion?.ErrorGuardar()
                }
            }
        }
    }




    fun GuardarAreaProduccion(area:mAreaProduccion?){

         GlobalScope.launch  {
            val respuesta: Byte? = try {
                if (area != null) {
                    val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, area, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario)
                    iAreasProduccionRepository.GuardarAreaProduccion(sol).execute().body() ?: 99.toByte()
                } else {
                    99.toByte()
                }
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                if(respuesta==100.toByte()){
                    listenerGuardarAreaProduccion?.GuardarExito()
                }else if(respuesta==99.toByte()){
                    listenerGuardarAreaProduccion?.ErrorGuardar()
                }
            }
        }
    }
    fun getAreaPorId(idArea:Int){
         GlobalScope.launch  {
            val areaProduccion: mAreaProduccion? = try {
                iAreasProduccionRepository.GetAreaPorId(codeCia, TIPO_CONSULTA, idArea).execute().body()
            } catch (e: Exception) {
                null
            }
           launch(Dispatchers.Main){
                if(areaProduccion!=null){
                    listenerObtenerAreaProduccion?.ResultadoObtenerArea(areaProduccion)
                }
                else{
                    listenerObtenerAreaProduccion?.ErrorConsultaArea()
                }
            }
        }
    }

    fun ObtenerAreasProduccionListado(){

         GlobalScope.launch  {
            val listadoAreas = try {
                iAreasProduccionRepository.GetAreasProduccion(TIPO_CONSULTA, codeCia).execute().body()
            } catch (e: Exception) {
                null
            }
           launch(Dispatchers.Main){
                  if (listadoAreas != null) {
                      listenerAreasProduccion?.ResultadosBusquedaArea(ArrayList(listadoAreas))
                  } else {
                       listenerAreasProduccion?.ErrorConsultaAreas()
                 }
            }
        }
    }

    fun EliminarAreaProduccion(area:mAreaProduccion){
         GlobalScope.launch  {
            val respuesta = try {
                iAreasProduccionRepository.EliminarAreaProduccion(
                    codeCia,
                    TIPO_CONSULTA,
                    area.idArea,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
                ).execute().body() ?: 99.toByte()
            } catch (e: Exception) {
                99.toByte()
            }
            launch(Dispatchers.Main){
                when (respuesta){
                    100.toByte()->listenerEliminarArea?.EliminarExito()
                    99.toByte()->listenerEliminarArea?.ErrorEliminar()
                }
               }
        }
    }


}
