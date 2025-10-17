package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.PerfilDeportistaResponse;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;

public interface PerfilDeportistaApi {
    @GET("perfil_deportista/{id}")
    Call<PerfilDeportistaResponse> getPerfilDeportista(@Path("id")int id);

    @Multipart
    @PUT("perfil_deportista/{id}")
    Call<PerfilDeportistaResponse> actualizarFotoPerfil(
            @Path("id") int idPerfilDe,
            @Part MultipartBody.Part foto_Perfil
    );

}
