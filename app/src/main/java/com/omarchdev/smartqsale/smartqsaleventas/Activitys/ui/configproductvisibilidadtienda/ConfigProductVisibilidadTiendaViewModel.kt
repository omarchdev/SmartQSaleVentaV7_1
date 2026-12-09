package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.configproductvisibilidadtienda

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.ActualizarVisibilidadProductoTiendaRequest
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.ProductVisibilidadEnTiendas
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IProductoRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConfigProductVisibilidadTiendaViewModel(idProduct:Int) : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iProductoRepository = retro.create(IProductoRepository::class.java)

   private val visibilidadPorTienda: MutableLiveData<ProductVisibilidadEnTiendas> by lazy{
       MutableLiveData<ProductVisibilidadEnTiendas>().also {
           GetVisibilidad(idProduct)
       }
   }
    val cargandoInfo=MutableLiveData<Boolean>().apply{
        postValue(true)
    }

    fun GetVisibilidadPorTienda(): LiveData<ProductVisibilidadEnTiendas> {
        return visibilidadPorTienda
    }

    fun ActualizarVisibilidadTiendaProducto(idProductTienda:Int,visible:Boolean){
        GlobalScope.launch{
            try {
                val sol = SolicitudEnvio(
                    codeCia,
                    TIPO_CONSULTA,
                    ActualizarVisibilidadProductoTiendaRequest(idProductTienda, visible)
                )
                iProductoRepository.ActualizarVisibilidadProductoTienda(sol).execute().body()
                visibilidadPorTienda.value?.listadoVisibilidad?.find { x -> x.idProductConfigTienda == idProductTienda }?.visible = visible
            } catch (e: Exception) {
            }
        }


    }

    fun GetVisibilidad(idProducto:Int){
        cargandoInfo.postValue(true)

        GlobalScope.launch {
            try {
                val visibilidadPorTiendaTemp = iProductoRepository.GetVisibilidadEnTiendasProducto(codeCia, TIPO_CONSULTA, idProducto).execute().body()
                    ?: ProductVisibilidadEnTiendas()
                visibilidadPorTiendaTemp.idProduct = idProducto
                visibilidadPorTienda.postValue(visibilidadPorTiendaTemp)
            } catch (e: Exception) {
                visibilidadPorTienda.postValue(ProductVisibilidadEnTiendas().apply { idProduct = idProducto })
            } finally {
                cargandoInfo.postValue(false)
            }

        }
    }

}

class ConfigProductVisibilidadTiendaViewModelFactory(val idProduct:Int): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ConfigProductVisibilidadTiendaViewModel(idProduct) as T
    }

}
