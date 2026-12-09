package com.omarchdev.smartqsale.smartqsaleventas.AsyncTask;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;
import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA;
import static com.omarchdev.smartqsale.smartqsaleventas.Model.CiaTiendaKt.GetJsonCiaTiendaBase64x3;

import android.os.AsyncTask;

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Controlador.ControladorVariante;
import com.omarchdev.smartqsale.smartqsaleventas.Model.OpcionVariante;
import com.omarchdev.smartqsale.smartqsaleventas.Model.RespuestaExisVariante;
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio;
import com.omarchdev.smartqsale.smartqsaleventas.Model.ValorOpcionVariante;
import com.omarchdev.smartqsale.smartqsaleventas.Model.Variante;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProduct;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.CambiarEstadoVarianteRequestDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ConfiguracionVarianteResponseDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.GuardarValorVarianteRequestDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IVarianteRepo;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.OpcionVarianteRequestDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.ValorOpcionVarianteDto;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.VarianteDto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by OMAR CHH on 21/03/2018.
 */

public class AsyncVariantes {

    VariantesProduct variantesProduct;
    ListenerVariante listenerVariante;
    ConfigVariantes configVariantes;
    ListenerVerificarExisteVariante listenerVerificarExisteVariante;
    ControladorVariante controladorVariante;



    public void setListenerVerificarExisteVariante(ListenerVerificarExisteVariante listenerVerificarExisteVariante) {
        this.listenerVerificarExisteVariante = listenerVerificarExisteVariante;
    }

    public void setListenerVariante(ListenerVariante listenerVariante) {
        this.listenerVariante = listenerVariante;
    }

    public void setConfigVariantes(ConfigVariantes configVariantes) {
        this.configVariantes = configVariantes;
    }

    public void setVariantesProduct(VariantesProduct variantesProduct) {

        this.variantesProduct = variantesProduct;

    }

    public interface ListenerVariante {
        public void VariantesProducto(List<Variante> varianteList);

    }

    public interface ListenerVerificarExisteVariante {

        public void PermitirEliminar();

        public void NoPermitirEliminar(String mensaje);

    }

    public interface ConfigVariantes {

        public void ObtenerConfiguracionVariantes(mProduct product);

        public void ResultadoActualizarVariante(byte resultado);

        public void ResultadoEliminarVariante(byte resultado);

        public void GenerarVariantes(List<Variante> varianteList);

        public void ResultadoGuardarOpcion(OpcionVariante opcionVariante);

        public void ResultadoEliminarOpcion(byte respuesta);

        public void ResultadoGuardarValores(OpcionVariante opcionVariante);

        public void ActualizarEstadoVariante(byte respuesta);
    }

    public interface VariantesProduct {

        public void ValoresObtenidos(List<OpcionVariante> opcionVarianteList);
    }

    Retrofit retro = new Retrofit.Builder()
            .baseUrl(BASE_URL_API)
            .client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build();
    IVarianteRepo iVarianteRepo = retro.create(IVarianteRepo.class);
    String ciaCode = GetJsonCiaTiendaBase64x3();

    private List<Variante> mapVariantes(List<VarianteDto> dtos) {
        List<Variante> list = new ArrayList<>();
        if (dtos == null) return list;
        for (VarianteDto d : dtos) {
            Variante v = new Variante();
            v.setIdVariante(d.getIdVariante());
            v.setCodigoVariante(d.getCodigoVariante());
            v.setStockProducto(d.getStockProducto());
            v.setPrecioCompra(d.getPrecioCompra());
            v.setPrecioVenta(d.getPrecioVenta());
            v.setNombreVariante(d.getNombreVariante());
            v.setEstadoEliminado(d.getEstadoEliminado());
            v.setCodigoBarra(d.getCodigoBarra());
            v.setLista(d.getLista());
            v.setPVMultiple(d.getPVMultiple());
            list.add(v);
        }
        return list;
    }

    private OpcionVarianteRequestDto toOpcionDto(OpcionVariante o) {
        List<ValorOpcionVarianteDto> vals = new ArrayList<>();
        if (o.getListValores() != null) {
            for (ValorOpcionVariante v : o.getListValores()) {
                vals.add(new ValorOpcionVarianteDto(
                        v.getIdValor(),
                        v.getDescripcion() != null ? v.getDescripcion() : "",
                        v.getiNumItem(),
                        v.getNumItemPadre(),
                        v.getIdOpcionVariante(),
                        v.getIdProducto()
                ));
            }
        }
        return new OpcionVarianteRequestDto(
                o.getIdOpcionVariante(),
                o.getIdProduct(),
                o.getDescripcion() != null ? o.getDescripcion() : "",
                o.getiNumIntem(),
                o.getValores() != null ? o.getValores() : "",
                vals
        );
    }

