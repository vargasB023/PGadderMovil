package com.gadder.appgadder.Helper;

import com.gadder.appgadder.Model.DashEntrenadorDeportistaModel;
import com.gadder.appgadder.Model.PerfilDeportistaSimple;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardHelper {

    public static void asignarFotosDePerfil(List<DashEntrenadorDeportistaModel> deportistas,
                                            List<PerfilDeportistaSimple> perfiles) {
        Map<Integer, String> mapaFotos = new HashMap<>();
        for (PerfilDeportistaSimple perfil : perfiles) {
            mapaFotos.put(perfil.getIdDeportista(), perfil.getFotoPerfil());
        }

        for (DashEntrenadorDeportistaModel dep : deportistas) {
            if (mapaFotos.containsKey(dep.getIdDeportista())) {
                dep.setFoto(mapaFotos.get(dep.getIdDeportista()));
            }
        }
    }
}
