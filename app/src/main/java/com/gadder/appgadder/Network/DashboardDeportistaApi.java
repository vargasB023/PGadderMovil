package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.DashDeportistaEventoModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DashboardDeportistaApi {

    @GET("cronograma/equipo/{ID_Deportista}")
    Call<List<DashDeportistaEventoModel>> obtenerEventos(@Path("ID_Deportista") int ID_Deportista);
    
    @GET("cronograma/deportista/{ID_Deportista}")
    Call<List<DashDeportistaEventoModel>> obtenerEventosPorDeportista(@Path("ID_Deportista") int ID_Deportista);
}