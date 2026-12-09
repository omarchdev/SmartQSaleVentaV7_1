package com.omarchdev.smartqsale.smartqsaleventas.Activitys

import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ActivityInfo
import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import android.content.res.Configuration.ORIENTATION_PORTRAIT
import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.github.javiersantos.bottomdialogs.BottomDialog
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ConnectionValid
import com.omarchdev.smartqsale.smartqsaleventas.DialogFragments.DialogCargaAsync
import com.omarchdev.smartqsale.smartqsaleventas.DialogFragments.MessageBreakConnection
import com.omarchdev.smartqsale.smartqsaleventas.DialogFragments.MessageSlowConnect
import com.omarchdev.smartqsale.smartqsaleventas.DialogFragments.conexion_perdida
import com.omarchdev.smartqsale.smartqsaleventas.Model.MetricWindow
import com.omarchdev.smartqsale.smartqsaleventas.Network.NetworkUtil
import com.omarchdev.smartqsale.smartqsaleventas.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch


open class ActivityParent(): AppCompatActivity(), ConnectionValid.ConnectionStatus {

    private lateinit var metricWindow: MetricWindow
    val connectionChange="android.net.conn.CONNECTIVITY_CHANGE"
    val wifiChange="android.net.wifi.WIFI_STATE_CHANGED"
    var mostrarConexion=false
    var mostrarRecuperaCon=false
    var conexionActiva=false
    var tempNamerConnection=""
    var orientationScreen=0
    var dialogConexionPedida:conexion_perdida?=null
    val activityReferences = 0
    val isActivityChangingConfigurations = false
    private val connectionValid=ConnectionValid()
    var verificaConexionBd=true
    var showNotificationOrder=true
    var messageSlowConnect: MessageSlowConnect?=null
    var messageBreakConnection:MessageBreakConnection?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.metricWindow = MetricWindow(this)

        this.window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN)
        val orientation=resources.configuration.orientation
        var d=metricWindow.height()
        when(orientation){
            ORIENTATION_PORTRAIT->
                if (metricWindow.width()<= 650.0f) {
                    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                    orientationScreen=0
                }else{
                    //HABILITAR LUEGO

                   requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                    //    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                    orientationScreen=0
                }
            ORIENTATION_LANDSCAPE->
                if (metricWindow.height()<= 650.0f) {
                    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                    orientationScreen=0
                }else{
                    //    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

                    //HABILITAR LUEGO
                   requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                    orientationScreen=0
                }
        }


        if(android.os.Build.VERSION.SDK_INT<android.os.Build.VERSION_CODES.P){

            val broadcast=object: BroadcastReceiver() {
                override fun onReceive(p0: Context?, p1: Intent?) {
                    if(p0!=null){
                        verificarConexion(p0)
                    }
                }
            }
            val networkUtil= NetworkUtil(this)
            conexionActiva=networkUtil.statusConnection()
            nombreRedActual=networkUtil.nameConnection()

            val filter = IntentFilter(connectionChange)
            this.registerReceiver(broadcast,filter)
        }

        connectionValid.connectionStatus=this
        messageSlowConnect=MessageSlowConnect()
        messageBreakConnection=MessageBreakConnection()

    }
    private fun VerificaConexion(){
        if(verificaConexionBd){
           connectionValid.ValidConnectionTaks()
        }
    }



    override fun onRestart() {
        super.onRestart()
        Log.e("MARCA->","REINICIO")
        VerificaConexion()
    }
    fun DialogFallaConexion(){
        dialogConexionPedida= conexion_perdida()
        dialogConexionPedida?.show(this.supportFragmentManager,"")

    }


    private var nombreRedActual: String = ""

    fun verificarConexion(p0:Context?){
         GlobalScope.launch  {
            val networkUtil= NetworkUtil(p0)
            networkUtil.VerificarConexion()
            conexionActiva=networkUtil.statusConnection()
             tempNamerConnection=networkUtil.nameConnection()
            if(networkUtil.statusConnection()){
                nombreRedActual = tempNamerConnection
               launch(Dispatchers.Main){
                    recuperarConexion()
                }
            }else{
                tempNamerConnection=""
                try{
                    if(nombreRedActual.isNotEmpty() && tempNamerConnection.isEmpty()){
                       launch(Dispatchers.Main){
                            try{
                                if(p0!=null && mostrarConexion){
                                    DialogFallaConexion()
                                    nombreRedActual=""
                                    Log.e("Mostrar-> ","  SI ")
                                }else{

                                    Log.e("Mostrar-> ","  NO ")
                                }
                            }catch (f:Exception){
                                Log.e("Error",f.toString())
                            }
                        }
                    }
                }catch (f:Exception){
                    Log.e("Excepcion conn",f.toString())
                }
            }
        }
    }

    fun ShowNotificationNewOrder(){

        BottomDialog.Builder(this)
                .setTitle("Advertencia")
                .setContent("Mensaje de advertencia")
                .setPositiveText("Ok")
                .setPositiveBackgroundColor(R.color.colorPrimary)
                .setPositiveTextColorResource(android.R.color.white)
                .setCancelable(false)
                .show()

    }

    override fun onResume() {

        super.onResume()

    }


    fun recuperarConexion(){
    }

    override fun onStart() {

        if(android.os.Build.VERSION.SDK_INT<android.os.Build.VERSION_CODES.P) {
            mostrarConexion = true
            if (!conexionActiva) {
                DialogFallaConexion()
            }
        }
        super.onStart()

    }


    override fun onStop() {
        mostrarConexion=false
        super.onStop()
    }

    override fun ConnectionSlow() {

        messageSlowConnect?.show(supportFragmentManager,"")

    }

    override fun ConnectionBreak() {
        messageBreakConnection?.show(supportFragmentManager,"")

    }

}