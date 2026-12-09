package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;

import android.content.Context;
import android.os.AsyncTask;

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorProcesoCargar;
import com.omarchdev.smartqsale.smartqsaleventas.Model.ResultRegisterUser;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mTipoTienda;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mUsuario;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ILoginRepository;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.RegistroEmpresaRequestDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ResultRegisterUserDto;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by OMAR CHH on 09/05/2018.
 */

public class AsyncRegistroUsuario {


    ObtenerSegmento obtenerSegmento;
    ListenerSegmentos listenerSegmentos;
    RegistroUsuario registroUsuario;
    Context context;
    ControladorProcesoCargar c;
    Retrofit retro = new Retrofit.Builder()
            .baseUrl(BASE_URL_API)
            .client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build();
    ILoginRepository iLoginRepository = retro.create(ILoginRepository.class);

    public void setiEstadoRegistroUsuario(IEstadoRegistroUsuario iEstadoRegistroUsuario) {
        this.iEstadoRegistroUsuario = iEstadoRegistroUsuario;
    }

    IEstadoRegistroUsuario iEstadoRegistroUsuario;

    public void setListenerSegmentos(ListenerSegmentos listenerSegmentos){

        this.listenerSegmentos=listenerSegmentos;

    }
    public void setContext(Context context){
        this.context=context;
        c=new ControladorProcesoCargar(context);
    }

    public interface ListenerSegmentos{

        public void ResultadoSegmentos(List<mTipoTienda> tipoTiendas);
        public void ResultadoRegistrarUsuario(String respuesta);

    }

    public AsyncRegistroUsuario() {

        obtenerSegmento=new ObtenerSegmento();
    }


    public void CancelarObtenerSegmentos(){
        if(obtenerSegmento!=null){
            obtenerSegmento.cancel(true);
        }
    }
    public void ObtenerSegmentos(){
          obtenerSegmento.execute();



    }
    public class ObtenerSegmento extends AsyncTask<Void,Void,List<mTipoTienda>> {

        @Override
        protected List<mTipoTienda> doInBackground(Void... voids) {
            try {
                List<mTipoTienda> list = iLoginRepository.ObtenerTiposTienda().execute().body();
                return list != null ? list : new ArrayList<>();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(List<mTipoTienda> mTipoTiendas) {
            super.onPostExecute(mTipoTiendas);
            listenerSegmentos.ResultadoSegmentos(mTipoTiendas);
        }
    }

    public void RegistrarUsuario(mUsuario usuario){
      /*  registroUsuario=new RegistroUsuario();
        registroUsuario.execute(usuario);*/
        new RegistroUsuarioV2().execute(usuario);
    }

    public interface IEstadoRegistroUsuario{

        public void RegistroExitoso();
        public void ErrorRegistro(String mensaje);
    }

    public class RegistroUsuarioV2 extends AsyncTask<mUsuario,Void, ResultRegisterUser>{

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            c.IniciarDialogCarga("Registrando nueva compañia");
        }

        @Override
        protected ResultRegisterUser doInBackground(mUsuario... mUsuarios) {
            try {
                mUsuario u = mUsuarios[0];
                RegistroEmpresaRequestDto req = new RegistroEmpresaRequestDto(
                        u.getNombreUsuario() != null ? u.getNombreUsuario() : "",
                        u.getNombreTienda() != null ? u.getNombreTienda() : "",
                        u.getEmail() != null ? u.getEmail() : "",
                        u.getContrasena() != null ? u.getContrasena() : "",
                        u.getTelefono() != null ? u.getTelefono() : "",
                        u.getIdSegmento(),
                        u.getcDireccion() != null ? u.getcDireccion() : "",
                        u.getcNumRuc() != null ? u.getcNumRuc() : ""
                );
                ResultRegisterUserDto res = iLoginRepository.RegistrarEmpresaV2(req).execute().body();
                if (res != null) {
                    return new ResultRegisterUser(res.getCode(), res.getMessage());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ResultRegisterUser(0, "Error al conectarse para registrar");
        }

        @Override
        protected void onPostExecute(ResultRegisterUser resultRegisterUser) {
            super.onPostExecute(resultRegisterUser);
            c.FinalizarDialogCarga();
            switch (resultRegisterUser.getCode()){
                case 200:
                    iEstadoRegistroUsuario.RegistroExitoso();
                    break;

                default:
                    iEstadoRegistroUsuario.ErrorRegistro(resultRegisterUser.getMessage());
                    break;

            }
        }
    }
    public class RegistroUsuario extends AsyncTask<mUsuario,Void,String> {


        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            c.IniciarDialogCarga("Registrando nueva compañia");
        }

        @Override
        protected String doInBackground(mUsuario... mUsuarios) {
            try {
                mUsuario u = mUsuarios[0];
                RegistroEmpresaRequestDto req = new RegistroEmpresaRequestDto(
                        u.getNombreUsuario() != null ? u.getNombreUsuario() : "",
                        u.getNombreTienda() != null ? u.getNombreTienda() : "",
                        u.getEmail() != null ? u.getEmail() : "",
                        u.getContrasena() != null ? u.getContrasena() : "",
                        u.getTelefono() != null ? u.getTelefono() : "",
                        u.getIdSegmento(),
                        u.getcDireccion() != null ? u.getcDireccion() : "",
                        u.getcNumRuc() != null ? u.getcNumRuc() : ""
                );
                String res = iLoginRepository.RegistrarEmpresa(req).execute().body();
                return res != null ? res : "1";
            } catch (Exception e) {
                e.printStackTrace();
                return "1";
            }
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            c.FinalizarDialogCarga();
            listenerSegmentos.ResultadoRegistrarUsuario(s);
        }
    }
}
