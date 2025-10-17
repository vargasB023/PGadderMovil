package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.EquipoModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface EquipoApi {

    // se obtiene equipos por el entrenador
    @GET("equipo/entrenador/{ID_Entrenador}")
    Call<List<EquipoModel>> obtenerEquiposPorEntrenador(@Path("ID_Entrenador") int ID_Entrenador);
}