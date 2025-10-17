package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.AsistenciaDeportistaModel;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface AsistenciaDeportistaApi {

    @GET("asistencia/deportista/{ID_Deportista}")
    Call<AsistenciaDeportistaModel> getAsistenciaDeportista(@Path("ID_Deportista") int ID_Deportista);
}