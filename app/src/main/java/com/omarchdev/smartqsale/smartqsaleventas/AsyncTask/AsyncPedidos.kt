package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import android.content.Context
import android.os.AsyncTask
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorProcesoCargar
import com.omarchdev.smartqsale.smartqsaleventas.Model.*
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPedidoRespository
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IZonaServicioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.collections.ArrayList

class AsyncPedidos(context:Context){



    var listenerObtenerPedidos:ListenerObtenerPedidos?=null
    private var idUltimoPedido=0
    var context=context
    var controladorProcesoCargar=ControladorProcesoCargar(context)
    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iPedidoRespository = retro.create(
        IPedidoRespository::class.java
    )
    var iZonaServicioRepository = retro.create(
        IZonaServicioRepository::class.java
    )

    interface ListenerGuardadoDetallePedido{


        fun ExitoGuardar()
        fun ErrorGuardar()

    }
    interface ListenerHoraActual{

        fun HoraActualEncontrada(time: Tiempo)
    }

    interface ListenerObtenerDatosPedidoCW{

        fun DatosPedidoCW(listaMarca:ArrayList<mMarca>,cabeceraPedido: mCabeceraPedido,listaOperarios:ArrayList<mOperario>,listaModelo: ArrayList<cModelo>)

    }


    interface ListenerObtenerPedidos{
        fun PedidosResultado(result:List<mCabeceraPedido>?)
        fun ErrorPedidos()

    }





    fun ObtenerPedidos(desde:String="",hasta:String="",idCliente:Int=0){
        var obtenerCabecerasPedidos=ObtenerCabecerasPedidos()
        obtenerCabecerasPedidos.desde=desde
        obtenerCabecerasPedidos.hasta=hasta
        obtenerCabecerasPedidos.idCliente=idCliente
        obtenerCabecerasPedidos.execute()

    }


    var resultadosPedidosTasks:ResultPedidosTask?=null

    public interface ResultPedidosTask{
        fun ResultadosConsultas(result: List<mCabeceraPedido>?)
        fun ErrorConsulta()
    }

    fun ObtenerUltimosPedidos(){

        ObtenerCabecerasPedidosTemp().execute(idUltimoPedido)
    }

