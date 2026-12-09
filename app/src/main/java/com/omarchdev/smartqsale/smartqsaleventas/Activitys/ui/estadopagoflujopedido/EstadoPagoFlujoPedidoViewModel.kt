package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.estadopagoflujopedido


import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.AccionFlujoPagoPedidoRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.FlujoPagoPedido
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPedidoRespository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class EstadoPagoFlujoPedidoViewModel(codePedido:Int) : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iPedidoRepository = retro.create(IPedidoRespository::class.java)
    private val codePedido=codePedido
    private val flujoPago: MutableLiveData<FlujoPagoPedido> by lazy{
        MutableLiveData<FlujoPagoPedido>().also{
            GetFlujoPagoPedido(codePedido)
        }
    }

    fun MarcarEstadoPago(codeEstado:Int,marcado:Boolean){

        GlobalScope.launch {
            val resultOk = try {
                val sol = SolicitudEnvio(
                    codeCia,
                    TIPO_CONSULTA,
                    AccionFlujoPagoPedidoRequest(1, codeEstado, codePedido)
                )
                iPedidoRepository.GuardaAccionFlujoPagoPedido(sol).execute().body() == true
            } catch (e: Exception) {
                false
            }
            if(resultOk){
                flujoPago?.value?.listEstadoPago?.forEachIndexed { index, estadoPagoEnPedido ->

                    if(estadoPagoEnPedido.idEstadoPago==codeEstado){
                        estadoPagoEnPedido.bMarcado=true
                    }else{
                        estadoPagoEnPedido.bMarcado=false
                    }

                }
            }
        }

    }

    fun getw():Int=2

    fun GetFlujoPago():MutableLiveData<FlujoPagoPedido>{
        return flujoPago
    }
    fun GetFlujoPagoPedido(codePedido: Int){

        GlobalScope.launch {
            val flujo:FlujoPagoPedido=FlujoPagoPedido()
            try {
                val flujoList = iPedidoRepository.GetEstadoFlujoPagoPedido(codeCia, TIPO_CONSULTA, codePedido).execute().body()
                if (flujoList != null) {
                    flujo.listEstadoPago=ArrayList(flujoList)
                }
            } catch (e: Exception) {
            }
            flujoPago.apply {
                postValue(flujo)
            }
         }

    }


}
class EstadoPagoEnPedidoVMFactory(val code:Int): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return EstadoPagoFlujoPedidoViewModel(code) as T
    }

}