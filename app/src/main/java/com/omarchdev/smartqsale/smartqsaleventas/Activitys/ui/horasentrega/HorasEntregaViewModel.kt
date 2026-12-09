package com.omarchdev.smartqsale.smartqsaleventas.Activitys.ui.horasentrega

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA
import com.omarchdev.smartqsale.smartqsaleventas.Model.GetJsonCiaTiendaBase64x3
import com.omarchdev.smartqsale.smartqsaleventas.Model.IntervaloHorasEntrega
import com.omarchdev.smartqsale.smartqsaleventas.Model.LoadingProcessState
import com.omarchdev.smartqsale.smartqsaleventas.Model.ResultProcces
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio
import com.omarchdev.smartqsale.smartqsaleventas.Model.TimeHour
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ICompanyRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HorasEntregaViewModel : ViewModel() {

    val codeCia = GetJsonCiaTiendaBase64x3()
    var retro = Retrofit.Builder().baseUrl(Constantes.BASECONN.BASE_URL_API)
        .addConverterFactory(GsonConverterFactory.create()).build()
    var iCompanyRepository = retro.create(ICompanyRepository::class.java)

    val horaInicio:MutableLiveData<TimeHour>by lazy {
        MutableLiveData<TimeHour>().also{
            it.value= TimeHour()
        }
    }
    val horaFinal:MutableLiveData<TimeHour>by lazy {
        MutableLiveData<TimeHour>().also{
            it.value=TimeHour()
        }
    }
    val loadingStateGuardar=MutableLiveData<LoadingProcessState>().apply {
        value=LoadingProcessState()
    }
    val initCharge:MutableLiveData<Boolean>by lazy{
        MutableLiveData<Boolean>().also{
            Init()
        }
    }
    fun OcultarDialogResult(){
        loadingStateGuardar.value=LoadingProcessState()
    }
    fun GuardarHoras(){
        GlobalScope.launch {
            var initCarga=LoadingProcessState()
            initCarga.loading=true
            initCarga.terminate=false
            initCarga.resultOk=false
            initCarga.message=""
            loadingStateGuardar.postValue(initCarga)
            val result = try {
                val sol = SolicitudEnvio(
                    codeCia,
                    TIPO_CONSULTA,
                    IntervaloHorasEntrega(
                        horaInicio.value ?: TimeHour(),
                        horaFinal.value ?: TimeHour()
                    )
                )
                iCompanyRepository.GuardarHorasIntervaloEntrega(sol).execute().body()
                    ?: ResultProcces(99, "Existe un inconveniente al guardar la información. Verifique su conexión a internet")
            } catch (e: Exception) {
                ResultProcces(99, "Existe un inconveniente al guardar la información. Verifique su conexión a internet")
            }
            var EndCarga=LoadingProcessState()
            EndCarga.loading=false
            EndCarga.terminate=true
            EndCarga.message=result.messageResult
            if(result.codeResult==200){
                EndCarga.resultOk=true
            }else{
                EndCarga.resultOk=false
            }
            loadingStateGuardar.postValue(EndCarga)

        }
    }
    private fun Init(){
        GlobalScope.launch {
            initCharge.postValue(true)
            try {
                val list = iCompanyRepository.GetIntervaloEntrega(codeCia, TIPO_CONSULTA).execute().body()
                if (list != null && list.size == 2) {
                    horaInicio.postValue(list[0])
                    horaFinal.postValue(list[1])
                }
            } catch (e: Exception) {
            } finally {
                initCharge.postValue(false)
            }
        }
    }

    fun SetHora(hour:Int,minuto:Int,tipo:Int){
        val hora=TimeHour()
        hora.hour=hour
        hora.minute=minuto
        when(tipo){
            1->{
               horaInicio.apply {
                   value=hora
               }
            }
            2->{
                horaFinal.apply {
                    value=hora
                }
            }

        }

    }

}
