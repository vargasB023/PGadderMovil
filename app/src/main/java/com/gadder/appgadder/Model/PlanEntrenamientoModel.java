package com.gadder.appgadder.Model;

import java.util.List;

public class PlanEntrenamientoModel {
    public int ID_Plan;
    public String nombre_Plan;
    public String objetivo;
    public String duracion;
    public String fecha_inicio;
    public String fecha_fin;
    public String estado;
    public int ID_Entrenador;
    public int ID_Equipo;
    public String createdAt;
    public String updatedAt;
    public List<Microciclo> microciclo;
    public Equipo equipo;
    public String nombre_equipo;

    public static class Microciclo {
        public int ID_Microciclo;
        public String nombre_Microciclo;
        public String fecha_Inicio;
        public String fecha_Fin;
        public String descripcion;
        public String objetivos;
        public String intensidad;
        public String createdAt;
        public String updatedAt;
        public List<Sesion> sesion;
    }

    public static class Sesion {
        public int ID_Sesion;
        public String hora_Inicio;
        public String hora_Fin;
        public String objetivo;
        public String observaciones;
        public int ID_Entrenador;
        public String createdAt;
        public String updatedAt;
        public RelMicrocicloSesion Rel_Microciclo_Sesion;
        public List<Ejercicio> ejercicio;
    }

    public static class RelMicrocicloSesion {
        public int dia_Semana;
    }

    public static class Ejercicio {
        public int ID_Ejercicio;
        public String nombre_Ejer;
        public String descripcion;
        public String tipo_Ejer;
        public String createdAt;
        public String updatedAt;
        public RelEjercicioSesion rel_Ejercicio_Sesion;
    }

    public static class RelEjercicioSesion {
        public String fase;
        public int orden;
        public int series;
        public int repeticiones;
        public int duracion_min;
        public String observaciones;
    }

    public static class Equipo {
        public String Nombre_Equipo;
    }

    // Getters
    public int getID_Plan() {
        return ID_Plan;
    }

    public String getNombre_Plan() {
        return nombre_Plan;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getDuracion() {
        return duracion;
    }

    public String getFecha_inicio() {
        return fecha_inicio;
    }

    public String getFecha_fin() {
        return fecha_fin;
    }

    public String getEstado() {
        return estado;
    }

    public int getID_Entrenador() {
        return ID_Entrenador;
    }

    public int getID_Equipo() {
        return ID_Equipo;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public List<Microciclo> getMicrociclo() {
        return microciclo;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public String getNombre_equipo() {
        return nombre_equipo;
    }

    // Método helper para obtener el nombre del equipo
    public String getNombreEquipo() {
        if (equipo != null && equipo.Nombre_Equipo != null) {
            return equipo.Nombre_Equipo;
        }
        return nombre_equipo != null ? nombre_equipo : "Equipo no especificado";
    }

    // Método helper para obtener el día de la semana en texto
    public static String getDiaSemana(int diaSemana) {
        switch (diaSemana) {
            case 1: return "Lunes";
            case 2: return "Martes";
            case 3: return "Miércoles";
            case 4: return "Jueves";
            case 5: return "Viernes";
            case 6: return "Sábado";
            case 7: return "Domingo";
            default: return "Día no especificado";
        }
    }
}
