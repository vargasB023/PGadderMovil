package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.EvaluacionEntrenadorModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface EvaluacionApi {

    @GET("evaluacion/entrenador/{ID_Entrenador}")
    Call<List<EvaluacionEntrenadorModel>> getEvaluacionesByEntrenador(@Path("ID_Entrenador") int ID_Entrenador);
}


