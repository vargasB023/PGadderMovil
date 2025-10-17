package com.gadder.appgadder.Model;

public class LesionModel {
    private int id;
    private int idDeportista; // 🔹 nuevo campo
    private boolean esAntes;
    private String tipoAntes;
    private String fechaAntes;
    private String detallesAntes;
    private String posicionAntes;
    private String gravedadAntes;
    private String tipoDespues;
    private String fechaDespues;
    private String detallesDespues;
    private String eventoDespues;
    private String gravedadDespues;

    // Constructor para lesiones ANTES
    public LesionModel(int id, int idDeportista, String tipo, String fecha, String detalles, String posicion, String gravedad) {
        this.esAntes = true;
        this.id = id;
        this.idDeportista = idDeportista;
        this.tipoAntes = tipo;
        this.fechaAntes = fecha;
        this.detallesAntes = detalles;
        this.posicionAntes = posicion;
        this.gravedadAntes = gravedad;
    }

    // Constructor para lesiones DESPUÉS
    public LesionModel(int id, int idDeportista, String tipo, String fecha, String detalles, String evento, String gravedad, boolean despues) {
        this.esAntes = false;
        this.id = id;
        this.idDeportista = idDeportista;
        this.tipoDespues = tipo;
        this.fechaDespues = fecha;
        this.detallesDespues = detalles;
        this.eventoDespues = evento;
        this.gravedadDespues = gravedad;
    }

    public boolean esAntes() {
        return esAntes;
    }

    public int getId() {
        return id;
    }

    public int getIdDeportista() {
        return idDeportista;
    }

    public String getTipoAntes() { return tipoAntes; }
    public String getFechaAntes() { return fechaAntes; }
    public String getDetallesAntes() { return detallesAntes; }
    public String getPosicionAntes() { return posicionAntes; }
    public String getGravedadAntes() { return gravedadAntes; }

    public String getTipoDespues() { return tipoDespues; }
    public String getFechaDespues() { return fechaDespues; }
    public String getDetallesDespues() { return detallesDespues; }
    public String getEventoDespues() { return eventoDespues; }
    public String getGravedadDespues() { return gravedadDespues; }
}
