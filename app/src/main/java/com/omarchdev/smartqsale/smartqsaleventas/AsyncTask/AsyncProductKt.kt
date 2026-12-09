package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.ListaPrecioVenta
import com.omarchdev.smartqsale.smartqsaleventas.Model.ResultProcesoVerificarNombre
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProduct
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICierreRepository
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IProductoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AsyncProductKt {
    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iProductoRepository = retro.create(IProductoRepository::class.java)

    interface IVerificarExisteNombre{
        fun NombreEnUso(mensaje:String)
        fun ErrorConexion(mensaje:String)
    }

    var iverificarExisteNombre:IVerificarExisteNombre?=null

    fun VerificarNombreExistenciaProducto(idProducto:Int,nombre:String){
         GlobalScope.launch  {
            val resultado = try {
                iProductoRepository.VerificarExistenciaNombreArticulo(codeCia, BASECONN.TIPO_CONSULTA, idProducto, nombre).execute().body()
                    ?: ResultProcesoVerificarNombre().apply {
                        code = 99
                        mensajeResult = "Verificar su conexión a internet"
                    }
            } catch (e: Exception) {
                ResultProcesoVerificarNombre().apply {
                    code = 99
                    mensajeResult = "Verificar su conexión a internet"
                }
            }

           launch(Dispatchers.Main){
                if(resultado.code==199){
                    iverificarExisteNombre?.NombreEnUso(resultado.mensajeResult)
                }else if(resultado.code==99){
                    iverificarExisteNombre?.ErrorConexion(resultado.mensajeResult)
                }
            }
        }


    }

    interface IProductosTiempoConsulta{

        fun ResultProductosTiempo(productos:List<mProduct>)

    }

    var iProductosTiempoConsulta:IProductosTiempoConsulta?=null

    fun GetProductosTiempo(){
         GlobalScope.launch  {
            val result = try {
                iProductoRepository.GetProductsConTiempo(codeCia, BASECONN.TIPO_CONSULTA).execute().body() ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }

           launch(Dispatchers.Main){
                iProductosTiempoConsulta?.ResultProductosTiempo(result)
            }
        }

    }

    /*ListaPrecioVenta*/

    interface IListaPreciosVentaConsulta{
        fun ResultListasPreciosVenta(listasPrecios:List<ListaPrecioVenta>)
    }

    var iListaPreciosVentaConsulta:IListaPreciosVentaConsulta?=null

    fun GetListasPreciosVenta(idProduct:Int){
        GlobalScope.launch  {
           var result= iProductoRepository.GetPreciosListaProducto(codeCia,BASECONN.TIPO_CONSULTA,idProduct).execute().body()
            launch(Dispatchers.Main){
                if(result!=null)
                iListaPreciosVentaConsulta?.ResultListasPreciosVenta(result)
            }
        }
    }
}