    var iActualizarEstadoEntrega:IActualizarEstadoEntrega?=null
    public interface IActualizarEstadoEntrega{
         fun ResultActualizaEstado(estadoEntrega: EstadoEntrega)
   }
    fun ActualizaEstadoEntrega(idPedido:Int):EstadoEntrega{
        return try {
            val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, idPedido)
            iPedidoRespository.ActualizarEstadoEntrega(sol).execute().body() ?: EstadoEntrega(false, "")
        } catch (e: Exception) {
            EstadoEntrega(false, "")
        }
    }
    fun ActualizarEstadoEntregado(idPedido:Int){
         GlobalScope.launch {
            var result=ActualizaEstadoEntrega(idPedido)
           launch(Dispatchers.Main){
                iActualizarEstadoEntrega?.ResultActualizaEstado(result)
            }
        }

    }

    fun GuardarDetallesPedidoCW(pedido:mCabeceraPedido,listenerGuardadoDetallePedido: ListenerGuardadoDetallePedido){

         GlobalScope.launch  {

            val r = try {
                val idOp = if (pedido.operarios.size > 0) pedido.operarios[0].idOperario else 0
                val req = GuardarDetallePedidoCwRequest(
                    pedido.idCabecera,
                    pedido.observacionPedido ?: "",
                    pedido.horaInicio ?: "",
                    pedido.horaFinal ?: "",
                    idOp,
                    pedido.zonaServicio?.idZona ?: 0,
                    pedido.zonaServicio?.idMarca ?: 0,
                    pedido.zonaServicio?.color ?: ""
                )
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, req, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario)
                iPedidoRespository.GuardarDetallePedidoCW(sol).execute().body() ?: 99.toByte()
            } catch (e: Exception) {
                99.toByte()
            }
           launch(Dispatchers.Main){
                when(r){

                    100.toByte()->listenerGuardadoDetallePedido.ExitoGuardar()
                    99.toByte()->listenerGuardadoDetallePedido.ErrorGuardar()
                }
            }
        }

    }

    inner class ObtenerCabecerasPedidosTemp():AsyncTask<Int,Void,List<mCabeceraPedido>>(){
        override fun doInBackground(vararg params: Int?): List<mCabeceraPedido> {
            return try {
                iPedidoRespository.ObtenerPedidosTimer(codeCia, TIPO_CONSULTA, params[0]!!).execute().body() ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }

        override fun onPostExecute(result: List<mCabeceraPedido>?) {
            super.onPostExecute(result)
            if(result!!.size>0){
                idUltimoPedido=result.get(0).idCabecera
                resultadosPedidosTasks?.ResultadosConsultas(result)
            }else{
                idUltimoPedido=0
                resultadosPedidosTasks?.ErrorConsulta()
            }
        }
    }

    inner class ObtenerCabecerasPedidos(): AsyncTask<Void, Void, List<mCabeceraPedido>?>() {
        var idCliente=0
        var desde=""
        var hasta=""

        override fun doInBackground(vararg params: Void?): List<mCabeceraPedido>? {
            return try {
                iPedidoRespository.ObtenerPedidosPeriodo(codeCia, TIPO_CONSULTA, desde, hasta, idCliente).execute().body()
            } catch (e: Exception) {
                null
            }
        }

        override fun onPostExecute(result:List<mCabeceraPedido>?) {
            super.onPostExecute(result)

            if(listenerObtenerPedidos!=null){

                if(result!=null){
                    if(result.size>0){
                        idUltimoPedido=result.get(0).idCabecera
                    }else{
                        idUltimoPedido=0
                    }
                    listenerObtenerPedidos?.PedidosResultado(result)

                }else{

                    listenerObtenerPedidos?.ErrorPedidos()

                }

            }
        }
    }


    fun ObtenerTotalPedidoTienda(fi:String,ff:String,
                                 cIdentificador:String){

         GlobalScope.launch  {
            val lista = try {
                iPedidoRespository.ObtenerPedidosTiendaV2(
                    codeCia,
                    TIPO_CONSULTA,
                    fi,
                    ff,
                    cIdentificador,
                    Constantes.ConfigTienda.idTipoZonaServicio
                ).execute().body() ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }

           launch(Dispatchers.Main){
                listenerObtenerPedidos?.PedidosResultado(lista)
            }
        }

    }

    fun ObtenerHoraActual(listenerHoraActual: ListenerHoraActual){
         GlobalScope.launch  {
            val t = try {
                iPedidoRespository.ObtenerHoraActual().execute().body() ?: Tiempo()
            } catch (e: Exception) {
                Tiempo()
            }
           launch(Dispatchers.Main){
                listenerHoraActual.HoraActualEncontrada(t)
            }
        }

    }

    fun ObtenerDatosPedidoCW(idCabeceraPedido: Int,listenerObtenerDatosPedidoCW: ListenerObtenerDatosPedidoCW?){

         GlobalScope.launch  {

            val marca=iZonaServicioRepository.ObtenerMarcasAutos(codeCia,TIPO_CONSULTA).execute().body()

            val datosCw = try {
                iPedidoRespository.ObtenerDatosPedidoCW(codeCia, TIPO_CONSULTA, idCabeceraPedido).execute().body()
                    ?: DatosPedidoCwResponse()
            } catch (e: Exception) {
                DatosPedidoCwResponse()
            }
            val cabeceraPedido = datosCw.cabeceraPedido ?: mCabeceraPedido()
            val operarios = datosCw.operarios

            val modelo=iZonaServicioRepository.ObtenerModelosCW(codeCia,TIPO_CONSULTA,Constantes.Tienda.cTipoZonaServicio).execute().body()

           launch(Dispatchers.Main){

                if(marca!=null && modelo!=null){

                    listenerObtenerDatosPedidoCW?.DatosPedidoCW(ArrayList(marca),
                        cabeceraPedido,ArrayList(operarios),ArrayList(modelo))
                }


            }
        }
    }

}
