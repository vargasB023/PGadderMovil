package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.Token;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface NotificacionesApi {
    @POST("tokens/guardar")
    Call<Void> guardarToken(@Body Token body);
}