package com.omarchdev.smartqsale.smartqsaleventas.Controlador;

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Model.SolicitudEnvio;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mCustomer;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IClienteRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;
import static com.omarchdev.smartqsale.smartqsaleventas.Model.CiaTiendaKt.GetJsonCiaTiendaBase64x3;

/**
 * Created by OMAR CHH on 06/12/2017.
 */

public class ControladorCliente {

    final String codeCia=GetJsonCiaTiendaBase64x3();
    Retrofit retro = new Retrofit.Builder().baseUrl(BASE_URL_API).client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()).build();
    IClienteRepository iClienteRepository= retro.create(IClienteRepository.class);
    public byte InsertarCliente(mCustomer cliente) {
        cliente.setiId(0);
        return EditarClienteId(cliente);
    }


    public byte EditarClienteId(mCustomer cliente){
        try {
            SolicitudEnvio<mCustomer> sol = new SolicitudEnvio<>(
                    codeCia,
                    Constantes.BASECONN.TIPO_CONSULTA,
                    cliente,
                    Constantes.Terminal.idTerminal,
                    Constantes.Usuario.idUsuario
            );
            Integer res = iClienteRepository.EditaCliente(sol).execute().body();
            return res != null ? res.byteValue() : (byte) 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void EditarCliente(mCustomer cliente) {
        EditarClienteId(cliente);
    }


    public List<mCustomer> getClienteNombreApellido(String Parametro, String Control1, String Control2) {

        List<mCustomer> listResult=new ArrayList<>();
        try {
            listResult=iClienteRepository.GetClientePedido("2",codeCia,Parametro).execute().body();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return listResult;
    }


    public List<mCustomer> getAllCliente() {
        List<mCustomer> listResult=new ArrayList<>();
        try {
            listResult=iClienteRepository.GetClientePedido("2",codeCia,"").execute().body();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return listResult;
    }
}
