package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;
import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA;
import static com.omarchdev.smartqsale.smartqsaleventas.Model.CiaTiendaKt.GetJsonCiaTiendaBase64x3;

import android.os.AsyncTask;

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Model.ActualizarRolProcesoRequest;
import com.omarchdev.smartqsale.smartqsaleventas.Model.GuardarCambiosRolProcesoRequest;
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProcesoRol;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mRol;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IUsuarioRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AsyncRoles {

    private final String codeCia = GetJsonCiaTiendaBase64x3();
    private final IUsuarioRepository iUsuarioRepository = new Retrofit.Builder()
            .baseUrl(BASE_URL_API)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IUsuarioRepository.class);

    ListenerRoles listenerRoles;

    public void setListenerRoles(ListenerRoles listenerRoles){
        this.listenerRoles=listenerRoles;
    }
    public interface ListenerRoles{

        public void RolesObtenidos(List<mRol> mRolList);
        public void ErrorObtenerRoles();

    }


    public void ObtenerRoles(){
            new ObtenerRoles().execute();
    }

    private class ObtenerRoles extends AsyncTask<Void,Void,List<mRol>>{

        @Override
        protected List<mRol> doInBackground(Void... voids) {
            try {
                List<mRol> list = iUsuarioRepository.ObtenerRoles().execute().body();
                if (list != null) {
                    return list;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            List<mRol> err = new ArrayList<>();
            mRol mRol = new mRol();
            mRol.setIdRol(-99);
            err.add(mRol);
            return err;
        }

        @Override
        protected void onPostExecute(List<mRol> mRolList) {
            super.onPostExecute(mRolList);
            if(listenerRoles!=null){
                if(mRolList.size()>0){
                    listenerRoles.RolesObtenidos(mRolList);
                }else if(mRolList.size()==0){
                    listenerRoles.ErrorObtenerRoles();
                }

            }
        }
    }

    ListenerConfigProcesoRol listenerConfigProcesoRol;

    public void setListenerConfigProcesoRol(ListenerConfigProcesoRol listenerConfigProcesoRol){
        this.listenerConfigProcesoRol=listenerConfigProcesoRol;
    }

    public interface ListenerConfigProcesoRol{
        public void ProcesosRolObtenidos(List<mProcesoRol> procesoRols);
        public void ErrorObtenerProcesos();
    }

    //public boolean ActualizarRolProceso(int idProceso,boolean estado)
    public void ActualizarRolProceso(int idProceso,boolean estado){
        ActualizarRolProceso act=new ActualizarRolProceso();
        act.setLpermitir(estado);
        act.setIdEstado(idProceso);
        act.execute();
    }
    private class ActualizarRolProceso extends AsyncTask<Integer,Void,Integer>{

        public boolean lpermitir;
        public int idEstado;

        public void setLpermitir(boolean lpermitir){
            this.lpermitir=lpermitir;

        }

        public void setIdEstado(int idEstado){
            this.idEstado=idEstado;
        }



        @Override
        protected Integer doInBackground(Integer... integers) {
            try {
                iUsuarioRepository.ActualizarRolProceso(new ActualizarRolProcesoRequest(idEstado, lpermitir)).execute();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return 1;
        }
        @Override
        protected void onPostExecute(Integer dato) {

        }
    }


    public void ObtenerProcesosRol(int idRol){
        new ObtenerProcesosRol().execute(idRol);
    }
    private class ObtenerProcesosRol extends AsyncTask<Integer,Void,List<mProcesoRol>>{
        @Override
        protected List<mProcesoRol> doInBackground(Integer... integers) {
            try {
                return iUsuarioRepository.ObtenerProcesosRol(Constantes.Empresa.idEmpresa, integers[0]).execute().body();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        @Override
        protected void onPostExecute(List<mProcesoRol> mProcesoRols) {
            super.onPostExecute(mProcesoRols);
            if(listenerConfigProcesoRol!=null){
                if(mProcesoRols!=null){
                    listenerConfigProcesoRol.ProcesosRolObtenidos(mProcesoRols);
                }else{
                    listenerConfigProcesoRol.ErrorObtenerProcesos();
                }
            }
        }
    }

    ListenerGuardarProcesos listenerGuardarProcesos;
    public void setListenerGuardarProcesos(ListenerGuardarProcesos listenerGuardarProcesos){
        this.listenerGuardarProcesos=listenerGuardarProcesos;
    }

    public interface ListenerGuardarProcesos{

        public void ExitoGuardar();
        public void ErrorConnection();
        public void ErrorGuardar();
        public void FinGuardar();

    }

    public void GuardarEstadosProcesoRol(int idRol,List<mProcesoRol> rolList){
            GuardarEstadosProcesoRol obj=new GuardarEstadosProcesoRol();
            obj.setRolList(rolList);
            obj.execute(idRol);
    }

    private class GuardarEstadosProcesoRol extends AsyncTask<Integer,Void,Byte>{

        List<mProcesoRol> rolList;

        public void setRolList(List<mProcesoRol> rolList) {
            this.rolList = rolList;
        }

        @Override
        protected Byte doInBackground(Integer... integers) {
            try {
                GuardarCambiosRolProcesoRequest req = new GuardarCambiosRolProcesoRequest(integers[0], rolList);
                SolicitudEnvio<GuardarCambiosRolProcesoRequest> sol = new SolicitudEnvio<>(
                        codeCia,
                        TIPO_CONSULTA,
                        req,
                        Constantes.Terminal.idTerminal,
                        Constantes.Usuario.idUsuario
                );
                Byte res = iUsuarioRepository.GuardarCambiosRolProceso(sol).execute().body();
                return res != null ? res : (byte) 99;
            } catch (Exception e) {
                e.printStackTrace();
                return (byte) 99;
            }
        }

        @Override
        protected void onPostExecute(Byte aByte) {
            super.onPostExecute(aByte);
            if(listenerGuardarProcesos!=null){
                listenerGuardarProcesos.FinGuardar();
                if(aByte==100){
                    listenerGuardarProcesos.ExitoGuardar();
                }else if(aByte==99){
                    listenerGuardarProcesos.ErrorGuardar();
                }else if(aByte==98){
                    listenerGuardarProcesos.ErrorConnection();
                }
            }
        }
    }

}
