package com.gadder.appgadder.Model;

import java.io.Serializable;
import java.util.List;

public class EvaluacionEntrenadorModel implements Serializable {
    public int ID_Evaluacion_De;
    public String fecha;
    public String resultados;
    public String observaciones;
    public String tipo_Evaluacion;
    public int ID_Deportista;
    public int ID_Entrenador;
    public String createdAt;
    public String updatedAt;
    public EntrenadorSimple entrenador;
    public DeportistaSimple deportista;
    public List<EvaluacionFisicaModel> evaluacion_fisica;
    public List<EvaluacionTecnicaModel> evaluacion_tecnica;

    public static class EntrenadorSimple implements Serializable {
        public int ID_Entrenador;
        public String nombre_Completo;
    }

    public static class DeportistaSimple implements Serializable {
        public int ID_Deportista;
        public String nombre_Completo;
        public String posicion;
        public String dorsal;
    }
}


