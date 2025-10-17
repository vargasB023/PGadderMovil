package com.gadder.appgadder.Network;

import android.content.Context;
import android.util.Log;

import com.gadder.appgadder.Model.DeportistaLoginResponse;
import com.gadder.appgadder.Model.Deportista_model;
import com.gadder.appgadder.Model.EntrenadorLoginResponse;
import com.gadder.appgadder.Model.LoginDeportistaRequest;
import com.gadder.appgadder.Model.LoginEntrenadorRequest;
import com.gadder.appgadder.Model.SessionManager;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class AuthHelper {

    public interface AuthCallback<T> {
        void onSuccess(T data);
        void onError(String message);
    }

    // 🔹 Login Deportista con Token FCM
    public static void loginDeportista(Context context, String email, String contrasena, AuthCallback<Deportista_model> cb) {
        Retrofit retrofit = ApiClient.getClient();
        Deportista_Api api = retrofit.create(Deportista_Api.class);

        api.loginDeportista(new LoginDeportistaRequest(email, contrasena)).enqueue(new Callback<DeportistaLoginResponse>() {
            @Override
            public void onResponse(Call<DeportistaLoginResponse> call, Response<DeportistaLoginResponse> resp) {
                if (resp.isSuccessful() && resp.body() != null && resp.body().deportista != null) {
                    Deportista_model deportista = new Gson().fromJson(resp.body().deportista, Deportista_model.class);

                    // ✅ Guardar sesión
                    new SessionManager(context).saveSession("deportista", resp.body().deportista.toString());

                    // ✅ Obtener token de FCM y guardarlo
                    obtenerYGuardarTokenFirebase(context);

                    cb.onSuccess(deportista);
                } else {
                    cb.onError("No se pudo iniciar sesión como deportista.  " + extraerError(resp.errorBody()));
                }
            }

            @Override
            public void onFailure(Call<DeportistaLoginResponse> call, Throwable t) {
                cb.onError("Error de conexión al intentar iniciar sesión como deportista: " + t.getMessage());
            }
        });
    }

    // 🔹 Login Entrenador con Token FCM
    public static void loginEntrenador(Context context, String email, String contrasena, AuthCallback<JsonObject> cb) {
        Retrofit retrofit = ApiClient.getClient();
        Entrenador_Api api = retrofit.create(Entrenador_Api.class);

        api.loginEntrenador(new LoginEntrenadorRequest(email, contrasena)).enqueue(new Callback<EntrenadorLoginResponse>() {
            @Override
            public void onResponse(Call<EntrenadorLoginResponse> call, Response<EntrenadorLoginResponse> resp) {
                if (resp.isSuccessful() && resp.body() != null && resp.body().entrenador != null) {

                    // ✅ Guardar sesión
                    new SessionManager(context).saveSession("entrenador", resp.body().entrenador.toString());

                    // ✅ Obtener token de FCM y guardarlo
                    obtenerYGuardarTokenFirebase(context);

                    cb.onSuccess(resp.body().entrenador);
                } else {
                    cb.onError("No se pudo iniciar sesión como entrenador. " + extraerError(resp.errorBody()));
                }
            }

            @Override
            public void onFailure(Call<EntrenadorLoginResponse> call, Throwable t) {
                cb.onError("Error de conexión al intentar iniciar sesión como entrenador: " + t.getMessage());
            }
        });
    }

    // 🔹 Método para extraer errores del servidor
    private static String extraerError(ResponseBody errorBody) {
        try {
            if (errorBody == null) return "Error inesperado en el servidor (sin detalles).";
            String raw = errorBody.string();
            JsonObject obj = new Gson().fromJson(raw, JsonObject.class);
            if (obj != null && obj.has("error"))
                return "Detalle: " + obj.get("error").getAsString();
            return "Respuesta del servidor no contiene detalles del error.";
        } catch (Exception e) {
            return "No se pudo interpretar la respuesta del servidor.";
        }
    }

    // 🔑 Obtener y guardar el Firebase Cloud Messaging (FCM) token en SessionManager
    private static void obtenerYGuardarTokenFirebase(Context context) {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        String fcmToken = task.getResult();
                        new SessionManager(context).saveFirebaseToken(fcmToken);
                        Log.d("AuthHelper", "FCM token guardado: " + fcmToken);

                        // 🚀 OPCIONAL: enviar el token al backend para asociarlo al usuario
                        // ApiClient.getClient().create(TokenApi.class).guardarToken(fcmToken)...
                    } else {
                        Log.e("AuthHelper", "No se pudo obtener el token de FCM.");
                    }
                });
    }
}
