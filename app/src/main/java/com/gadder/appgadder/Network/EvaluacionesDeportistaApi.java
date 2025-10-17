package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.EvaluacionDeportistaModels.EvaluacionRoot;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface EvaluacionesDeportistaApi {
    @GET("evaluacion/deportista/{id}")
    Call<List<EvaluacionRoot>> obtenerEvaluaciones(@Path("id") int idDeportista);
}