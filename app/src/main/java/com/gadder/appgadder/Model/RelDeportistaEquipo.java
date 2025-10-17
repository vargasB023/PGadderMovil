package com.gadder.appgadder.Model;

import java.io.Serializable;

public class RelDeportistaEquipo implements Serializable {
    private int ID_Relacion;
    private String fecha_Asignacion;
    private String estado;
    private int ID_Deportista;
    private int ID_Equipo;
    private String createdAt;
    private String updatedAt;

    // Getters y Setters
    public int getID_Relacion() { return ID_Relacion; }
    public void setID_Relacion(int ID_Relacion) { this.ID_Relacion = ID_Relacion; }

    public String getFecha_Asignacion() { return fecha_Asignacion; }
    public void setFecha_Asignacion(String fecha_Asignacion) { this.fecha_Asignacion = fecha_Asignacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getID_Deportista() { return ID_Deportista; }
    public void setID_Deportista(int ID_Deportista) { this.ID_Deportista = ID_Deportista; }

    public int getID_Equipo() { return ID_Equipo; }
    public void setID_Equipo(int ID_Equipo) { this.ID_Equipo = ID_Equipo; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
