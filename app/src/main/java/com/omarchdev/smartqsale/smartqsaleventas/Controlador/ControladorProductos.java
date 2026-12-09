package com.omarchdev.smartqsale.smartqsaleventas.Controlador;

import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.BASE_URL_API;
import static com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes.BASECONN.TIPO_CONSULTA;
import static com.omarchdev.smartqsale.smartqsaleventas.Model.CiaTiendaKt.GetJsonCiaTiendaBase64x3;

import android.content.Context;

import com.omarchdev.smartqsale.smartqsaleventas.Constantes.Constantes;
import com.omarchdev.smartqsale.smartqsaleventas.Model.mProduct;
import com.omarchdev.smartqsale.smartqsaleventas.Repository.IProductoRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by OMAR CHH on 05/10/2017.
 */

public class ControladorProductos   {

    private final String codeCia = GetJsonCiaTiendaBase64x3();
    private final IProductoRepository iProductoRepository = new Retrofit.Builder()
            .baseUrl(BASE_URL_API)
            .client(Constantes.ConfiRetrofitTimeOut.okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IProductoRepository.class);
    Context context;
    public ControladorProductos(Context context){
        this.context=context;
    }


    public List<mProduct> getListaProductos() {
        try {
            List<mProduct> list = iProductoRepository.GetProductosVenta(TIPO_CONSULTA, codeCia, 100, 0, "").execute().body();
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<mProduct> getListaProductosPorParametro(String parametroBusqueda) {
        try {
            List<mProduct> list = iProductoRepository.GetProductosVenta(TIPO_CONSULTA, codeCia, 103, 0, parametroBusqueda != null ? parametroBusqueda : "").execute().body();
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public mProduct getProductIdSinImagen(int idProducto) {
        try {
            mProduct p = iProductoRepository.ObtenerProductoVentaPorId(codeCia, TIPO_CONSULTA, idProducto, false).execute().body();
            return p != null ? p : new mProduct();
        } catch (Exception e) {
            return new mProduct();
        }
    }

    public mProduct getProductoPorIdImagen(int idProducto) {
        try {
            mProduct p = iProductoRepository.ObtenerProductoVentaPorId(codeCia, TIPO_CONSULTA, idProducto, true).execute().body();
            return p != null ? p : new mProduct();
        } catch (Exception e) {
            return new mProduct();
        }
    }





}
