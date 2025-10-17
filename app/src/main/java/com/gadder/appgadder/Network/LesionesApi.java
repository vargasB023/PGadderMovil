package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.ResponseLesionModel;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface LesionesApi {

    @GET("deportista/lesiones/{idDeportista}")
    Call<ResponseLesionModel> getLesiones(@Path("idDeportista") int idDeportista);
}
