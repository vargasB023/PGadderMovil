package com.gadder.appgadder.Model;

import java.util.List;

public class EvaluacionDeportistaModels {

    public static class EvaluacionRoot {
        public int ID_Evaluacion_De;
        public String fecha;
        public String resultados;
        public String observaciones;
        public String tipo_Evaluacion;
        public int ID_Deportista;
        public int ID_Entrenador;
        public DeportistaInfo deportista;
        public EntrenadorInfo entrenador;
        public List<EvaluacionFisica> evaluacion_fisica;
        public List<EvaluacionTecnica> evaluacion_tecnica;
    }

    public static class DeportistaInfo {
        public int ID_Deportista;
        public String nombre_Completo;
        public String posicion;
        public String dorsal;
    }

    public static class EntrenadorInfo {
        public int ID_Entrenador;
        public String nombre_Completo;
    }

    public static class EvaluacionFisica {
        public int ID_Evaluacion_Fisica;
        public String peso;
        public String estatura;
        public String imc;
        public String tasa_Corporal;
        public String sprint;
        public int test_Course_Navette;
        public String flexibilidad_Hombro;
        public String agilidad;
        public int ID_Evaluacion_De;
    }

    public static class EvaluacionTecnica {
        public int ID_EvaluacionTec;
        public String SAQUE;
        public String potencia_1;
        public String tecnica_1;
        public String consistencia;
        public String dificultad;
        public String RECEPCION;
        public String tecnica_2;
        public String presicion;
        public String control;
        public String desplazamiento;
        public String ATAQUE;
        public String tecnica_3;
        public String potencia_2;
        public String direccion;
        public String colocacion;
        public String variedad_De_Golpes;
        public String BLOQUEO;
        public String DEFENSA;
        public int ID_Evaluacion_De;
    }
}