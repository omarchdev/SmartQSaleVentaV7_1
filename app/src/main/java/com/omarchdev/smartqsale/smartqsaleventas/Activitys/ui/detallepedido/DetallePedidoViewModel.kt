package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.detallepedido

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorVentas
import com.omarchdev.smartqsale.smartqsaleventas.Model.EstadoEntrega
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.Pedido
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.mPagosEnVenta
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPedidoRespository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DetallePedidoViewModel : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iPedidoRepository = retro.create(IPedidoRespository::class.java)


    val pedido=MutableLiveData<Pedido>().apply { value=Pedido() }
    val listPagos=MutableLiveData<List<mPagosEnVenta>>().apply { value=ArrayList() }
    val mostrarData=MutableLiveData<Boolean>().apply{ value=false }
    val estadoEntregado=MutableLiveData<Boolean>().apply{value=false}


    fun ActualizarEstadoEntregado(){

    }

    fun GetPedido(id:Int,estadoPagado:Boolean){
        GlobalScope.launch {
            val controladorVentas=ControladorVentas()

            val listPagosTemp=controladorVentas.getPagosRealizadosDetallePedido(id)
            val pedidoTemp= controladorVentas.ObtenerPedidoId(id,estadoPagado)

            pedido.postValue(pedidoTemp)
            listPagos.postValue(listPagosTemp)
            estadoEntregado.postValue(pedidoTemp.cabeceraPedido.isbEntregado())
        }
    }
    fun ActualizaEstadoEntregadoPedido(){
        GlobalScope.launch {
            val result = try {
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, pedido.value!!.cabeceraPedido.idCabecera)
                iPedidoRepository.ActualizarEstadoEntrega(sol).execute().body() ?: EstadoEntrega(false, "")
            } catch (e: Exception) {
                EstadoEntrega(false, "")
            }

            estadoEntregado.postValue(result.bestado)
        }
     }
}
