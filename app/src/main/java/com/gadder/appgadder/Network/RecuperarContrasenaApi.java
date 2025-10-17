package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.RecuperarContrasenaResponse;


import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface RecuperarContrasenaApi {

    @POST("auth/forgot-password")
    Call<RecuperarContrasenaResponse> recuperarContrasena(@Body RecuperarContrasenaRequest request);


    @POST("auth/reset-password")
    Call<RecuperarContrasenaResponse> restablecerContrasena(@Body com.gadder.appgadder.Network.RestablecerContrasenaRequest request);
}