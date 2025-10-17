package com.gadder.appgadder.Model;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class SessionManager {
    private static final String PREF = "sesion_app";
    private static final String KEY_ROLE = "rol";
    private static final String KEY_DATA = "datos";
    private static final String KEY_ID_PERFIL_ENTRENADOR = "idPerfilEntrenador";
    private static final String KEY_ID_PERFIL_DEPORTISTA = "idPerfilDeportista";
    private static final String KEY_ID_DEPORTISTA = "idDeportista";
    private static final String KEY_USER_DATA = "USER_DATA";
    private static final String KEY_FIREBASE_TOKEN = "firebase_token";

    private final SharedPreferences prefs;

    public SessionManager(Context ctx) {
        this.prefs = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void saveSession(String rol, String jsonPayload) {
        SharedPreferences.Editor editor = prefs.edit()
                .putString(KEY_ROLE, rol)
                .putString(KEY_DATA, jsonPayload)
                .putString(KEY_USER_DATA, jsonPayload);

        try {
            JSONObject json = new JSONObject(jsonPayload);

            // Guardar ID del entrenador si existe
            if (json.has("ID_Entrenador")) {
                editor.putInt("ID_Entrenador", json.getInt("ID_Entrenador"));
            }

            // Guardar perfil del entrenador
            if (json.has("perfil_Entrenador")) {
                JSONObject perfil = json.getJSONObject("perfil_Entrenador");
                if (perfil.has("ID_Perfil_Entrenador")) {
                    editor.putInt(KEY_ID_PERFIL_ENTRENADOR, perfil.getInt("ID_Perfil_Entrenador"));
                }
            }

            // Guardar ID del deportista si existe
            if (json.has("ID_Deportista")) {
                editor.putInt(KEY_ID_DEPORTISTA, json.getInt("ID_Deportista"));
            }

            // Guardar perfil del deportista
            if (json.has("perfil_Deportista")) {
                JSONObject perfilDe = json.getJSONObject("perfil_Deportista");
                if (perfilDe.has("ID_Perfil_Deportista")) {
                    editor.putInt(KEY_ID_PERFIL_DEPORTISTA, perfilDe.getInt("ID_Perfil_Deportista"));
                }

                // Guardar primer equipo y su entrenador
                if (perfilDe.has("equipo")) {
                    JSONArray equipos = perfilDe.getJSONArray("equipo");
                    if (equipos.length() > 0) {
                        JSONObject primerEquipo = equipos.getJSONObject(0);

                        if (primerEquipo.has("ID_Equipo")) {
                            editor.putInt("ID_Equipo", primerEquipo.getInt("ID_Equipo"));
                        }
                        if (primerEquipo.has("ID_Entrenador")) {
                            editor.putInt("ID_Entrenador_Equipo", primerEquipo.getInt("ID_Entrenador"));
                        }
                    }
                }
            }
        } catch (Exception ignored) {}

        editor.apply();
    }

    // Guardar el token de Firebase
    public void saveFirebaseToken(String token) {
        prefs.edit().putString(KEY_FIREBASE_TOKEN, token).apply();
    }

    // Obtener el token de Firebase
    public String getFirebaseToken() {
        return prefs.getString(KEY_FIREBASE_TOKEN, "");
    }

    // Verificar si hay token FCM guardado
    public boolean hasFirebaseToken() {
        return !getFirebaseToken().isEmpty();
    }

    // Getters seguros
    public int getIdPerfilEntrenador() {
        return prefs.getInt(KEY_ID_PERFIL_ENTRENADOR, -1);
    }

    public int getIdEntrenador() {
        return prefs.getInt("ID_Entrenador", -1);
    }

    public int getIdPerfilDeportista() {
        return prefs.getInt(KEY_ID_PERFIL_DEPORTISTA, -1);
    }

    public int getIdDeportista() {
        return prefs.getInt(KEY_ID_DEPORTISTA, -1);
    }

    public int getIdEquipoDeportista() {
        return prefs.getInt("ID_Equipo", -1);
    }

    public int getIdEntrenadorEquipo() {
        return prefs.getInt("ID_Entrenador_Equipo", -1);
    }

    public String getRol() {
        return prefs.getString(KEY_ROLE, "");
    }

    public String getDatos() {
        return prefs.getString(KEY_DATA, "");
    }

    public String getUserData() {
        return prefs.getString(KEY_USER_DATA, "");
    }

    public void clear() {
        prefs.edit().clear().apply();
    }

    public void cerrarsesion() {
        clear();
    }
}
