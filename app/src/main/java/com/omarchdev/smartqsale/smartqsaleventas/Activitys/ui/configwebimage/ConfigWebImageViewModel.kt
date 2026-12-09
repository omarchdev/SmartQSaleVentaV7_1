package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.configwebimage

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.graphics.Bitmap
import android.util.Base64

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.ImagenesController.ImagenesController
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.LoadingProcessState
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICompanyRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ConfigWebImageViewModel : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iCompanyRepository = retro.create(ICompanyRepository::class.java)
    private val imgController= ImagenesController()
    val loadingProcessInit= MutableLiveData<LoadingProcessState>().apply {
         val sState= LoadingProcessState()
        sState.message=""
        sState.resultOk=false
        sState.terminate=false
        sState.loading=false
         value=sState
    }
    val loadingProcessSave=MutableLiveData<LoadingProcessState>().apply {
        val sState= LoadingProcessState()
        sState.message=""
        sState.resultOk=false
        sState.terminate=false
        sState.loading=false
        value=sState
    }
    val imgLog:MutableLiveData<Bitmap>by lazy {
        MutableLiveData<Bitmap>().also {
            GetLogoCompany()
        }
    }

    fun SetImage(img:Bitmap){
        imgLog.value=img
    }

    fun GetLogoCompany(){

        GlobalScope.launch {
            val sStateInit= LoadingProcessState()
            sStateInit.message=""
            sStateInit.resultOk=false
            sStateInit.terminate=false
            sStateInit.loading=true
            loadingProcessInit.postValue(sStateInit)

            try {
                val res = iCompanyRepository.GetLogoCompany(codeCia, TIPO_CONSULTA).execute().body()
                if (res != null && res.codeResult == 200 && res.messageResult.isNotEmpty()) {
                    val bytes = Base64.decode(res.messageResult, Base64.DEFAULT)
                    val img = imgController.ConvertByteArrayToBitmap(bytes)
                    if (img != null) {
                        imgLog.postValue(img)
                    }
                }
            } catch (e: Exception) {
            }

            val sStateEnd= LoadingProcessState()
            sStateEnd.message=""
            sStateEnd.resultOk=true
            sStateEnd.terminate=true
            sStateEnd.loading=false
            loadingProcessInit.postValue(sStateEnd)
         }

    }

    fun UpdateImage(){
        GlobalScope.launch {
            val sStateInit= LoadingProcessState()
            sStateInit.message=""
            sStateInit.resultOk=false
            sStateInit.terminate=false
            sStateInit.loading=true
            loadingProcessSave.postValue(sStateInit)

            var guardo=true
            if(imgLog.value!=null){
                val byteArray=imgController.convertBitmapToByteArrayPNG(imgLog!!.value)
                val base64Img = Base64.encodeToString(byteArray, Base64.NO_WRAP)
                guardo = try {
                    val sol = SolicitudEnvio(codeCia, TIPO_CONSULTA, base64Img)
                    val res = iCompanyRepository.UpdateLogoCompany(sol).execute().body()
                    res?.codeResult == 200
                } catch (e: Exception) {
                    false
                }

            }
            val sStateEnd= LoadingProcessState()
            if(guardo){
                sStateEnd.message="Se actualizó su logo en éxito"
                sStateEnd.resultOk=true
            }else{
                sStateEnd.message="Hubo un inconveniente al guardar el logo. Verifique su conexión a internet."
                sStateEnd.resultOk=false
            }

            sStateEnd.terminate=true
            sStateEnd.loading=false
            loadingProcessSave.postValue(sStateEnd)
        }
    }
}
