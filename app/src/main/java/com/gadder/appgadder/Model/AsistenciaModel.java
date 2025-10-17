package com.gadder.appgadder.Model;

public class AsistenciaModel {
    private int ID_Asistencia;
    private String estado;
    private String observaciones;
    private int ID_Deportista;
    private int ID_Cronograma;
    private String createdAt;
    private String updatedAt;
    private CronogramaModel cronograma;

    public AsistenciaModel() {}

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

    public int getID_Deportista() {
        return ID_Deportista;
    }

    public void setID_Deportista(int ID_Deportista) {
        this.ID_Deportista = ID_Deportista;
    }

    public int getID_Cronograma() {
        return ID_Cronograma;
    }

    public void setID_Cronograma(int ID_Cronograma) {
        this.ID_Cronograma = ID_Cronograma;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CronogramaModel getCronograma() {
        return cronograma;
    }

    public void setCronograma(CronogramaModel cronograma) {
        this.cronograma = cronograma;
    }
}