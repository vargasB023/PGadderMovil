package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class EquipoDeportistaModel {

    @SerializedName("ID_Deportista")
    private int idDeportista;

    @SerializedName("nombre_Completo")
    private String nombreCompleto;

    @SerializedName("posicion")
    private String posicion;

    @SerializedName("dorsal")
    private String dorsal;

    @SerializedName("foto_Perfil")
    private String fotoPerfil;

    // Getters y Setters
    public int getIdDeportista() { return idDeportista; }
    public void setIdDeportista(int idDeportista) { this.idDeportista = idDeportista; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public String getDorsal() { return dorsal; }
    public void setDorsal(String dorsal) { this.dorsal = dorsal; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
}
