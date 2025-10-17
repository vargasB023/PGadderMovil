package com.gadder.appgadder.Model;

import java.util.List;

public class DeportistaAsistenciaModel {
    private int ID_Deportista;
    private String Nombre_Completo;
    private List<AsistenciaModel> asistencia;
    private RelDeportistaEquipo Rel_Deportista_Equipo;

    public DeportistaAsistenciaModel() {}

    public int getID_Deportista() {
        return ID_Deportista;
    }

    public void setID_Deportista(int ID_Deportista) {
        this.ID_Deportista = ID_Deportista;
    }

    public String getNombre_Completo() {
        return Nombre_Completo;
    }

    public void setNombre_Completo(String Nombre_Completo) {
        this.Nombre_Completo = Nombre_Completo;
    }

    public List<AsistenciaModel> getAsistencia() {
        return asistencia;
    }

    public void setAsistencia(List<AsistenciaModel> asistencia) {
        this.asistencia = asistencia;
    }

    public RelDeportistaEquipo getRel_Deportista_Equipo() {
        return Rel_Deportista_Equipo;
    }

    public void setRel_Deportista_Equipo(RelDeportistaEquipo Rel_Deportista_Equipo) {
        this.Rel_Deportista_Equipo = Rel_Deportista_Equipo;
    }
}
