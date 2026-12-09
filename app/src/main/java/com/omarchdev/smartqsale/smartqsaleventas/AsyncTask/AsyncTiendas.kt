package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import android.content.Context
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorProcesoCargar
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTienda
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICompanyRepository
import com.omarchdev.smartqsale.smartqsaleventas.Repository.applyConfigEmpresaToConstantes
import com.omarchdev.smartqsale.smartqsaleventas.Repository.applyTiposAtencionToConstantes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncTiendas{

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iCompanyRepository = retro.create(ICompanyRepository::class.java)


    var listenerRecuperarTiendas:ListenerRecuperarTiendas?=null
    var listenerConfigTienda:ListenerConfigTienda?=null
    var controladorProcesoCargar:ControladorProcesoCargar?=null

    interface ListenerRecuperarTiendas{

        fun TiendasRecuperadas(Tiendas:List<mTienda>?)
        fun ErrorTiendas()

    }

    interface ListenerConfigTienda{

        fun IngresarTienda()

    }
    fun ObtenerConfigTienda(idTienda:Int,context: Context){
        Constantes.Tienda.idTienda = idTienda
        GlobalScope.launch {
            val respuesta: Byte = try {
                val cfg = iCompanyRepository.ObtenerConfigTiendaAdmin1(
                    GetJsonCiaTiendaBase64x3(),
                    TIPO_CONSULTA
                ).execute().body()
                if (cfg != null && cfg.respuesta == 100.toByte()) {
                    Constantes.Tienda.nombreTienda = cfg.nombreTienda
                    Constantes.Tienda.esPrincipal = cfg.esPrincipal
                    Constantes.TokenFactura.rutaApi = cfg.rutaApi
                    Constantes.TokenFactura.tokenEnvio = cfg.tokenEnvio
                    Constantes.TokenFactura.tokenP2 = cfg.tokenP2
                    applyConfigEmpresaToConstantes(cfg.configEmpresa)
                    applyTiposAtencionToConstantes(cfg.tiposAtencion)
                    100.toByte()
                } else {
                    cfg?.respuesta ?: 99.toByte()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                99.toByte()
            }
            launch(Dispatchers.Main){
                if(respuesta==100.toByte()){
                    listenerConfigTienda?.IngresarTienda()
                }
            }
        }
    }

    fun ObtenerTiendas(listenerRecuperarTiendas: ListenerRecuperarTiendas?){

        var Tiendas:List<mTienda>?=Constantes.Tiendas.tiendaList
         GlobalScope.launch  {
           launch(Dispatchers.Main){
                if(Tiendas!=null){
                    listenerRecuperarTiendas?.TiendasRecuperadas(Tiendas)
                }else{
                    listenerRecuperarTiendas?.ErrorTiendas()
                }

            }

        }

    }

    interface ListenerTiendaResult{

        fun ResultadoTienda(tienda: mTienda)

    }

    var listenerTiendaResult:ListenerTiendaResult?=null
    fun ObtenerTiendaId(id:Int){
        controladorProcesoCargar?.IniciarDialogCarga("Obteniendo tienda")
         GlobalScope.launch  {
            val tienda = try {
                iCompanyRepository.ObtenerTiendaId(codeCia, TIPO_CONSULTA, id).execute().body() ?: mTienda()
            } catch (e: Exception) {
                mTienda()
            }
           launch(Dispatchers.Main){
                controladorProcesoCargar?.FinalizarDialogCarga()
                listenerTiendaResult?.ResultadoTienda(tienda)
            }
        }

    }
    interface ListenerGuardarTienda{

        fun ErrorGuardar()
        fun ExitoGuardar()
        fun ActualizarExito()

    }
    var listenerGuardarTienda:ListenerGuardarTienda?=null
    fun AgregarTienda(tienda:mTienda){
        controladorProcesoCargar?.IniciarDialogCarga("Creando nueva tienda")
         GlobalScope.launch  {
             val tienda = try {
                 val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, tienda)
                 iCompanyRepository.GuardarTienda(sol).execute().body() ?: mTienda().apply { idTienda = 99 }
             } catch (e: Exception) {
                 mTienda().apply { idTienda = 99 }
             }
           launch(Dispatchers.Main){
                controladorProcesoCargar?.FinalizarDialogCarga()
                if(tienda.idTienda==99){
                    listenerGuardarTienda?.ErrorGuardar()
                }else{
                    listenerGuardarTienda?.ExitoGuardar()
                }
            }

        }

    }

    fun ActualizarTienda(m:mTienda){
        controladorProcesoCargar?.IniciarDialogCarga("Actualizando datos de la tienda")
         GlobalScope.launch  {
            val tienda = try {
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, m)
                iCompanyRepository.ActualizarTienda(sol).execute().body() ?: mTienda().apply { idTienda = -99 }
            } catch (e: Exception) {
                mTienda().apply { idTienda = -99 }
            }

           launch(Dispatchers.Main){
                controladorProcesoCargar?.FinalizarDialogCarga()
                if(tienda.idTienda!=-99){
                    listenerGuardarTienda?.ActualizarExito()
                }else{
                    listenerGuardarTienda?.ErrorGuardar()
                }
            }
        }

    }
}