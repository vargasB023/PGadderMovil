package com.gadder.appgadder.Network;

public class RecuperarContrasenaRequest {
    private String email;
    private String rol;

    public RecuperarContrasenaRequest(String email, String rol) {
        this.email = email;
        this.rol = rol.toLowerCase();
    }

    public String getEmail() { return email; }
    public String getRol() { return rol; }
}