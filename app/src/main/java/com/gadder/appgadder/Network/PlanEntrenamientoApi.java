package com.gadder.appgadder.Network;

import com.gadder.appgadder.Model.PlanEntrenamientoModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PlanEntrenamientoApi {

    // Obtener todos los planes de entrenamiento
    @GET("plan_de_entrenamiento/")
    Call<List<PlanEntrenamientoModel>> obtenerPlanesEntrenamiento();

    // Obtener plan de entrenamiento por ID
    @GET("plan_de_entrenamiento/{id}")
    Call<PlanEntrenamientoModel> obtenerPlanEntrenamientoPorId(@Path("id") int id);

    // Obtener planes de entrenamiento por equipo
    @GET("plan_de_entrenamiento/equipo/{ID_Equipo}")
    Call<List<PlanEntrenamientoModel>> obtenerPlanesPorEquipo(@Path("ID_Equipo") int idEquipo);

    // Obtener planes de entrenamiento completos (con microciclos, sesiones y ejercicios)
    @GET("plan_de_entrenamiento/completos")
    Call<List<PlanEntrenamientoModel>> obtenerPlanesCompletos();
}
