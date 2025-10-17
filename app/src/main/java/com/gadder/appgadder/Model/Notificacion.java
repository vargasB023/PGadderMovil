package com.gadder.appgadder.Model;

public class Notificacion {
    private String id;       // opcional, si backend envía un ID único
    private String titulo;
    private String cuerpo;
    private String rol;      // "entrenador" o "deportista"
    private String fecha;    // opcional, si backend la manda
    private String data;     // opcional, para payload extra de Firebase

    // Constructor vacío (necesario para Firebase/JSON)
    public Notificacion() {
    }

    public Notificacion(String titulo, String cuerpo, String rol, String fecha) {
        this.titulo = titulo;
        this.cuerpo = cuerpo;
        this.rol = rol;
        this.fecha = fecha;
    }

    public Notificacion(String id, String titulo, String cuerpo, String rol, String fecha, String data) {
        this.id = id;
        this.titulo = titulo;
        this.cuerpo = cuerpo;
        this.rol = rol;
        this.fecha = fecha;
        this.data = data;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public String getRol() {
        return rol;
    }

    public String getFecha() {
        return fecha;
    }

    public String getData() {
        return data;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setCuerpo(String cuerpo) {
        this.cuerpo = cuerpo;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Notificacion{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", cuerpo='" + cuerpo + '\'' +
                ", rol='" + rol + '\'' +
                ", fecha='" + fecha + '\'' +
                ", data='" + data + '\'' +
                '}';
    }

}
