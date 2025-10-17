package com.gadder.appgadder.Model;

public class Entrenador_model {
    public String nombre_Completo;
    public String no_Documento;
    public String fecha_Nacimiento;
    public String genero;
    public String direccion;
    public String telefono;
    public String especialidad;
    public String certificacion;
    public String experiencia;
    public String email;
    public String contrasena;

    public Entrenador_model(String nombre_Completo, String no_Documento, String fecha_Nacimiento, String genero, String direccion, String telefono, String especialidad, String certificacion, String experiencia, String email, String contrasena) {
        this.nombre_Completo = nombre_Completo;
        this.no_Documento = no_Documento;
        this.fecha_Nacimiento = fecha_Nacimiento;
        this.genero = genero;
        this.direccion = direccion;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.certificacion = certificacion;
        this.experiencia = experiencia;
        this.email = email;
        this.contrasena = contrasena;
    }

    public String getNombre_Completo() {
        return nombre_Completo;
    }

    public String getNo_Documento() {
        return no_Documento;
    }

    public String getFecha_Nacimiento() {
        return fecha_Nacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getCertificacion() {
        return certificacion;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public String getEmail() {
        return email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setNombre_Completo(String nombre_Completo) {
        this.nombre_Completo = nombre_Completo;
    }

    public void setNo_Documento(String no_Documento) {
        this.no_Documento = no_Documento;
    }

    public void setFecha_Nacimiento(String fecha_Nacimiento) {
        this.fecha_Nacimiento = fecha_Nacimiento;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setCertificacion(String certificacion) {
        this.certificacion = certificacion;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
