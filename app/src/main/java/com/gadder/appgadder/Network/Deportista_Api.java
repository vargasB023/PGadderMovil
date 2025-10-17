package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.DeportistaLoginResponse;
import com.gadder.appgadder.Model.Deportista_model;
import com.gadder.appgadder.Model.LoginDeportistaRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface Deportista_Api {

    @POST("deportista/")
    Call<Void> registrarDeportista(@Body Deportista_model deportista);

    @POST("deportista/login")
    Call<DeportistaLoginResponse> loginDeportista(@Body LoginDeportistaRequest request);
}
