package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask

import android.os.Handler
import android.os.Looper
import com.omarchdev.smartqsale.smartqsaleventas.API.ApiConn
import com.omarchdev.smartqsale.smartqsaleventas.Activitys.MyAppBase
import com.omarchdev.smartqsale.smartqsaleventas.ConexionBd.DbHelper
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.SesionUsuario
import com.omarchdev.smartqsale.smartqsaleventas.Model.UrlAccess
import com.omarchdev.smartqsale.smartqsaleventas.Model.mDocPago
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTienda
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoDocumento
import com.omarchdev.smartqsale.smartqsaleventas.Repository.CredencialUsuarioDto
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ILoginRepository
import com.omarchdev.smartqsale.smartqsaleventas.Repository.LogPinV2RequestDto
import com.omarchdev.smartqsale.smartqsaleventas.Repository.LogPinV2ResponseDto
import com.omarchdev.smartqsale.smartqsaleventas.Repository.LogUserResultDto
import com.omarchdev.smartqsale.smartqsaleventas.Repository.applyConfigEmpresaToConstantes
import com.omarchdev.smartqsale.smartqsaleventas.Repository.applyTiposAtencionToConstantes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.simple.JSONArray
import org.json.simple.JSONObject
import org.json.simple.parser.JSONParser
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class AsyncLogUser() {


    var resultLogPrincipal:ResultLogPrincipal?=null
    var resultFistLogin:ResultFirstLogin?=null
    val sesionUsuario=SesionUsuario()
    val apiConn= ApiConn()

    interface ResultFirstLogin{

        fun LogExitoFirst()
        fun LogErrorFirst(mensaje:String)

    }
    interface ResultLogPrincipal{

        fun LogExito()
        fun LogError(mensaje:String)
    }

     var resultLogPin:ResultLogPin?=null
     interface ResultLogPin{

         fun PinLogExito()
         fun PinLogExitoAccesoDirecto()
         fun PinLogError(mensaje:String)

     }

    interface IStarConnection{

        fun IngresarApp()
        fun ErrorConexion(mensaje:String)
        fun Actualizar(link:String,name:String,extend:String,mensaje:String)

    }

    var iStarConnection:IStarConnection?=null
    // Primera funcion para crear las conexiones
    fun StartSERVICEAPP(version:Int,packageName: String){

        apiConn.GetConnInit()
        apiConn.interfaceApiConnStart=object:ApiConn.InterfaceApiConnStart{
            override fun ReceivedStringConn(connString: String) {
                Constantes.UrlConnectionCreate.urlConnection=connString.replace(" ","")
                iStarConnection?.IngresarApp()
            }

            override fun ConnInitError() {
                iStarConnection?.ErrorConexion("Existe un inconveniente al conectar la apliación.Intente en otro momento")
            }

        }
        /*
         GlobalScope.launch  {
            var resultConnection= BdConnectionSql.getSinglentonInstance().StarApp(version,packageName)
           launch(Dispatchers.Main){
                when( resultConnection.codeResult)
                {
                     200->{
                        Constantes.bdConstantesCreate.url =resultConnection.host
                        Constantes.bdConstantesCreate.db = resultConnection.base
                        Constantes.bdConstantesCreate.user = resultConnection.user
                        Constantes.bdConstantesCreate.password = resultConnection.connp
                        Constantes.UrlConnectionCreate.urlConnection = "jdbc:jtds:sqlserver://" + Constantes.bdConstantesCreate.url +
                                ";databaseName=" + Constantes.bdConstantesCreate.db + ";user=" + Constantes.bdConstantesCreate.user +
                                ";password=" + Constantes.bdConstantesCreate.password + ";"
                            iStarConnection?.IngresarApp()
                    }
                    100->{
                        iStarConnection?.Actualizar(resultConnection.link,resultConnection.name,resultConnection.extend,resultConnection.messageResult)
                    }
                    99->{
                        iStarConnection?.ErrorConexion(resultConnection.messageResult)
                    }
                }
            }
        }
        */
    }


    fun FirstLogUser(user:String,pass:String){


         GlobalScope.launch {

        }

    }


    private val loginRepo = Retrofit.Builder()
        .baseUrl(Constantes.BASECONN.BASE_URL_API)
        .client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ILoginRepository::class.java)

    private fun applyLogEmpresaResult(logUser: LogUserResultDto) {
        Constantes.Tiendas.tiendaList.clear()
        logUser.tiendas.forEach { t ->
            Constantes.Tiendas.tiendaList.add(mTienda().apply {
                idTienda = t.idTienda
                nombreTienda = t.nombreTienda
            })
        }
        Constantes.Licencia.idLicencia = logUser.idLincencia
        Constantes.Empresa.idEmpresa = logUser.idCompany
        Constantes.Empresa.nombreTienda = logUser.nombreComercial
        Constantes.Empresa.NumRuc = logUser.numRuc
        Constantes.Empresa.Razon_Social = logUser.razonSocial
        Constantes.Empresa.cDireccion = logUser.direccion
        Constantes.Tienda.NumTiendas = logUser.numTiendas
    }

    private fun applyLogPinV2Result(r: LogPinV2ResponseDto, reingreso: Boolean) {
        if (r.code == 100.toByte()) {
            Constantes.Usuario.idUsuario = r.idUsuario
            Constantes.Empresa.nombrePropietario = r.nombrePropietario
            Constantes.Usuario.esAdministrador = r.esAdministrador
            Constantes.Terminal.idTerminal = r.idTerminal
            applyTiposAtencionToConstantes(r.tiposAtencion)
            if (!reingreso && r.permisos.isNotEmpty()) {
                val ctx = MyAppBase.appContext
                if (ctx != null) {
                    val helper = DbHelper(ctx)
                    helper.DeleteAccesoRolAcceso()
                    r.permisos.forEach { perm ->
                        helper.InsertRolAcceso(perm.idProceso, perm.acceso)
                    }
                }
            }
            if (r.tiposDocumento.isNotEmpty()) {
                Constantes.TiposDocumentoId.listadoDocumentos = r.tiposDocumento.map { d ->
                    mTipoDocumento().apply {
                        idTipoDocumento = d.idTipoDocumento
                        idDocSunat = d.idDocSunat
                        cDescripcionCorta = d.cDescripcionCorta
                        bVerificarDireccion = d.bVerificarDireccion
                        longitudNumeroDoc = d.longitudNumeroDoc
                        denominacionNumero = d.denominacionNumero
                        denominacionCliente = d.denominacionCliente
                        verificaRuc = d.verificaRuc
                    }
                }
            }
            if (r.tiposDocPago.isNotEmpty()) {
                Constantes.TiposDocPago.listaTipoDocPago = r.tiposDocPago.map { p ->
                    mDocPago().apply {
                        idDoc = p.idDoc
                        idEnvio = p.idEnvio
                        cDescripcion = p.cDescripcion
                        generaDocPago = p.generaDocPago
                    }
                }
            }
            if (r.serviceJson.isNotBlank()) {
                try {
                    val parser = JSONParser()
                    val jsonA = parser.parse(r.serviceJson) as JSONArray
                    val lista = ArrayList<UrlAccess>()
                    for (item in jsonA) {
                        val jsonO = parser.parse(item.toString()) as JSONObject
                        val u = UrlAccess()
                        u.codeUrl = jsonO["Code"].toString()
                        u.descripcion = jsonO["Descripcion"].toString()
                        u.url = jsonO["cURL"].toString()
                        lista.add(u)
                    }
                    Constantes.Links.links = lista
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            if (!r.esAdministrador || r.accesoDirecto) {
                Constantes.Tienda.idTienda = r.idTienda
                Constantes.Tienda.nombreTienda = r.nombreTienda
                Constantes.Tienda.esPrincipal = r.esPrincipal
                Constantes.TokenFactura.tokenEnvio = r.tokenEnvio
                Constantes.TokenFactura.rutaApi = r.rutaApi
                Constantes.TokenFactura.tokenP2 = r.tokenP2
                applyConfigEmpresaToConstantes(r.configEmpresa)
            }
        }
    }

    fun LogEmpresa(user:String,pass:String){
         GlobalScope.launch  {
            val logUser = try {
                loginRepo.LoginEmpresaConnection(CredencialUsuarioDto(user, pass)).execute().body()
                    ?: LogUserResultDto(codeResult = 99, mensajeResult = "Error de conexión")
            } catch (e: Exception) {
                e.printStackTrace()
                LogUserResultDto(codeResult = 99, mensajeResult = "Error de conexión")
            }
            if (logUser.codeResult == 200) {
                applyLogEmpresaResult(logUser)
            }
           launch(Dispatchers.Main){
                if(logUser.codeResult==200){
                    resultLogPrincipal?.LogExito()
                }else{
                    resultLogPrincipal?.LogError(logUser.mensajeResult)
                }
            }
        }
    }

    fun PrimerLog(email:String,pass: String,pin:String,imei:String,marca:String,modelo:String,versionAndroid:String,idUser:Int=0,permitirReingreso:Boolean=false){
         GlobalScope.launch  {
            val logUser = try {
                loginRepo.LoginEmpresaConnection(CredencialUsuarioDto(email, pass)).execute().body()
                    ?: LogUserResultDto(codeResult = 99)
            } catch (e: Exception) {
                e.printStackTrace()
                LogUserResultDto(codeResult = 99)
            }
            if (logUser.codeResult == 200) {
                applyLogEmpresaResult(logUser)
                val firstTienda = Constantes.Tiendas.tiendaList.firstOrNull()
                val r = try {
                    loginRepo.LogPinUserV2(
                        LogPinV2RequestDto(
                            idCompany = Constantes.Empresa.idEmpresa,
                            pinUser = pin,
                            imei = imei,
                            marcaTerminal = marca,
                            modeloTerminal = modelo,
                            versionAndroid = versionAndroid,
                            idUser = idUser,
                            reingreso = permitirReingreso,
                            numTiendas = Constantes.Tienda.NumTiendas,
                            defaultTiendaId = firstTienda?.idTienda ?: 0,
                            defaultTiendaNombre = firstTienda?.nombreTienda ?: ""
                        )
                    ).execute().body() ?: LogPinV2ResponseDto(code = 99)
                } catch (e: Exception) {
                    e.printStackTrace()
                    LogPinV2ResponseDto(code = 99)
                }
                applyLogPinV2Result(r, permitirReingreso)

               launch(Dispatchers.Main){
                    if(r.code==100.toByte()){
                            resultFistLogin?.LogExitoFirst()

                    }else{
                            resultFistLogin?.LogErrorFirst("Error al ingresar")
                    }
                }
            }
        }
    }

    fun LogPin(pin:String,imei:String,marca:String,modelo:String,versionAndroid:String,idUser:Int=0,permitirReingreso:Boolean=false){
        GlobalScope.launch {
            val firstTienda = Constantes.Tiendas.tiendaList.firstOrNull()
            val r = try {
                loginRepo.LogPinUserV2(
                    LogPinV2RequestDto(
                        idCompany = Constantes.Empresa.idEmpresa,
                        pinUser = pin,
                        imei = imei,
                        marcaTerminal = marca,
                        modeloTerminal = modelo,
                        versionAndroid = versionAndroid,
                        idUser = idUser,
                        reingreso = permitirReingreso,
                        numTiendas = Constantes.Tienda.NumTiendas,
                        defaultTiendaId = firstTienda?.idTienda ?: 0,
                        defaultTiendaNombre = firstTienda?.nombreTienda ?: ""
                    )
                ).execute().body() ?: LogPinV2ResponseDto(code = 99, messageResult = "Error de conexión")
            } catch (e: Exception) {
                e.printStackTrace()
                LogPinV2ResponseDto(code = 99, messageResult = "Error de conexión")
            }
            applyLogPinV2Result(r, permitirReingreso)
           launch(Dispatchers.Main){
                   if(r.code==100.toByte()){
                       if(!r.accesoDirecto){
                           resultLogPin?.PinLogExito()
                       }else{
                           resultLogPin?.PinLogExitoAccesoDirecto()
                       }
                   }else{
                       resultLogPin?.PinLogError(r.messageResult)
                   }
            }
        }
    }

}
