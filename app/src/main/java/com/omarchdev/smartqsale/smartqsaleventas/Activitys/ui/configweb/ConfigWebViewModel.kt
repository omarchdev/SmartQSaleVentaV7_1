package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.configweb
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.ResultProcces
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICompanyRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConfigWebViewModel : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iCompanyRepository = retro.create(ICompanyRepository::class.java)

    val linkBase= Constantes.ConfigTienda.cLinkBaseWeb
    val linkResult=MutableLiveData<String>().apply{postValue(Constantes.ConfigTienda.cLinkBaseWeb)}
    private var urlNuevoPedio=Constantes.ConfigTienda.cLinkAddPedidoNuevo
    var urlIngresado=""
    val resultGuardarOk=MutableLiveData<String>()
    val resultGuardarError=MutableLiveData<String>()
    val UrlInit=MutableLiveData<String>().apply { postValue("") }
    val cargaInit= MutableLiveData<Boolean>().apply { postValue(true) }

    fun CargaUrl(){

        GlobalScope.launch {
            cargaInit.postValue(true)
            val a = try {
                val res = iCompanyRepository.GetCodeWeb(codeCia, TIPO_CONSULTA).execute().body()
                res?.messageResult ?: ""
            } catch (e: Exception) {
                ""
            }
            cargaInit.postValue(false)
            UrlInit.apply{postValue(a)}

        }
    }

    fun PermiteGuardarLinkTienda():Map<Int,Any>{
        var guardar=true
        var mensaje=""
        var urlUsuario=urlIngresado.trim()
        if(urlUsuario.length<=5 || urlUsuario.length>=25){
             guardar=false
            mensaje="El nombre corto para la web debe contener entre 5 hasta 25 caracteres."
        }
        if(urlUsuario.contains(" ")){
            guardar=false
            mensaje="El nombre corto para la web no debe contener espacios"
        }
        if(urlUsuario.contains("/") || urlUsuario.contains("-") ||
                urlUsuario.contains("@") || urlUsuario.contains("!")
                || urlUsuario.contains("\\") || urlUsuario.contains(",") ){
            guardar=false
            mensaje="El nombre corto para la web no debe contener los siguientes signos ! @ - / , \\"
        }
        UrlInit.value= urlIngresado

        return mapOf(1 to guardar,2 to mensaje)
    }


    fun GuardarUrlLink() {

        GlobalScope.launch {
            val r = try {
                val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, urlIngresado)
                iCompanyRepository.GuardarUrlCompanyTienda(sol).execute().body()
                    ?: ResultProcces(0, "Existe un inconveniente al guardar la informacion.Verifique su conexión a internet.")
            } catch (e: Exception) {
                ResultProcces(0, "Existe un inconveniente al guardar la informacion.Verifique su conexión a internet.")
            }
            if(r.codeResult==100){
                resultGuardarOk.apply { postValue(r.messageResult) }
            }else{
                resultGuardarError.apply { postValue(r.messageResult) }
            }
        }
    }

    fun TextoLink(textoIngresado:String):String{
                var link=linkBase.trim()
                var last=link.last()
                if(last!='/'){
                    link=linkBase+"/"
                }

                urlIngresado=textoIngresado.trim()
                return link+ urlNuevoPedio.replace("{0}",textoIngresado.trim())
          //      linkResult.apply { postValue(link+ urlNuevoPedio.replace("{0}",textoIngresado.trim())) }

    }


}
