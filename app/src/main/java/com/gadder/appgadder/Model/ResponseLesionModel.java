package com.gadder.appgadder.Model;

import java.util.List;

public class ResponseLesionModel {
    private int ID_Deportista;
    private String no_Documento;
    private List<LesionAntesModel> h_lesiones_antes;
    private List<LesionDespuesModel> h_lesiones_despues;

    public int getID_Deportista() {
        return ID_Deportista;
    }

    public String getNo_Documento() {
        return no_Documento;
    }

    public List<LesionAntesModel> getH_lesiones_antes() {
        return h_lesiones_antes;
    }

    public List<LesionDespuesModel> getH_lesiones_despues() {
        return h_lesiones_despues;
    }

    public static class LesionAntesModel {
        private int ID_Lesiones_Antes;
        private String añadir_Lesion_Antes;
        private String fecha;
        private String detalles_Lesion;
        private String gravedad;
        private String posicion;

        public int getID_Lesiones_Antes() { return ID_Lesiones_Antes; }
        public String getAñadir_Lesion_Antes() { return añadir_Lesion_Antes; }
        public String getFecha() { return fecha; }
        public String getDetalles_Lesion() { return detalles_Lesion; }
        public String getGravedad() { return gravedad; }
        public String getPosicion() { return posicion; }
    }

    public static class LesionDespuesModel {
        private int ID_Lesiones_Despues;
        private String fecha_lesion;
        private String tipo_de_lesion_producida;
        private String detalles_lesion;
        private String tipo_evento_producido;
        private String gravedad;

        public int getID_Lesiones_Despues() { return ID_Lesiones_Despues; }
        public String getFecha_lesion() { return fecha_lesion; }
        public String getTipo_de_lesion_producida() { return tipo_de_lesion_producida; }
        public String getDetalles_lesion() { return detalles_lesion; }
        public String getTipo_evento_producido() { return tipo_evento_producido; }
        public String getGravedad() { return gravedad; }
    }
}
