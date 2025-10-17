package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;

public class CronogramaModelEquipo {

    @SerializedName("ID_Cronograma")
    public int ID_Cronograma;

    @SerializedName("nombre_Evento")
    public String nombre_Evento;

    @SerializedName("fecha")
    public String fecha;

    @SerializedName("hora")
    public String hora;

    @SerializedName("tipo_Evento")
    public String tipo_Evento;

    @SerializedName("lugar")
    public String lugar;

    @SerializedName("descripcion")
    public String descripcion;

    @SerializedName("ID_Equipo")
    public int ID_Equipo;

    @SerializedName("nombre_Equipo")
    public String nombreEquipo;

    @SerializedName("categoria")
    public String categoria;

    public CronogramaModelEquipo() {}

    public int getID_Cronograma() { return ID_Cronograma; }
    public void setID_Cronograma(int ID_Cronograma) { this.ID_Cronograma = ID_Cronograma; }

    public String getNombreEvento() { return nombre_Evento; }
    public void setNombreEvento(String nombreEvento) { this.nombre_Evento = nombreEvento; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getTipoEvento() { return tipo_Evento; }
    public void setTipoEvento(String tipoEvento) { this.tipo_Evento = tipoEvento; }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getID_Equipo() { return ID_Equipo; }
    public void setID_Equipo(int ID_Equipo) { this.ID_Equipo = ID_Equipo; }

    public String getNombreEquipo() { return nombreEquipo; }
    public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = nombreEquipo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}