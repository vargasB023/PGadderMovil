package com.gadder.appgadder;

import android.app.Activity;
import android.content.Intent;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Views.CronogramaDeportista;
import com.gadder.appgadder.Views.CronogramaDeportistaEquipo;
import com.gadder.appgadder.Views.CronogramaEntrenador;
import com.gadder.appgadder.Views.CronogramaEntrenadorEquipo;
import com.gadder.appgadder.Views.DashDeportista;
import com.gadder.appgadder.Views.DashEntrenador;
import com.gadder.appgadder.Views.NotificacionesDeportista;
import com.gadder.appgadder.Views.NotificacionesEntrenador;
import com.gadder.appgadder.Views.PerfilDeportista;
import com.gadder.appgadder.Views.PerfilEntrenador;

public class FooterHelper {

    public static void setupFooter(Activity activity, LinearLayout footer) {
        if (footer == null) return;

        SessionManager session = new SessionManager(activity);
        String rol = session.getRol();

        ImageView cronograma = footer.findViewById(R.id.footercronograma);
        ImageView home = footer.findViewById(R.id.footerinicio);
        ImageView perfil = footer.findViewById(R.id.footerperfil);

        Runnable resetSelection = () -> {
            if (cronograma != null) cronograma.setSelected(false);
            if (home != null) home.setSelected(false);
            if (perfil != null) perfil.setSelected(false);
        };

        // cronograma
        if (cronograma != null) {
            cronograma.setOnClickListener(v -> {
                resetSelection.run();
                cronograma.setSelected(true);

                if ("Deportista".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(CronogramaDeportistaEquipo.class)) {
                    Intent intent = new Intent(activity, CronogramaDeportistaEquipo.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    activity.startActivity(intent);
                }

                if ("Entrenador".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(CronogramaEntrenadorEquipo.class)) {
                    Intent intent = new Intent(activity, CronogramaEntrenadorEquipo.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    activity.startActivity(intent);
                }
            });
        }

        // dash
        if (home != null) {
            home.setOnClickListener(v -> {
                resetSelection.run();
                home.setSelected(true);

                if ("Deportista".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(DashDeportista.class)) {
                    Intent intent = new Intent(activity, DashDeportista.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    activity.startActivity(intent);
                }

                if ("Entrenador".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(DashEntrenador.class)) {
                    Intent intent = new Intent(activity, DashEntrenador.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    activity.startActivity(intent);
                }
            });
        }

        // perfil
        if (perfil != null) {
            perfil.setOnClickListener(v -> {
                resetSelection.run();
                perfil.setSelected(true);

                if ("Deportista".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(PerfilDeportista.class)) {
                    Intent intent = new Intent(activity, PerfilDeportista.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    intent.putExtra("idPerfilDeportista", session.getIdPerfilDeportista());
                    activity.startActivity(intent);
                }

                if ("Entrenador".equalsIgnoreCase(rol) &&
                        !activity.getClass().equals(PerfilEntrenador.class)) {
                    Intent intent = new Intent(activity, PerfilEntrenador.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                    intent.putExtra("idPerfilEntrenador", session.getIdPerfilEntrenador());
                    activity.startActivity(intent);
                }
            });
        }
    }
}
