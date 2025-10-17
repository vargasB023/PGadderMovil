package com.gadder.appgadder.Model;

import java.util.List;

public class EquipoModel {
    public int ID_Equipo;
    private String idEquipo;
    private String nombreEquipo;
    private String categoria;
    private String entrenador;
    private List<Deportista_model> listaDeportistas;

    public EquipoModel(String idEquipo, String nombreEquipo, String categoria, String entrenador, List<Deportista_model> listaDeportistas) {
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
        this.categoria = categoria;
        this.entrenador = entrenador;
        this.listaDeportistas = listaDeportistas;
    }

    // Getters
    public String getIdEquipo() {
        return idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getEntrenador() {
        return entrenador;
    }

    public List<Deportista_model> getListaDeportistas() {
        return listaDeportistas;
    }

    // Setters
    public void setIdEquipo(String idEquipo) {
        this.idEquipo = idEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setEntrenador(String entrenador) {
        this.entrenador = entrenador;
    }

    public void setListaDeportistas(List<Deportista_model> listaDeportistas) {
        this.listaDeportistas = listaDeportistas;
    }
}
