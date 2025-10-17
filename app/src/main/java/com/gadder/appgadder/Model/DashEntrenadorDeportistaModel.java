package com.gadder.appgadder.Model;

public class DashEntrenadorDeportistaModel {

    private int idDeportista;
    private String nombre;
    private String posicion;
    private String foto; // Foto del perfil

    public DashEntrenadorDeportistaModel(int idDeportista, String nombre, String posicion, String foto) {
        this.idDeportista = idDeportista;
        this.nombre = nombre;
        this.posicion = posicion;
        this.foto = foto;
    }

    public int getIdDeportista() {
        return idDeportista;
    }

    public void setIdDeportista(int idDeportista) {
        this.idDeportista = idDeportista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}
