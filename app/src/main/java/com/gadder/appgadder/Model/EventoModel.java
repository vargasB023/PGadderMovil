package com.gadder.appgadder.Model;


public class EventoModel {
    private int ID_Cronograma;
    private String nombre_Evento;
    private String fecha;
    private String hora;
    private String tipo_Evento;
    private String lugar;
    private String descripcion;
    private int ID_Entrenador;
    private int ID_Equipo;
    private String nombre_Equipo;
    private String categoria;

    public int getID_Cronograma() { return ID_Cronograma; }
    public String getNombre_Evento() { return nombre_Evento; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getTipo_Evento() { return tipo_Evento; }
    public String getLugar() { return lugar; }
    public String getDescripcion() { return descripcion; }
    public int getID_Entrenador() { return ID_Entrenador; }
    public int getID_Equipo() { return ID_Equipo; }
    public String getNombre_Equipo() { return nombre_Equipo; }
    public String getCategoria() { return categoria; }
}
