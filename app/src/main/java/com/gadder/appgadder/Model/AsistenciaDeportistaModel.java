package com.gadder.appgadder.Model;

import java.util.List;

public class AsistenciaDeportistaModel {
    private int ID_Deportista;
    private String Nombre_Completo;
    private List<AsistenciaDeportistaItemModel> asistencia;

    public AsistenciaDeportistaModel() {}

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

    public List<AsistenciaDeportistaItemModel> getAsistencia() {
        return asistencia;
    }

    public void setAsistencia(List<AsistenciaDeportistaItemModel> asistencia) {
        this.asistencia = asistencia;
    }
}