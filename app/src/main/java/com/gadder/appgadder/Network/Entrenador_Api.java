package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.EntrenadorLoginResponse;
import com.gadder.appgadder.Model.LoginEntrenadorRequest;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface Entrenador_Api {

    @Multipart
    @POST("entrenador/")
    Call<Void> RegistrarEntrenador(
            @Part("nombre_Completo") RequestBody nombreCompleto,
            @Part("no_Documento") RequestBody noDocumento,
            @Part("fecha_Nacimiento") RequestBody fechaNacimiento,
            @Part("genero") RequestBody genero,
            @Part("direccion") RequestBody direccion,
            @Part("telefono") RequestBody telefono,
            @Part("especialidad") RequestBody especialidad,
            @Part MultipartBody.Part certificacion, // puede ser null
            @Part("experiencia") RequestBody experiencia,
            @Part("email") RequestBody email,
            @Part("contrasena") RequestBody contrasena
    );

    @POST("entrenador/login")
    Call<EntrenadorLoginResponse> loginEntrenador(@Body LoginEntrenadorRequest request);

}
