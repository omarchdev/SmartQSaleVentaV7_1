package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.actmodestadoentregaenpedido

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.AccionFlujoPedidoRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.FlujoEntregaEnPedido
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPedidoRespository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ActModEstadoEntregaEnPedidoViewModel(codePedido:Int) : ViewModel() {
    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iPedidoRepository = retro.create(IPedidoRespository::class.java)
    private val codePedido=codePedido
    private val idPedido=codePedido
    private val showDialog=MutableLiveData<HashMap<String,Any>>(HashMap())
    private val flujoPedido: MutableLiveData<FlujoEntregaEnPedido> by lazy {
        MutableLiveData<FlujoEntregaEnPedido>().also{
            GetEstadoFlujoPedido(codePedido)
        }
    }
    fun cargaDataInit(){
        GetEstadoFlujoPedido(codePedido)
    }

    val mostrarCarga=MutableLiveData<Boolean>().apply {
       postValue(false)
    }
    fun CierraComplemento(){

        val map=HashMap<String,Any>()
        map.put("A",false)
        map.put("B",0)
        showDialog.postValue(map)
    }
    fun MarcaFlujo(pos:Int,marcado:Boolean,mensaje: String){

        var idEstadoEntrega=0
        flujoPedido.value!!.listEstadoEntregaPedido.forEachIndexed { index, estadoEntregaPedidoEnUso ->
           if (index == pos) {
                estadoEntregaPedidoEnUso.bMarcado = marcado
                idEstadoEntrega=estadoEntregaPedidoEnUso.idEstadoEntrega
            }
        }
        if(idEstadoEntrega!=0){
            mostrarCarga.apply {
                postValue(true)
            }
            GlobalScope.launch {
                try {
                    val sol = SolicitudEnvio(
                        codeCia,
                        TIPO_CONSULTA,
                        AccionFlujoPedidoRequest(1, idEstadoEntrega, idPedido, mensaje, marcado)
                    )
                    iPedidoRepository.GuardaAccionFlujoPedido(sol).execute().body()
                } catch (e: Exception) {
                } finally {
                    mostrarCarga.postValue(false)
                }

            }
        }

    }

    fun GetFlujo(): LiveData<FlujoEntregaEnPedido> {
        return flujoPedido
    }

    fun GetEstadoDialogComplemento(): MutableLiveData<HashMap<String,Any>>{
        return showDialog
    }

    //Carga inicial
    fun GetEstadoFlujoPedido(codePedido:Int){

        GlobalScope.launch {
            val flujo=FlujoEntregaEnPedido()
            try {
                val res = iPedidoRepository.GetEstadoFlujoPedido(codeCia, TIPO_CONSULTA, codePedido).execute().body()
                if (res != null) {
                    flujo.listEstadoEntregaPedido.addAll(res)
                }
            } catch (e: Exception) {
            }
            Log.i("carga","carga")
            flujoPedido.apply {
                postValue(flujo)
            }
        }
    }

    /*val flujoR=FlujoEntregaEnPedido()
    flujoR.listEstadoEntregaPedido=ArrayList(BdConnectionSql.getSinglentonInstance().GetEstadoFlujoPedido(codePedido))
    val flujoLiveData= MutableLiveData<FlujoEntregaEnPedido>()
    flujoLiveData.value= flujoR
    return@lazy flujoLiveData*/
}

class ActModEstadoEntregaEnPedidoFactory(val code:Int): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
       return ActModEstadoEntregaEnPedidoViewModel(code) as T
    }

}