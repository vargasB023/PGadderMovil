package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.DashEntrenadorEquipoModel;
import com.gadder.appgadder.Model.DashEntrenadorDeportistaModel;
import com.gadder.appgadder.Model.PerfilDeportistaSimple;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DashboardEntrenadorApi {

    @GET("equipo/entrenador/{ID_Entrenador}")
    Call<List<DashEntrenadorEquipoModel>> obtenerEquipos(@Path("ID_Entrenador") int idEntrenador);

    @GET("deportista/entrenador/{ID_Entrenador}")
    Call<List<DashEntrenadorDeportistaModel>> obtenerDeportistas(@Path("ID_Entrenador") int idEntrenador);

    @GET("perfil_deportista")
    Call<List<PerfilDeportistaSimple>> obtenerPerfiles();
}
