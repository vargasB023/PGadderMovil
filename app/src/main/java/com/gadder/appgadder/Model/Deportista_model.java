package com.gadder.appgadder.Model;

public class Deportista_model {
    public String nombre_Completo;
    public String no_Documento;
    public String fecha_Nacimiento; // YYYY-MM-DD
    public String genero;
    public String direccion;
    public String telefono;
    public String email;
    public String contrasena;
    public String eps;
    public String posicion;
    public String dorsal;
    public String tipo_De_Sangre;
    public String alergias;
    public String nombre_Contacto;
    public String parentesco_Contacto;
    public String telefono_Contacto;


    public Deportista_model(String nombre_Completo, String no_Documento, String fecha_Nacimiento, String genero, String direccion, String telefono, String email, String contrasena, String eps, String posicion, String dorsal, String tipo_De_Sangre, String alergias, String nombre_Contacto, String parentesco_Contacto, String telefono_Contacto) {
        this.nombre_Completo = nombre_Completo;
        this.no_Documento = no_Documento;
        this.fecha_Nacimiento = fecha_Nacimiento;
        this.genero = genero;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
        this.eps = eps;
        this.posicion = posicion;
        this.dorsal = dorsal;
        this.tipo_De_Sangre = tipo_De_Sangre;
        this.alergias = alergias;
        this.nombre_Contacto = nombre_Contacto;
        this.parentesco_Contacto = parentesco_Contacto;
        this.telefono_Contacto = telefono_Contacto;
    }

    //GETTERS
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

    public String getEmail() {
        return email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getEps() {
        return eps;
    }

    public String getPosicion() {
        return posicion;
    }

    public String getDorsal() {
        return dorsal;
    }

    public String getTipo_De_Sangre() {
        return tipo_De_Sangre;
    }

    public String getAlergias() {
        return alergias;
    }

    public String getNombre_Contacto() {
        return nombre_Contacto;
    }

    public String getParentesco_Contacto() {
        return parentesco_Contacto;
    }

    public String getTelefono_Contacto() {
        return telefono_Contacto;
    }

    //SETTERS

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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setDorsal(String dorsal) {
        this.dorsal = dorsal;
    }

    public void setTipo_De_Sangre(String tipo_De_Sangre) {
        this.tipo_De_Sangre = tipo_De_Sangre;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public void setNombre_Contacto(String nombre_Contacto) {
        this.nombre_Contacto = nombre_Contacto;
    }

    public void setParentesco_Contacto(String parentesco_Contacto) {
        this.parentesco_Contacto = parentesco_Contacto;
    }

    public void setTelefono_Contacto(String telefono_Contacto) {
        this.telefono_Contacto = telefono_Contacto;
    }
}