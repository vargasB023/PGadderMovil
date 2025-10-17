package com.gadder.appgadder.Network;

public class RestablecerContrasenaRequest {
    private String otp;
    private String nuevaContrasena;

    public RestablecerContrasenaRequest(String otp, String nuevaContrasena) {
        this.otp = otp;
        this.nuevaContrasena = nuevaContrasena;
    }

    public String getOtp() {
        return otp;
    }
    public String getNuevaContrasena() {
        return nuevaContrasena;
    }
}