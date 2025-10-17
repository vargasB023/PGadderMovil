package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class DashDeportistaEntrenadorModel {

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("especialidad")
    private String especialidad;

    @SerializedName("foto_Perfil")
    private String fotoPerfil; // <-- aquí va la URL real de la foto

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getFotoPerfil() { return fotoPerfil; } // getter correcto
}