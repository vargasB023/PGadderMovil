package com.gadder.appgadder.Model;

public class PerfilDeportistaSimple {

    private int idDeportista;
    private String fotoPerfil;

    public PerfilDeportistaSimple(int idDeportista, String fotoPerfil) {
        this.idDeportista = idDeportista;
        this.fotoPerfil = fotoPerfil;
    }

    public int getIdDeportista() {
        return idDeportista;
    }

    public void setIdDeportista(int idDeportista) {
        this.idDeportista = idDeportista;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }
}

