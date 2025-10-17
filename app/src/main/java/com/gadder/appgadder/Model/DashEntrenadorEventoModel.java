package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class DashEntrenadorEventoModel {

    @SerializedName("ID_Cronograma")
    private int idCronograma;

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

    @SerializedName("ID_Entrenador")
    private int idEntrenador;

    @SerializedName("ID_Equipo")
    private int idEquipo;

    // 👇 Aquí mapeamos correctamente el objeto anidado "equipo"
    @SerializedName("equipo")
    private EquipoData equipo;

    // ======= Getters =======
    public int getIdCronograma() { return idCronograma; }
    public String getNombreEvento() { return nombreEvento; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getTipoEvento() { return tipoEvento; }
    public String getLugar() { return lugar; }
    public String getDescripcion() { return descripcion; }
    public int getIdEntrenador() { return idEntrenador; }
    public int getIdEquipo() { return idEquipo; }
    public EquipoData getEquipo() { return equipo; }

    // ✅ Clase interna para representar los datos del equipo
    public static class EquipoData {
        @SerializedName("ID_Equipo")
        private int idEquipo;

        @SerializedName("nombre_Equipo")
        private String nombreEquipo;

        @SerializedName("categoria")
        private String categoria;

        @SerializedName("foto_Equipo")
        private String fotoEquipo;

        @SerializedName("liga")
        private String liga;

        public int getIdEquipo() { return idEquipo; }
        public String getNombreEquipo() { return nombreEquipo; }
        public String getCategoria() { return categoria; }
        public String getFotoEquipo() { return fotoEquipo; }
        public String getLiga() { return liga; }
    }
}