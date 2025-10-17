package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.EquipoModelEquipo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface EquipoApiEquipo {

    @GET("equipo")
    Call<List<EquipoModelEquipo>> getEquipos();

    @GET("equipo/entrenador/{ID_Entrenador}")
    Call<List<EquipoModelEquipo>> getEquiposByEntrenador(@Path("ID_Entrenador") int ID_Entrenador);

    @GET("equipo/deportista/{ID_Deportista}")
    Call<List<EquipoModelEquipo>> getEquiposByDeportista(@Path("ID_Deportista") int ID_Deportista);
}