package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import android.content.Context
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorProcesoCargar
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mImpresora
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IAreasProduccionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class AsyncImpresora(context: Context){

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iAreasProduccionRepository = retro.create(IAreasProduccionRepository::class.java)
    var controladorProcesoCargar=ControladorProcesoCargar(context)
    var listenerImpresora:ListenerImpresora?=null
    var listenerResultadosImpresoras:ListenerResultadosImpresoras?=null
    interface ListenerImpresora{
        fun ExitoGuardar()
        fun ErrorGuardar()
        fun ExitoEliminar()
        fun ErrorEliminar()
        fun ObtenerImpresora(impresora: mImpresora)
        fun ErrorObtenerImpresora()
    }

    interface ListenerResultadosImpresoras{
        fun ImpresorasObtenidas(impresoras:ArrayList<mImpresora>)
        fun ErrorEncotrarImpresoras()
    }

    fun GuardarNuevaImpresora(impresora:mImpresora){

        controladorProcesoCargar.IniciarDialogCarga("Guardando impresora")
         GlobalScope.launch  {

            val byte = try {
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, impresora)
                iAreasProduccionRepository.GuardarNuevaImpresora(sol).execute().body() ?: 99.toByte()
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar.FinalizarDialogCarga()
                if(byte==100.toByte()){
                    listenerImpresora?.ExitoGuardar()
                }else if(byte==99.toByte()){
                    listenerImpresora?.ErrorGuardar()
                }
            }
        }
    }

    fun EditarImpresora(impresora: mImpresora){
        controladorProcesoCargar.IniciarDialogCarga("Editando impresora")

         GlobalScope.launch  {
            val byte = try {
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, impresora)
                iAreasProduccionRepository.EditarImpresora(sol).execute().body() ?: 99.toByte()
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar.FinalizarDialogCarga()

                when(byte){
                    100.toByte()->{
                        listenerImpresora?.ExitoGuardar()
                    }
                    99.toByte()->{
                        listenerImpresora?.ErrorGuardar()
                    }
                }
            }

        }
    }

    fun EliminarImpresora(id:Int){
        controladorProcesoCargar.IniciarDialogCarga("Eliminando impresora")
         GlobalScope.launch  {
            val byte = try {
                iAreasProduccionRepository.EliminarImpresora(codeCia, TIPO_CONSULTA, id).execute().body() ?: 99.toByte()
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar.FinalizarDialogCarga()
                when(byte){
                    100.toByte()->listenerImpresora?.ExitoEliminar()
                    99.toByte()->listenerImpresora?.ErrorEliminar()

                }
            }
        }
    }

    fun ObtenerImpresora(id:Int){
        controladorProcesoCargar.IniciarDialogCarga("Obteniendo impresora")
         GlobalScope.launch  {
            val impresora = try {
                iAreasProduccionRepository.ObtenerImpresora(codeCia, TIPO_CONSULTA, id).execute().body()
                    ?: mImpresora().apply { idImpresora = -99 }
            } catch (e: Exception) {
                mImpresora().apply { idImpresora = -99 }
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar.FinalizarDialogCarga()
                if(impresora.idImpresora!=-99){
                    listenerImpresora?.ObtenerImpresora(impresora)
                }else{
                    listenerImpresora?.ErrorObtenerImpresora()
                }
            }
        }
    }

    fun ObtenerImpresoras(){

         GlobalScope.launch  {
            val lista = try {
                iAreasProduccionRepository.ObtenerImpresoras(codeCia, TIPO_CONSULTA).execute().body() ?: emptyList()
            } catch (e: Exception) {
                listOf(mImpresora().apply { idImpresora = -99 })
            }

           launch(Dispatchers.Main){

                if(lista.size>0){
                if(lista.get(0).idImpresora!=-99) {
                    listenerResultadosImpresoras?.ImpresorasObtenidas(ArrayList(lista))
                }else{
                    listenerResultadosImpresoras?.ErrorEncotrarImpresoras()
                }
                }

            }
        }
    }
}