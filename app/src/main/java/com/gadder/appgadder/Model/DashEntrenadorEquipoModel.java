package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class DashEntrenadorEquipoModel {

    @SerializedName("nombre_Equipo")
    private String nombre;

    @SerializedName("categoria")
    private String categoria;

    @SerializedName("liga")
    private String liga;

    @SerializedName("foto_Equipo")
    private String foto; // NUEVO campo

    // getters
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getLiga() { return liga; }
    public String getFoto() { return foto; }

    // setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setLiga(String liga) { this.liga = liga; }
    public void setFoto(String foto) { this.foto = foto; }
}