    private OpcionVariante fromOpcionDto(OpcionVarianteRequestDto d) {
        OpcionVariante o = new OpcionVariante();
        o.setIdOpcionVariante(d.getIdOpcionVariante());
        o.setIdProduct(d.getIdProduct());
        o.setDescripcion(d.getDescripcion());
        o.setiNumIntem(d.getINumIntem());
        o.setValores(d.getValores());
        List<ValorOpcionVariante> vals = new ArrayList<>();
        if (d.getListValores() != null) {
            for (ValorOpcionVarianteDto vd : d.getListValores()) {
                ValorOpcionVariante v = new ValorOpcionVariante();
                v.setIdValor(vd.getIdValor());
                v.setDescripcion(vd.getDescripcion());
                v.setiNumItem(vd.getINumItem());
                v.setNumItemPadre(vd.getNumItemPadre());
                v.setIdOpcionVariante(vd.getIdOpcionVariante());
                v.setIdProducto(vd.getIdProducto());
                vals.add(v);
            }
        }
        o.setListValores(vals);
        return o;
    }

    public AsyncVariantes() {

        controladorVariante=new ControladorVariante();
    }

    public void GenerarVariantes(int idProduct) {

        new GenerarVariantes().execute(idProduct);
    }

    public void ActualizarVariantePorId(Variante variante) {
        new ActualizarVarianteId().execute(variante);
    }

    public void ObtenerConfigVariantes(int idProduct) {
        new GetConfigVariantes().execute(idProduct);
    }

    public void getVariantesProduct(int idProduct) {
        new GetVariantesProducto().execute(idProduct);
    }

    public void EliminarOpcion(OpcionVariante opcionVariante) {
        new EliminarOpcion().execute(opcionVariante);
    }

    public void ObtenerValoresVariante(int idProduct) {

        new GetOpcionesValores().execute(idProduct);

    }

    public void EliminarVariante(int idProduct) {

        new EliminarVariante().execute(idProduct);
    }

    public void GuardarOpcion(OpcionVariante opcionVariante) {

        new GuardarOpcion().execute(opcionVariante);
    }

    public void GuardarValorOpcion(OpcionVariante opcionVariante) {

        new GuardarValoresOpciones().execute(opcionVariante);
    }

    public void VerificarExisteVariante(int idProducto) {
        new VerificarExistenciaVariante().execute(idProducto);
    }

    public class VerificarExistenciaVariante extends AsyncTask<Integer, Void, RespuestaExisVariante> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected RespuestaExisVariante doInBackground(Integer... integers) {
            try {
                RespuestaExisVariante r = iVarianteRepo.VerificarExistenciaVariante(ciaCode, TIPO_CONSULTA, integers[0]).execute().body();
                if (r != null) return r;
            } catch (Exception e) {
                e.printStackTrace();
            }
            RespuestaExisVariante err = new RespuestaExisVariante();
            err.setPermitir(false);
            err.setMensaje("Existe un problema al eliminar las variantes. Verifique su conexión a internet.");
            return err;
        }

