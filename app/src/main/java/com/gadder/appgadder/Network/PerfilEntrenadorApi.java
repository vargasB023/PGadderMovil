package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.PerfilEntrenadorResponse;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;

public interface PerfilEntrenadorApi {

    @GET("perfil_entrenador/{id}")
    Call<PerfilEntrenadorResponse>getPerfilEntrenador(@Path("id")int id);

    @Multipart
    @PUT("perfil_entrenador/{id}")
    Call<PerfilEntrenadorResponse> actualizarFotoPerfil(
            @Path("id") int idPerfil,
            @Part MultipartBody.Part foto_Perfil
    );
}