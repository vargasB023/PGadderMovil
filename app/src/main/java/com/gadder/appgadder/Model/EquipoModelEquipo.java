package com.gadder.appgadder.Model;

import java.util.List;

public class EquipoModelEquipo {
    private int ID_Equipo;
    private String nombre_Equipo;
    private String categoria;
    private String foto_Equipo;
    private String liga;
    private String estado_Equipo;
    private int ID_Entrenador;
    private String createdAt;
    private String updatedAt;
    private List<DeportistaModelEquipo> deportista;

    // Getters y setters
    public int getID_Equipo() { return ID_Equipo; }
    public void setID_Equipo(int ID_Equipo) { this.ID_Equipo = ID_Equipo; }

    public String getNombre_Equipo() { return nombre_Equipo; }
    public void setNombre_Equipo(String nombre_Equipo) { this.nombre_Equipo = nombre_Equipo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getFoto_Equipo() { return foto_Equipo; }
    public void setFoto_Equipo(String foto_Equipo) { this.foto_Equipo = foto_Equipo; }

    public String getLiga() { return liga; }
    public void setLiga(String liga) { this.liga = liga; }

    public String getEstado_Equipo() { return estado_Equipo; }
    public void setEstado_Equipo(String estado_Equipo) { this.estado_Equipo = estado_Equipo; }

    public int getID_Entrenador() { return ID_Entrenador; }
    public void setID_Entrenador(int ID_Entrenador) { this.ID_Entrenador = ID_Entrenador; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public List<DeportistaModelEquipo> getDeportista() { return deportista; }
    public void setDeportista(List<DeportistaModelEquipo> deportista) { this.deportista = deportista; }
}
