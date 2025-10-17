package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.DashEntrenadorEventoModel;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface EventoDashApi {
    @GET("cronograma")
    Call<List<DashEntrenadorEventoModel>> obtenerEventos();

    @GET("cronograma/entrenador/{ID_Entrenador}")
    Call<List<DashEntrenadorEventoModel>> obtenerEventosPorEntrenador(@Path("ID_Entrenador") int ID_Entrenador);
}