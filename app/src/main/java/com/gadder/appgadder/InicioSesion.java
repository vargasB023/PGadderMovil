package com.gadder.appgadder;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.gadder.appgadder.Model.DeportistaLoginResponse;
import com.gadder.appgadder.Model.EntrenadorLoginResponse;
import com.gadder.appgadder.Model.LoginDeportistaRequest;
import com.gadder.appgadder.Model.LoginEntrenadorRequest;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Model.Token;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.Deportista_Api;
import com.gadder.appgadder.Network.Entrenador_Api;
import com.gadder.appgadder.Network.NotificacionesApi;
import com.gadder.appgadder.Views.DashDeportista;
import com.gadder.appgadder.Views.DashEntrenador;
import com.gadder.appgadder.Views.RecuperarContrasena;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class InicioSesion extends AppCompatActivity {

    private Spinner spinnerRol;
    private EditText etCorreo, etContrasena;
    private Button btnIniciar;
    private TextView tvOlvidasteContrasena;
    private SessionManager session;

    private Entrenador_Api entrenadorApi;
    private Deportista_Api deportistaApi;
    private NotificacionesApi notificacionesApi;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_sesion);

        spinnerRol = findViewById(R.id.spinnerRol);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);
        btnIniciar = findViewById(R.id.btnIniciarSesion);
        tvOlvidasteContrasena = findViewById(R.id.tvOlvidasteContrasena);
        session = new SessionManager(this);

        Retrofit retrofit = ApiClient.getClient();
        entrenadorApi = retrofit.create(Entrenador_Api.class);
        deportistaApi = retrofit.create(Deportista_Api.class);
        notificacionesApi = retrofit.create(NotificacionesApi.class);

        btnIniciar.setOnClickListener(v -> attemptLogin());

        tvOlvidasteContrasena.setOnClickListener(v -> {
            Intent intent = new Intent(InicioSesion.this, RecuperarContrasena.class);
            startActivity(intent);
        });
    }

    private void attemptLogin() {
        String correo = etCorreo.getText().toString().trim();
        String pass = etContrasena.getText().toString();

        if (!validarFormulario(correo, pass)) return;

        String rol = spinnerRol.getSelectedItem().toString();
        setLoading(true);

        if (rol.equalsIgnoreCase("Entrenador")) {
            LoginEntrenadorRequest body = new LoginEntrenadorRequest(correo, pass);
            entrenadorApi.loginEntrenador(body).enqueue(new Callback<EntrenadorLoginResponse>() {
                @Override
                public void onResponse(Call<EntrenadorLoginResponse> call, Response<EntrenadorLoginResponse> resp) {
                    manejarRespuestaEntrenador(resp);
                }
                @Override
                public void onFailure(Call<EntrenadorLoginResponse> call, Throwable t) {
                    mostrarError("Error de conexión: " + t.getMessage());
                }
            });
        } else {
            LoginDeportistaRequest body = new LoginDeportistaRequest(correo, pass);
            deportistaApi.loginDeportista(body).enqueue(new Callback<DeportistaLoginResponse>() {
                @Override
                public void onResponse(Call<DeportistaLoginResponse> call, Response<DeportistaLoginResponse> resp) {
                    manejarRespuestaDeportista(resp);
                }
                @Override
                public void onFailure(Call<DeportistaLoginResponse> call, Throwable t) {
                    mostrarError("Error de conexión: " + t.getMessage());
                }
            });
        }
    }

    private void manejarRespuestaEntrenador(Response<EntrenadorLoginResponse> resp) {
        setLoading(false);
        if (resp.isSuccessful() && resp.body() != null && resp.body().entrenador != null) {
            JsonObject payload = resp.body().entrenador;
            JsonObject perfilJson = resp.body().entrenador;

            int idEntrenador = payload.get("ID_Entrenador").getAsInt();
            int idPerfilEntrenador = perfilJson.get("perfil_Entrenador")
                    .getAsJsonObject().get("ID_Perfil_Entrenador").getAsInt();

            session.saveSession("Entrenador", payload.toString());

            FirebaseMessaging.getInstance().getToken()
                    .addOnCompleteListener(task -> {
                        if (!task.isSuccessful()) {
                            Log.e("InicioSesion", "Error obteniendo token FCM: " + task.getException());
                            return;
                        }
                        String token = task.getResult();
                        Log.d("InicioSesion", "Token FCM obtenido: " + token);
                        
                        // Guardar token en SessionManager
                        session.saveFirebaseToken(token);
                        
                        // Enviar token al backend
                        enviarTokenAlBackend(token);
                    });

            Toast.makeText(this, "Bienvenido entrenador", Toast.LENGTH_SHORT).show();
            Intent irdashboardEntrenador = new Intent(InicioSesion.this, DashEntrenador.class);
            irdashboardEntrenador.putExtra("idEntrenador", idEntrenador);
            irdashboardEntrenador.putExtra("idPerfilEntrenador", idPerfilEntrenador);
            startActivity(irdashboardEntrenador);
            finish();
        } else {
            mostrarError(parseError(resp.errorBody()));
        }
    }

    private void manejarRespuestaDeportista(Response<DeportistaLoginResponse> resp) {
        setLoading(false);
        if (resp.isSuccessful() && resp.body() != null && resp.body().deportista != null) {
            JsonObject payload = resp.body().deportista;
            JsonObject perfilJson = resp.body().deportista;

            int idDeportista = payload.get("ID_Deportista").getAsInt();
            int idPerfilDeportista = perfilJson.get("perfil_Deportista")
                    .getAsJsonObject().get("ID_Perfil_Deportista").getAsInt();

            session.saveSession("Deportista", payload.toString());

            FirebaseMessaging.getInstance().getToken()
                    .addOnCompleteListener(task -> {
                        if (!task.isSuccessful()) {
                            Log.e("InicioSesion", "Error obteniendo token FCM: " + task.getException());
                            return;
                        }
                        String token = task.getResult();
                        Log.d("InicioSesion", "Token FCM obtenido: " + token);
                        
                        // Guardar token en SessionManager
                        session.saveFirebaseToken(token);
                        
                        // Enviar token al backend
                        enviarTokenAlBackend(token);
                    });

            Toast.makeText(this, "Bienvenido deportista", Toast.LENGTH_SHORT).show();
            Intent irDashboardDeportista = new Intent(InicioSesion.this, DashDeportista.class);
            irDashboardDeportista.putExtra("idDeportista", idDeportista);
            irDashboardDeportista.putExtra("idPerfilDeportista", idPerfilDeportista);
            startActivity(irDashboardDeportista);
            finish();
        } else {
            mostrarError(parseError(resp.errorBody()));
        }
    }

    private void enviarTokenAlBackend(String token) {
        Log.d("FCM_TOKEN", "Enviando token al backend: " + token);
        
        String rol = session.getRol();
        Token tokenRequest;
        
        if ("Deportista".equalsIgnoreCase(rol)) {
            int idDeportista = session.getIdDeportista();
            tokenRequest = new Token(token, idDeportista);
            Log.d("FCM_TOKEN", "Enviando token para deportista ID: " + idDeportista);
        } else if ("Entrenador".equalsIgnoreCase(rol)) {
            int idEntrenador = session.getIdEntrenador();
            tokenRequest = new Token(token, idEntrenador, true);
            Log.d("FCM_TOKEN", "Enviando token para entrenador ID: " + idEntrenador);
        } else {
            Log.e("FCM_TOKEN", "Rol no reconocido: " + rol);
            return;
        }
        
        notificacionesApi.guardarToken(tokenRequest).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Log.d("FCM_TOKEN", "Token registrado correctamente en backend");
                } else {
                    Log.e("FCM_TOKEN", "Error del servidor al registrar token: " + response.code());
                }
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("FCM_TOKEN", "Error al registrar token: " + t.getMessage());
            }
        });
    }

    private String parseError(ResponseBody errorBody) {
        try {
            if (errorBody == null) return "Error inesperado";
            String raw = errorBody.string();
            JsonObject obj = new Gson().fromJson(raw, JsonObject.class);
            if (obj != null && obj.has("error")) return obj.get("error").getAsString();
            return "Error inesperado";
        } catch (Exception e) {
            return "Error inesperado";
        }
    }

    private boolean validarFormulario(String correo, String pass) {
        if (TextUtils.isEmpty(correo) || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Correo inválido");
            etCorreo.requestFocus();
            return false;
        }
        if (TextUtils.isEmpty(pass) || pass.length() < 6) {
            etContrasena.setError("La contraseña debe tener al menos 6 caracteres");
            etContrasena.requestFocus();
            return false;
        }
        return true;
    }

    private void setLoading(boolean loading) {
        btnIniciar.setEnabled(!loading);
        btnIniciar.setText(loading ? "Iniciando..." : getString(R.string.iniciar_sesion));
    }

    private void mostrarError(String msg) {
        setLoading(false);
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}
