package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class PerfilDeportistaResponse {
    @SerializedName("perfil_Deportista")
    private PerfilDeportistaModel perfilDeportista;

    private Deportista_model deportista;

    public PerfilDeportistaModel getPerfilDeportista() { return perfilDeportista; }
    public Deportista_model getDeportista() { return deportista; }
}

