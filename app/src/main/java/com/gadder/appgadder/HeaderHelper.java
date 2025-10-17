package com.gadder.appgadder;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;

import androidx.appcompat.app.AlertDialog;

import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Views.AsistenciaDeportista;
import com.gadder.appgadder.Views.AsistenciaEntrenador;
import com.gadder.appgadder.Views.EquipoDeportista;
import com.gadder.appgadder.Views.EquipoEntrenador;
import com.gadder.appgadder.Views.EvaluacionesDeportista;
import com.gadder.appgadder.Views.EvaluacionesEntrenador;
import com.gadder.appgadder.Views.Home;
import com.gadder.appgadder.Views.LesionesAntesDeportista;
import com.gadder.appgadder.Views.LesionesAntesEntrenador;
import com.gadder.appgadder.Views.LesionesDespuesDeportista;
import com.gadder.appgadder.Views.LesionesDespuesEntrenador;
import com.gadder.appgadder.Views.PlanDeportista;
import com.gadder.appgadder.Views.PlanEntrenador;
import com.google.android.material.button.MaterialButton;

public class HeaderHelper {

    public static void setupHeader(Activity activity, ImageView menuOpciones) {
        if (menuOpciones == null) return;

        SessionManager session = new SessionManager(activity);
        String rol = session.getRol();

        menuOpciones.setOnClickListener(view -> {
            PopupMenu popupMenu = new PopupMenu(activity, menuOpciones);
            popupMenu.getMenuInflater().inflate(R.menu.menu_popup, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();

                if (id == R.id.menu_equipo) {
                    if ("Deportista".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(EquipoEntrenador.class)) {
                        activity.startActivity(new Intent(activity, EquipoDeportista.class));
                    }
                    if ("Entrenador".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(EquipoEntrenador.class)) {
                        activity.startActivity(new Intent(activity, EquipoEntrenador.class));
                    }
                    return true;
                }
//aqui iba lo de lesiones

                if (id == R.id.menu_plan_entrenamiento) {
                    if ("Deportista".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(PlanDeportista.class)) {
                        activity.startActivity(new Intent(activity, PlanDeportista.class));
                    }
                    if ("Entrenador".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(PlanEntrenador.class)) {
                        activity.startActivity(new Intent(activity, PlanEntrenador.class));
                    }
                    return true;
                }

                if (id == R.id.menu_evaluaciones) {
                    if ("Deportista".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(EvaluacionesDeportista.class)) {
                        activity.startActivity(new Intent(activity, EvaluacionesDeportista.class));
                    }
                    if ("Entrenador".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(EvaluacionesEntrenador.class)) {
                        activity.startActivity(new Intent(activity, EvaluacionesEntrenador.class));
                    }
                    return true;
                }

                if (id == R.id.menu_asistencia) {
                    if ("Deportista".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(AsistenciaDeportista.class)) {
                        activity.startActivity(new Intent(activity, AsistenciaDeportista.class));
                    }
                    if ("Entrenador".equalsIgnoreCase(rol) &&
                            !activity.getClass().equals(AsistenciaEntrenador.class)) {
                        activity.startActivity(new Intent(activity, AsistenciaEntrenador.class));
                    }
                    return true;
                }

                if (id == R.id.menu_cerrar_sesion) {
                    mostrarDialogoCerrarSesion(activity, session);
                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }

    private static void mostrarDialogoCerrarSesion(Activity activity, SessionManager session) {
        LayoutInflater inflater = activity.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_cerrar_sesion, null);

        AlertDialog dialog = new AlertDialog.Builder(activity, R.style.Theme_Material3_Dialog)
                .setView(dialogView)
                .create();

        MaterialButton btnCancelar = dialogView.findViewById(R.id.boton_cancelar);
        MaterialButton btnSi = dialogView.findViewById(R.id.boton_si);

        btnCancelar.setOnClickListener(v -> dialog.dismiss());

        btnSi.setOnClickListener(v -> {
            session.cerrarsesion();
            Intent intent = new Intent(activity, Home.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            activity.startActivity(intent);
            activity.finish();
            dialog.dismiss();
        });

        dialog.show();
    }
}
