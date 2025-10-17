package com.gadder.appgadder.Network;


import com.gadder.appgadder.Model.CronogramaModelEquipo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface CronogramaApiEquipo {

    @GET("cronograma")
    Call<List<CronogramaModelEquipo>> obtenerTodosLosCronogramas();

    @GET("cronograma/entrenador/{ID_Entrenador}")
    Call<List<CronogramaModelEquipo>> obtenerCronogramasPorEntrenador(@Path("ID_Entrenador") int ID_Entrenador);

    @GET("cronograma/deportista/{ID_Deportista}")
    Call<List<CronogramaModelEquipo>> obtenerCronogramasPorDeportista(@Path("ID_Deportista") int ID_Deportista);

    // se obtiene un cronograma por su ID
    @GET("cronograma/{ID_Cronograma}")
    Call<CronogramaModelEquipo> obtenerCronogramaPorId(@Path("ID_Cronograma") int ID_Cronograma);
}