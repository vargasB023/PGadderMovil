package com.gadder.appgadder.Model;

import java.util.List;

public class AsistenciaEntrenadorModel {
    private int ID_Equipo;
    private String nombre_Equipo;
    private String categoria;
    private String liga;
    private List<DeportistaAsistenciaModel> deportista;

    public AsistenciaEntrenadorModel() {}

    public int getID_Equipo() {
        return ID_Equipo;
    }

    public void setID_Equipo(int ID_Equipo) {
        this.ID_Equipo = ID_Equipo;
    }

    public String getNombre_Equipo() {
        return nombre_Equipo;
    }

    public void setNombre_Equipo(String nombre_Equipo) {
        this.nombre_Equipo = nombre_Equipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getLiga() {
        return liga;
    }

    public void setLiga(String liga) {
        this.liga = liga;
    }

    public List<DeportistaAsistenciaModel> getDeportista() {
        return deportista;
    }

    public void setDeportista(List<DeportistaAsistenciaModel> deportista) {
        this.deportista = deportista;
    }

    public int getTotalDeportistas() {
        return deportista != null ? deportista.size() : 0;
    }
}