        @Override
        protected void onPostExecute(RespuestaExisVariante respuestaExisVariante) {
            super.onPostExecute(respuestaExisVariante);

            if (respuestaExisVariante.getPermitir()) {
                listenerVerificarExisteVariante.PermitirEliminar();
            } else {
                listenerVerificarExisteVariante.NoPermitirEliminar(respuestaExisVariante.getMensaje());
            }
        }
    }


    public void ActualizarEstadoVariante(mProduct product) {

        new ActualizarEstadoVariante().execute(product);
    }

    public class ActualizarEstadoVariante extends AsyncTask<mProduct, Void, Byte> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Byte doInBackground(mProduct... mProducts) {
            try {
                CambiarEstadoVarianteRequestDto req = new CambiarEstadoVarianteRequestDto(
                        mProducts[0].getIdProduct(), mProducts[0].isEstadoVariante());
                SolicitudEnvio<CambiarEstadoVarianteRequestDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, req, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                Byte res = iVarianteRepo.CambiarEstadoVariante(sol).execute().body();
                return res != null ? res : (byte) 99;
            } catch (Exception e) {
                e.printStackTrace();
                return 99;
            }
        }

        @Override
        protected void onPostExecute(Byte aByte) {
            super.onPostExecute(aByte);
            if (configVariantes != null) {
                configVariantes.ActualizarEstadoVariante(aByte);
            }

        }
    }

    public interface IActualizaValorOpcion {
        public void ActualizoValorOpcionExito();

        public void ErrorActulizoValorOpcion();

        public void ResultadoListaVariantes(List<Variante> resultado);
    }

    public IActualizaValorOpcion iActualizaValorOpcion;

    public void setiActualizaValorOpcion(IActualizaValorOpcion iActualizaValorOpcion) {
        this.iActualizaValorOpcion = iActualizaValorOpcion;
    }

    public void GuardarNuevoValorVariante(String valor, int idItem, int IdProduct) {
        ActualizarVariantes act = new ActualizarVariantes();
        act.setIdProduct(IdProduct);
        act.setValor(valor);
        act.setIdItem(idItem);
        act.execute();
    }

    private class ActualizarVariantes extends AsyncTask<Void, Void, List<Variante>> {

        public void setValor(String valor) {
            this.valor = valor;
        }

        public void setIdItem(int idItem) {
            this.idItem = idItem;
        }

        public void setNumItem(int numItem) {
            this.numItem = numItem;
        }

        public void setIdProduct(int idProduct) {
            IdProduct = idProduct;
        }

        String valor;
        int idItem;
        int numItem;
        int IdProduct;
        private int result;

        @Override
        protected List<Variante> doInBackground(Void... voids) {
            try {
                GuardarValorVarianteRequestDto req = new GuardarValorVarianteRequestDto(
                        IdProduct, idItem, valor != null ? valor : "");
                SolicitudEnvio<GuardarValorVarianteRequestDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, req, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                Integer r = iVarianteRepo.GuardarValorVariante(sol).execute().body();
                result = r != null ? r : 99;
                if (result == 100) {
                    SolicitudEnvio<Integer> solGen = new SolicitudEnvio<>(
                            ciaCode, TIPO_CONSULTA, IdProduct, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                    return mapVariantes(iVarianteRepo.GenerarVariantes(solGen).execute().body());
                }
            } catch (Exception e) {
                e.printStackTrace();
                result = 99;
            }
            return null;
        }

        @Override
        protected void onPostExecute(List<Variante> variantes) {
            super.onPostExecute(variantes);
            if (result == 100) {
                iActualizaValorOpcion.ActualizoValorOpcionExito();
                iActualizaValorOpcion.ResultadoListaVariantes(variantes);
            } else {
                iActualizaValorOpcion.ErrorActulizoValorOpcion();
            }
        }
    }

    private class GetConfigVariantes extends AsyncTask<Integer, Void, mProduct> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected mProduct doInBackground(Integer... integers) {
            try {
                ConfiguracionVarianteResponseDto dto = iVarianteRepo
                        .ObtenerConfiguracionVariante(ciaCode, TIPO_CONSULTA, integers[0])
                        .execute().body();
                if (dto == null) return null;
                mProduct p = new mProduct();
                p.setIdProduct(dto.getIdProduct());
                p.setEstadoVariante(dto.getEstadoVariante());
                List<OpcionVariante> ops = new ArrayList<>();
                for (OpcionVarianteRequestDto o : dto.getOpcionVarianteList()) {
                    ops.add(fromOpcionDto(o));
                }
                p.setOpcionVarianteList(ops);
                List<Variante> vars = mapVariantes(dto.getVarianteList());
                p.setVarianteList(vars);
                p.setNumVariantes(vars.size());
                return p;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(mProduct product) {
            super.onPostExecute(product);
            if (configVariantes != null) {
                configVariantes.ObtenerConfiguracionVariantes(product);
            }
        }
    }

    private class EliminarVariante extends AsyncTask<Integer, Void, Byte> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Byte doInBackground(Integer... integers) {
            try {
                SolicitudEnvio<Integer> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, integers[0], Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                Byte res = iVarianteRepo.EliminarVariante(sol).execute().body();
                return res != null ? res : (byte) 99;
            } catch (Exception e) {
                e.printStackTrace();
                return 99;
            }
        }

        @Override
        protected void onPostExecute(Byte aByte) {
            super.onPostExecute(aByte);
            if (configVariantes != null) {
                configVariantes.ResultadoEliminarVariante(aByte);
            }
        }
    }


    public class GuardarValoresOpciones extends AsyncTask<OpcionVariante, Void, OpcionVariante> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected OpcionVariante doInBackground(OpcionVariante... opcionVariantes) {
            try {
                SolicitudEnvio<OpcionVarianteRequestDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, toOpcionDto(opcionVariantes[0]),
                        Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                OpcionVarianteRequestDto res = iVarianteRepo.GuardarValoresOpciones(sol).execute().body();
                if (res != null) {
                    if (res.getIdProduct() == -1) {
                        OpcionVariante err = new OpcionVariante();
                        err.setIdProduct(-1);
                        return err;
                    }
                    return fromOpcionDto(res);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(OpcionVariante opcionVariante) {
            super.onPostExecute(opcionVariante);
            configVariantes.ResultadoGuardarValores(opcionVariante);
        }
    }

    public class EliminarOpcion extends AsyncTask<OpcionVariante, Void, Byte> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Byte doInBackground(OpcionVariante... opcionVariantes) {
            try {
                SolicitudEnvio<OpcionVarianteRequestDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, toOpcionDto(opcionVariantes[0]),
                        Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                Byte res = iVarianteRepo.EliminarOpcion(sol).execute().body();
                return res != null ? res : (byte) 99;
            } catch (Exception e) {
                e.printStackTrace();
                return 99;
            }
        }

        @Override
        protected void onPostExecute(Byte aByte) {
            super.onPostExecute(aByte);
            if (configVariantes != null) {
                configVariantes.ResultadoEliminarOpcion(aByte);
            }
        }
    }

    public class GuardarOpcion extends AsyncTask<OpcionVariante, Void, OpcionVariante> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }


        @Override
        protected OpcionVariante doInBackground(OpcionVariante... opcionVariantes) {
            try {
                SolicitudEnvio<OpcionVarianteRequestDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, toOpcionDto(opcionVariantes[0]),
                        Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                OpcionVarianteRequestDto res = iVarianteRepo.GuardarOpcionProductoVariante(sol).execute().body();
                if (res != null) return fromOpcionDto(res);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(OpcionVariante opcionVariante) {
            super.onPostExecute(opcionVariante);
            if (configVariantes != null) {
                configVariantes.ResultadoGuardarOpcion(opcionVariante);
            }
        }
    }

    public class GenerarVariantes extends AsyncTask<Integer, Void, List<Variante>> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected List<Variante> doInBackground(Integer... integers) {
            try {
                SolicitudEnvio<Integer> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, integers[0], Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                return mapVariantes(iVarianteRepo.GenerarVariantes(sol).execute().body());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(List<Variante> varianteList) {
            super.onPostExecute(varianteList);
            if (configVariantes != null) {
                configVariantes.GenerarVariantes(varianteList);

            }
        }
    }

    private class GetVariantesProducto extends AsyncTask<Integer, Void, List<Variante>> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected List<Variante> doInBackground(Integer... integers) {
            try {
                return mapVariantes(iVarianteRepo.GetVariantesProducto(ciaCode, TIPO_CONSULTA, integers[0]).execute().body());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(List<Variante> varianteList) {
            super.onPostExecute(varianteList);
            if (listenerVariante != null) {

                listenerVariante.VariantesProducto(varianteList);
            }
        }


    }

    private class GetOpcionesValores extends AsyncTask<Integer, Void, List<OpcionVariante>> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected List<OpcionVariante> doInBackground(Integer... integers) {
            return  controladorVariante.getOpcionesValores(integers[0]);
          //  return bdConnectionSql.getOpcionesValores(integers[0]);
        }

        @Override
        protected void onPostExecute(List<OpcionVariante> opcionVarianteList) {
            super.onPostExecute(opcionVarianteList);
            if (variantesProduct != null) {
                variantesProduct.ValoresObtenidos(opcionVarianteList);
            }
        }
    }

    private class ActualizarVarianteId extends AsyncTask<Variante, Void, Byte> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Byte doInBackground(Variante... variantes) {
            try {
                Variante v = variantes[0];
                VarianteDto dto = new VarianteDto(
                        v.getIdVariante(),
                        v.getCodigoVariante() != null ? v.getCodigoVariante() : "",
                        v.getStockProducto(),
                        v.getPrecioCompra() != null ? v.getPrecioCompra() : BigDecimal.ZERO,
                        v.getPrecioVenta() != null ? v.getPrecioVenta() : BigDecimal.ZERO,
                        v.getNombreVariante() != null ? v.getNombreVariante() : "",
                        v.getEstadoEliminado() != null ? v.getEstadoEliminado() : "",
                        v.getCodigoBarra() != null ? v.getCodigoBarra() : "",
                        v.getLista() != null ? v.getLista() : new ArrayList<>(),
                        v.isPVMultiple()
                );
                SolicitudEnvio<VarianteDto> sol = new SolicitudEnvio<>(
                        ciaCode, TIPO_CONSULTA, dto, Constantes.Terminal.idTerminal, Constantes.Usuario.idUsuario);
                Byte res = iVarianteRepo.ActualizarVariantePorId(sol).execute().body();
                return res != null ? res : (byte) 99;
            } catch (Exception e) {
                e.printStackTrace();
                return 99;
            }
        }

        @Override
        protected void onPostExecute(Byte aByte) {
            super.onPostExecute(aByte);
            if (configVariantes != null) {
                configVariantes.ResultadoActualizarVariante(aByte);
            }

        }
    }
}










