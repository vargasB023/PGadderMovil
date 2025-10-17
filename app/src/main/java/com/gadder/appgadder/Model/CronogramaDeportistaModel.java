package com.gadder.appgadder.Model;

public class CronogramaDeportistaModel {
    public int ID_Cronograma;
    public String nombre_Evento;
    public String fecha;
    public String hora;
    public String tipo_Evento;
    public String lugar;
    public String descripcion;
    public int ID_Equipo;

    public CronogramaDeportistaModel() {}

    public int getID_Cronograma() {
        return ID_Cronograma;
    }

    public void setID_Cronograma(int ID_Cronograma) {
        this.ID_Cronograma = ID_Cronograma;
    }

    public String getNombre_Evento() {
        return nombre_Evento;
    }

    public void setNombre_Evento(String nombre_Evento) {
        this.nombre_Evento = nombre_Evento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getTipoEvento() {
        return tipo_Evento;
    }

    public void setTipoEvento(String tipo_Evento) {
        this.tipo_Evento = tipo_Evento;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getID_Equipo() {
        return ID_Equipo;
    }

    public void setID_Equipo(int ID_Equipo) {
        this.ID_Equipo = ID_Equipo;
    }
}