package com.gadder.appgadder.Model;

public class AsistenciaDeportistaItemModel {
    private int ID_Asistencia;
    private String estado;
    private String observaciones;
    private CronogramaDeportistaModel cronograma;

    public AsistenciaDeportistaItemModel() {}

    public int getID_Asistencia() {
        return ID_Asistencia;
    }

    public void setID_Asistencia(int ID_Asistencia) {
        this.ID_Asistencia = ID_Asistencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public CronogramaDeportistaModel getCronograma() {
        return cronograma;
    }

    public void setCronograma(CronogramaDeportistaModel cronograma) {
        this.cronograma = cronograma;
    }
}