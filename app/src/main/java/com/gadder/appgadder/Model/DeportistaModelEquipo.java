package com.gadder.appgadder.Model;

import java.io.Serializable;

public class DeportistaModelEquipo implements Serializable {
    private int ID_Deportista;
    private String no_Documento;
    private String nombre_Completo;
    private String fecha_Nacimiento;
    private String genero;
    private String direccion;
    private String telefono;
    private String eps;
    private String posicion;
    private String dorsal;
    private String tipo_De_Sangre;
    private String alergias;
    private String nombre_Contacto;
    private String parentesco_Contacto;
    private String telefono_Contacto;
    private RelDeportistaEquipo Rel_Deportista_Equipo;

    // Getters y Setters
    public int getID_Deportista() { return ID_Deportista; }
    public void setID_Deportista(int ID_Deportista) { this.ID_Deportista = ID_Deportista; }

    public String getNo_Documento() { return no_Documento; }
    public void setNo_Documento(String no_Documento) { this.no_Documento = no_Documento; }

    public String getNombre_Completo() { return nombre_Completo; }
    public void setNombre_Completo(String nombre_Completo) { this.nombre_Completo = nombre_Completo; }

    public String getFecha_Nacimiento() { return fecha_Nacimiento; }
    public void setFecha_Nacimiento(String fecha_Nacimiento) { this.fecha_Nacimiento = fecha_Nacimiento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEps() { return eps; }
    public void setEps(String eps) { this.eps = eps; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public String getDorsal() { return dorsal; }
    public void setDorsal(String dorsal) { this.dorsal = dorsal; }

    public String getTipo_De_Sangre() { return tipo_De_Sangre; }
    public void setTipo_De_Sangre(String tipo_De_Sangre) { this.tipo_De_Sangre = tipo_De_Sangre; }

    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) { this.alergias = alergias; }

    public String getNombre_Contacto() { return nombre_Contacto; }
    public void setNombre_Contacto(String nombre_Contacto) { this.nombre_Contacto = nombre_Contacto; }

    public String getParentesco_Contacto() { return parentesco_Contacto; }
    public void setParentesco_Contacto(String parentesco_Contacto) { this.parentesco_Contacto = parentesco_Contacto; }

    public String getTelefono_Contacto() { return telefono_Contacto; }
    public void setTelefono_Contacto(String telefono_Contacto) { this.telefono_Contacto = telefono_Contacto; }

    public RelDeportistaEquipo getRel_Deportista_Equipo() { return Rel_Deportista_Equipo; }
    public void setRel_Deportista_Equipo(RelDeportistaEquipo Rel_Deportista_Equipo) { this.Rel_Deportista_Equipo = Rel_Deportista_Equipo; }
}
