package com.omarchdev.smartqsale.smartqsaleventas.Controlador;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;
import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA;
import static com.omarchdev.smartqsale.smartqsaleventas.Model.CiaTiendaKt.GetJsonCiaTiendaBase64x3;

import android.util.Log;

import com.google.gson.Gson;
import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Model.EntregaPedidoInfo;
import com.omarchdev.smartqsale.smartqsaleventas.Model.GuardarCabeceraPedidoRequest;
import com.omarchdev.smartqsale.smartqsaleventas.Model.GuardarProductoDetallePedidoRequest;
import com.omarchdev.smartqsale.smartqsaleventas.Model.EstadoEntregaPedidoEnUso;
import com.omarchdev.smartqsale.smartqsaleventas.Model.EstadoPagoEnPedido;
import com.omarchdev.smartqsale.smartqsaleventas.Model.Pedido;
import com.omarchdev.smartqsale.smartqsaleventas.Model.PedidoCambioEstado;
import com.omarchdev.smartqsale.smartqsaleventas.Model.ProcessResult;
import com.omarchdev.smartqsale.smartqsaleventas.Model.ProductoEnVenta;
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mCabeceraPedido;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mCustomer;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mPagosEnVenta;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mVendedor;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPagoRepository;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IPedidoRespository;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by OMAR CHH on 07/11/2017.
 */

public class ControladorVentas {
    final String codeCia = GetJsonCiaTiendaBase64x3();

