package com.gadder.appgadder.Model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DashDeportistaModel {

    @SerializedName("entrenador")
    private Entrenador_model entrenador;

    @SerializedName("equipo")
    private EquipoModel equipo;

    @SerializedName("cronograma")
    private List<CronogramaModel> cronograma;

    public DashDeportistaModel() {}

    public Entrenador_model getEntrenador() { return entrenador; }
    public void setEntrenador(Entrenador_model entrenador) { this.entrenador = entrenador; }

    public EquipoModel getEquipo() { return equipo; }
    public void setEquipo(EquipoModel equipo) { this.equipo = equipo; }

    public List<CronogramaModel> getCronograma() { return cronograma; }
    public void setCronograma(List<CronogramaModel> cronograma) { this.cronograma = cronograma; }
}

