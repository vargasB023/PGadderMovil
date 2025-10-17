package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.Notificacion;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface NotificacionesFetchApi {

    @GET("notificaciones/deportista")
    Call<List<Notificacion>> obtenerNotificacionesDeportista();

    @GET("notificaciones/entrenador")
    Call<List<Notificacion>> obtenerNotificacionesEntrenador();
}