    Retrofit retro = new Retrofit.Builder().baseUrl(BASE_URL_API).client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()).build();
    IPedidoRespository iPedidoRespository = retro.create(IPedidoRespository.class);
    IPagoRepository iPagoRepository = retro.create(IPagoRepository.class);

    public ControladorVentas() {
    }

    public int verificarExistePedido() {
        try {
            Integer id = iPedidoRespository.VerificarExistePedido(
                    codeCia,
                    TIPO_CONSULTA,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            ).execute().body();
            return id != null ? id : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public Pedido getPedidoUltimoPedido() {
        try {
            Pedido p = iPedidoRespository.GetUltimoPedido(
                    codeCia,
                    TIPO_CONSULTA,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            ).execute().body();
            return p != null ? p : new Pedido();
        } catch (Exception e) {
            return new Pedido();
        }
    }

    public mCabeceraPedido getCabeceraUltimoPedido(int id) {
        mCabeceraPedido cabecera = null;
        try {
            Pedido p = ObtenerPedidoId(id, false);
            if (p != null && p.getCabeceraPedido() != null && p.getCabeceraPedido().getIdCabecera() != 0) {
                cabecera = p.getCabeceraPedido();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return cabecera;
    }

    public EntregaPedidoInfo GetEntregaPedidoInfo(int idPedido) {
        EntregaPedidoInfo entregaPedidoInfo = new EntregaPedidoInfo();
        try {
            Response<EntregaPedidoInfo> responseEntregaPedido = iPedidoRespository.GetDatoEntregaPedido(codeCia, TIPO_CONSULTA, idPedido).execute();
            if (responseEntregaPedido.code() == 200) {
                entregaPedidoInfo = responseEntregaPedido.body();
                //EntregaPedidoInfo entregaPedidoInfo=bdConnectionSql.GetDatoEntregaPedido(idPedido);
            } else {
                Log.d("Adver", "Error entrega pedido");
            }
        } catch (Exception ex) {
            ex.toString();
        }
        return entregaPedidoInfo;
    }

    public List<mPagosEnVenta> getPagosRealizadosDetallePedido(int idCabeceraPedido) {
        try{
           List<mPagosEnVenta> list= iPagoRepository.GetPagosPedido(codeCia,TIPO_CONSULTA,idCabeceraPedido).execute().body();
            return list;
        }catch (Exception ex){
            return new ArrayList<>();
        }
    }

    //Obtener pedido despues de dar click al boton recuperar pedido(Boton verde del item) del listado historial pedido
    public Pedido ObtenerPedidoId(int idPedido, boolean pagado) {
        try {
            Response<Pedido> responsePedido = iPedidoRespository.GetPedidoId(codeCia, TIPO_CONSULTA, idPedido, Constantes.ConfigTienda.idTipoZonaServicio, pagado).execute();
            Pedido pedido;
            if (responsePedido.code() == 200) {
                pedido = responsePedido.body();
            } else {
                pedido = new Pedido();
                pedido.getCabeceraPedido().setIdCabecera(0);
            }
            Response<List<mPagosEnVenta>> responsePagosVenta = iPagoRepository.GetPagosPedidoV3(codeCia, "2", idPedido).execute();
            List<mPagosEnVenta> pagosEnVentas = null;

            OkHttpClient client = Constantes.ConfiRetrofitTimeOut.okHttpClient;

            Request request = new Request.Builder()
                    .url("http://161.132.56.226:7001/api/Pedido/GetPagosRealizadosPedidoV3")
                    .get()
                    .addHeader("codeCia", codeCia)
                    .addHeader("tipoMovimiento", "2")
                    .addHeader("idPedido", String.valueOf( idPedido)  )
                    .build();

            String temp=  client.newCall(request).execute().body().string();
            List<mPagosEnVenta> listTemp= new ArrayList<>();
            JSONArray jsonArr = new JSONArray(temp);
            for (int i = 0; i < jsonArr.length(); i++)
            {
                JSONObject jsonObj = jsonArr.getJSONObject(i);
                mPagosEnVenta pago=new mPagosEnVenta();
                pago.setIdCabeceraPedido(jsonObj.getInt("idCabeceraPedido"));
                pago.setIdTipoPago(jsonObj.getInt("idTipoPago"));
                pago.setcTipoPago(jsonObj.getString("cTipoPago"));
                pago.setTipoPago(jsonObj.getString("tipoPago"));
                pago.setCantidadPagada(new BigDecimal(jsonObj.getDouble("cantidadPagada")));
                pago.setEsEfectivo(jsonObj.getBoolean("esEfectivo"));
                listTemp.add(pago);


            }



            if (responsePagosVenta.code() == 200) {
               // pagosEnVentas = responsePagosVenta.body();
                pagosEnVentas = listTemp;
            } else {
                pagosEnVentas=new ArrayList<>();
            }
            //      List<mPagosEnVenta> pagos= bdConnectionSql.getPagosRealizadosDetallePedido(idPedido);
            pedido.setPagosEnPedido((ArrayList<mPagosEnVenta>) pagosEnVentas);
            if (pedido.getIdEntregaPedido() != 0) {
                Response<EntregaPedidoInfo> responseEntregaPedido = iPedidoRespository.GetDatoEntregaPedido(codeCia, TIPO_CONSULTA, idPedido).execute();
                if (responseEntregaPedido.code() == 200) {
                    EntregaPedidoInfo entregaPedidoInfo = responseEntregaPedido.body();
                    //EntregaPedidoInfo entregaPedidoInfo=bdConnectionSql.GetDatoEntregaPedido(idPedido);
                    pedido.setEntregaPedidoInfo(entregaPedidoInfo);
                } else {
                    Log.d("Adver", "Error entrega pedido");
                }

                Response<List<EstadoPagoEnPedido>> responseEstadoFlujoPagoPedido = iPedidoRespository.GetEstadoFlujoPagoPedido(codeCia, "2", idPedido).execute();
                //   List<EstadoPagoEnPedido> listFlujoPagos=bdConnectionSql.GetEstadoFlujoPagoPedido(idPedido);
                List<EstadoPagoEnPedido> listFlujoPagos = new ArrayList<>();
                if (responseEstadoFlujoPagoPedido.code() == 200) {
                    listFlujoPagos = responseEstadoFlujoPagoPedido.body();
                } else {
                    Log.d("Adver", "Error obtener flujo pagos");
                }
                pedido.getFlujoPagoPedido().setListEstadoPago((ArrayList<EstadoPagoEnPedido>) listFlujoPagos);
                Response<List<EstadoEntregaPedidoEnUso>> responseEstadoEntregaPedidoEnUso = iPedidoRespository.GetEstadoFlujoPedido(codeCia, "2", idPedido).execute();
                //   List<EstadoEntregaPedidoEnUso> listEntrega=bdConnectionSql.GetEstadoFlujoPedido(idPedido);
                List<EstadoEntregaPedidoEnUso> listEntrega = new ArrayList<>();
                if (responseEstadoEntregaPedidoEnUso.code() == 200) {
                    listEntrega = responseEstadoEntregaPedidoEnUso.body();
                } else {
                    Log.d("Adver", "Error obtener flujo pedido");
                }
                pedido.getFlujoEntrega().setListEstadoEntregaPedido((ArrayList<EstadoEntregaPedidoEnUso>) listEntrega);
                // bdConnectionSql.GetDatoEntregaPedido(idPedido);

            }
            return pedido;
        } catch (IOException ex1) {
            ex1.printStackTrace();
            return new Pedido();
        } catch (Exception ex2) {
            return new Pedido();
        }

    }

    public List<ProductoEnVenta> getDetallePedidoId(int id) {
        try {
            Response<List<ProductoEnVenta>> response = iPedidoRespository.GetDetallePedidoId(codeCia, TIPO_CONSULTA, id).execute();
            if (response.isSuccessful() && response.body() != null) {
                List<ProductoEnVenta> list = response.body();
                for (int i = 0; i < list.size(); i++) {
                    list.get(i).ConvierteFechaJSON();
                }
                return list;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    /*  public int CambiarEstadoPedido(int idCabeceraPedido, String identificador, String observacion, String identificador2, String fechaEntrega) {

          return bdConnectionSql.ModificarEstadoPedido(idCabeceraPedido, identificador, observacion,
                  mCabeceraPedido.EstadoPedido.R.toString(), identificador2, fechaEntrega);

      }
  */
    public int CambiarEstadoPedidoSuspender(int idCabeceraPedido) {
        SolicitudEnvio<Integer> solicitudEnvio = new SolicitudEnvio<>(codeCia,
                "2", idCabeceraPedido,
                Constantes.Terminal.idTerminal,
                Constantes.Usuario.idUsuario);
        int code = 0;
        try {
            ProcessResult<Integer> result = iPedidoRespository.AnularPedido(solicitudEnvio).execute().body();
            code = result.getCodeResult();
        } catch (IOException e) {
            code = 0;
        } catch (Exception ex) {
            code = 0;
        }
        return code;

    }

    public boolean CambioPedidoActualPorReservado(int idPedidoActual, int idPedidoRecuperar) {
        PedidoCambioEstado pedidoCambioEstado = new PedidoCambioEstado(idPedidoActual, idPedidoRecuperar);

        SolicitudEnvio<PedidoCambioEstado> solicitudEnvio = new SolicitudEnvio<>(codeCia,
                "2", pedidoCambioEstado,
                Constantes.Terminal.idTerminal,
                Constantes.Usuario.idUsuario);

        boolean exito = false;
        try {
            Response<Boolean> response = iPedidoRespository.CambioPedidoActualPorReservado(solicitudEnvio).execute();
            if (response.isSuccessful() && Boolean.TRUE.equals(response.body())) {
                exito = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exito;
    }
    @Deprecated
    public int CambiarEstadoPedidoTemporal(int idCabeceraPedido) {
        return CambiarEstadoPedidoSuspender(idCabeceraPedido);
    }
    @Deprecated
    public mCabeceraPedido ObtenerNuevoPedido() {
        mCabeceraPedido c = new mCabeceraPedido();
        c.setIdCabecera(GenerarNuevoPedido());
        return c;
    }

    @Deprecated
    public int GenerarNuevoPedido() {
        try {
            SolicitudEnvio<Integer> sol = new SolicitudEnvio<>(
                    codeCia,
                    TIPO_CONSULTA,
                    0,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            );
            Integer id = iPedidoRespository.GenerarNuevoPedido(sol).execute().body();
            return id != null ? id : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public int GuardarValorVenta(int id, mCabeceraPedido cabeceraPedido) {
        return 0;
    }


    public void GuardarCabeceraPedido(int id, mVendedor vendedor, mCustomer customer) {
        try {
            GuardarCabeceraPedidoRequest req = new GuardarCabeceraPedidoRequest(
                    id,
                    vendedor != null ? vendedor.getIdVendedor() : 0,
                    vendedor != null && vendedor.getPrimerNombre() != null ? vendedor.getPrimerNombre() : "",
                    customer != null ? customer.getiId() : 0,
                    customer != null && customer.getcName() != null ? customer.getcName() : "",
                    customer != null ? customer.getIdTipoDocSunat() : 0,
                    customer != null && customer.getNumeroRuc() != null ? customer.getNumeroRuc() : "",
                    customer != null && customer.getcDireccion() != null ? customer.getcDireccion() : "",
                    customer != null ? customer.getIdTipoDocumento() : 0
            );
            SolicitudEnvio<GuardarCabeceraPedidoRequest> sol = new SolicitudEnvio<>(
                    codeCia,
                    TIPO_CONSULTA,
                    req,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            );
            iPedidoRespository.GuardarCabeceraPedido(sol).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void GuardarProductoDetallePedido(int idCabecera, ProductoEnVenta productoEnVenta, char c) {
        try {
            GuardarProductoDetallePedidoRequest req = new GuardarProductoDetallePedidoRequest(
                    idCabecera,
                    productoEnVenta.getItemNum(),
                    productoEnVenta.getIdProducto(),
                    productoEnVenta.getProductName() != null ? productoEnVenta.getProductName() : "",
                    Math.round(productoEnVenta.getCantidad()),
                    productoEnVenta.getPrecioOriginal(),
                    productoEnVenta.getPrecioVentaFinal(),
                    String.valueOf(c)
            );
            SolicitudEnvio<GuardarProductoDetallePedidoRequest> sol = new SolicitudEnvio<>(
                    codeCia,
                    TIPO_CONSULTA,
                    req,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            );
            iPedidoRespository.GuardarProductoDetallePedido(sol).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EditarCantidadProducto(int idCabeceraDetella, int idDetallePedido, float cantidad) {
        //  bdConnectionSql.EditarCantidadProducto(idCabeceraDetella,idDetallePedido,cantidad);
    }


    public boolean GetEstadoPedido(int id) {
        try {
            return iPedidoRespository.GetEstadoPedido(codeCia, "2", id).execute().body();
        } catch (IOException e) {
            return false;
        }
    }

    public List<mCabeceraPedido> getListaPedidosReserva(int id, int fechaInicio, int fechaFinal, String tipo, String nroPedido) {

        try {
            return iPedidoRespository.
                    GetPedidosReserva(codeCia, "2", fechaInicio, fechaFinal, Constantes.ConfigTienda.idTipoZonaServicio, tipo, nroPedido, id).execute().body();
        } catch (IOException e) {
            return new ArrayList<>();
        }
        //      return bdConnectionSql.ObtenerCabecerasPedidos(fechaInicio, fechaFinal, id,tipo,nroPedido);
    }


}
