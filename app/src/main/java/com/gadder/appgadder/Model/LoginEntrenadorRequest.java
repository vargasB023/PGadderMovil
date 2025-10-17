package com.gadder.appgadder.Model;

public class LoginEntrenadorRequest {
    private String Email;
    private String Contrasena;

    public LoginEntrenadorRequest(String email, String contrasena) {
        this.Email = email;
        this.Contrasena = contrasena;
    }
}
