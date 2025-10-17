package com.gadder.appgadder.Model;

public class Token {
    private String tokenFCM;
    private Integer ID_Deportista;
    private Integer ID_Entrenador;

    // Constructor para deportista
    public Token(String tokenFCM, int ID_Deportista) {
        this.tokenFCM = tokenFCM;
        this.ID_Deportista = ID_Deportista;
        this.ID_Entrenador = null;
    }

    // Constructor para entrenador
    public Token(String tokenFCM, int ID_Entrenador, boolean esEntrenador) {
        this.tokenFCM = tokenFCM;
        this.ID_Entrenador = ID_Entrenador;
        this.ID_Deportista = null;
    }

    // Constructor vacío para Retrofit
    public Token() {}

    // Getters y Setters
    public String getTokenFCM() { return tokenFCM; }
    public void setTokenFCM(String tokenFCM) { this.tokenFCM = tokenFCM; }

    public Integer getID_Deportista() { return ID_Deportista; }
    public void setID_Deportista(Integer ID_Deportista) { this.ID_Deportista = ID_Deportista; }

    public Integer getID_Entrenador() { return ID_Entrenador; }
    public void setID_Entrenador(Integer ID_Entrenador) { this.ID_Entrenador = ID_Entrenador; }
}
