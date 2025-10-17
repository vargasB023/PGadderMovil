package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class DashDeportistaEventoModel {

    @SerializedName("ID_Cronograma")
    private int id;

    @SerializedName("nombre_Evento")
    private String nombreEvento;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("hora")
    private String hora;

    @SerializedName("tipo_Evento")
    private String tipoEvento;

    @SerializedName("lugar")
    private String lugar;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("ID_Equipo")
    private int idEquipo;

    @SerializedName("nombre_Equipo")
    private String nombreEquipo;

    @SerializedName("categoria")
    private String categoria;

    @SerializedName("ID_Entrenador")
    private int idEntrenador;

    // --- Getters corregidos ---
    public int getId() { return id; }

    public String getNombreEvento() { return nombreEvento != null ? nombreEvento : ""; }

    public String getFecha() { return fecha != null ? fecha : ""; }

    public String getHora() { return hora != null ? hora : ""; }

    public String getTipoEvento() { return tipoEvento != null ? tipoEvento : ""; }

    public String getLugar() { return lugar != null ? lugar : ""; }

    public String getDescripcion() { return descripcion != null ? descripcion : ""; }

    public int getIdEquipo() { return idEquipo; }

    public String getNombreEquipo() { return nombreEquipo != null ? nombreEquipo : ""; }

    public String getCategoria() { return categoria != null ? categoria : ""; }

    public int getIdEntrenador() { return idEntrenador; }

    // --- Setters añadidos ---
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
