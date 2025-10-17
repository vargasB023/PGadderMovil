package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.AsistenciaEntrenadorModel;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface AsistenciaEntrenadorApi {

    @GET("asistencia/equipo/{ID_Equipo}")
    Call<AsistenciaEntrenadorModel> getAsistenciaEquipo(@Path("ID_Equipo") int ID_Equipo);
}