package com.gadder.appgadder.Views;


import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.gadder.appgadder.Model.EvaluacionEntrenadorModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EvaluacionApi;
import com.gadder.appgadder.R;

import java.util.List;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class EvaluacionDeportistaDetalle extends AppCompatActivity {

    private TextView tvTitulo, tvNombre;
    private TextView tvResumenDeportiva, tvResumenFisica, tvResumenTecnica;

    // Deportiva detalle
    private TextView tvDepFecha, tvDepResultados, tvDepObservaciones;

    // Física detalle
    private TextView tvFisPeso, tvFisEstatura, tvFisImc, tvFisTasaCorporal,
            tvFisSprint, tvFisNavette, tvFisHombro, tvFisAgilidad;

    // Técnica detalle
    private TextView tvTecSaque, tvTecPot1, tvTecTec1, tvTecConsistencia, tvTecDificultad,
            tvTecRecepcion, tvTecTec2, tvTecPrecision, tvTecControl, tvTecDesplazamiento,
            tvTecAtaque, tvTecTec3, tvTecPot2, tvTecDireccion, tvTecColocacion,
            tvTecVariedad, tvTecBloqueo, tvTecDefensa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluacion_deportista_detalle);

        tvTitulo = findViewById(R.id.tvTitulo);
        tvNombre = findViewById(R.id.tvNombre);
        tvResumenDeportiva = findViewById(R.id.tvDeportiva);
        tvResumenFisica = findViewById(R.id.tvFisica);
        tvResumenTecnica = findViewById(R.id.tvTecnica);

        // Mapear ids de detalle
        tvDepFecha = findViewById(R.id.tvDepFecha);
        tvDepResultados = findViewById(R.id.tvDepResultados);
        tvDepObservaciones = findViewById(R.id.tvDepObservaciones);

        tvFisPeso = findViewById(R.id.tvFisPeso);
        tvFisEstatura = findViewById(R.id.tvFisEstatura);
        tvFisImc = findViewById(R.id.tvFisImc);
        tvFisTasaCorporal = findViewById(R.id.tvFisTasaCorporal);
        tvFisSprint = findViewById(R.id.tvFisSprint);
        tvFisNavette = findViewById(R.id.tvFisNavette);
        tvFisHombro = findViewById(R.id.tvFisHombro);
        tvFisAgilidad = findViewById(R.id.tvFisAgilidad);

        tvTecSaque = findViewById(R.id.tvTecSaque);
        tvTecPot1 = findViewById(R.id.tvTecPot1);
        tvTecTec1 = findViewById(R.id.tvTecTec1);
        tvTecConsistencia = findViewById(R.id.tvTecConsistencia);
        tvTecDificultad = findViewById(R.id.tvTecDificultad);
        tvTecRecepcion = findViewById(R.id.tvTecRecepcion);
        tvTecTec2 = findViewById(R.id.tvTecTec2);
        tvTecPrecision = findViewById(R.id.tvTecPrecision);
        tvTecControl = findViewById(R.id.tvTecControl);
        tvTecDesplazamiento = findViewById(R.id.tvTecDesplazamiento);
        tvTecAtaque = findViewById(R.id.tvTecAtaque);
        tvTecTec3 = findViewById(R.id.tvTecTec3);
        tvTecPot2 = findViewById(R.id.tvTecPot2);
        tvTecDireccion = findViewById(R.id.tvTecDireccion);
        tvTecColocacion = findViewById(R.id.tvTecColocacion);
        tvTecVariedad = findViewById(R.id.tvTecVariedad);
        tvTecBloqueo = findViewById(R.id.tvTecBloqueo);
        tvTecDefensa = findViewById(R.id.tvTecDefensa);

        int idDeportista = getIntent().getIntExtra("idDeportista", -1);
        String nombre = getIntent().getStringExtra("nombreDeportista");
        tvTitulo.setText("Evaluaciones");
        tvNombre.setText(nombre != null ? nombre : "");

        cargarEvaluaciones(idDeportista);
    }

    private void cargarEvaluaciones(int idDeportista) {
        Retrofit retrofit = ApiClient.getClient();
        EvaluacionApi api = retrofit.create(EvaluacionApi.class);
        // Se obtiene por entrenador y se filtra por deportista
        // Para mantener el acoplamiento con seguridad, usamos el ID del entrenador desde SessionManager si es necesario.
        // Pero aquí reusaremos el endpoint y filtraremos localmente por el deportista seleccionado.

        // Tomamos un valor grande a filtrar client-side: idealmente habría endpoint por deportista.
        int idEntrenador = new SessionManager(this).getIdEntrenador();
        api.getEvaluacionesByEntrenador(idEntrenador).enqueue(new Callback<List<EvaluacionEntrenadorModel>>() {
            @Override
            public void onResponse(Call<List<EvaluacionEntrenadorModel>> call, Response<List<EvaluacionEntrenadorModel>> response) {
                if (!response.isSuccessful() || response.body() == null) return;
                List<EvaluacionEntrenadorModel> delDeportista = response.body().stream()
                        .filter(e -> e.ID_Deportista == idDeportista)
                        .collect(Collectors.toList());


                EvaluacionEntrenadorModel dep = delDeportista.stream()
                        .filter(e -> "DEPORTIVA".equalsIgnoreCase(e.tipo_Evaluacion))
                        .reduce((first, second) -> second)
                        .orElse(null);
                if (dep != null) {
                    tvDepFecha.setText(nullSafe(dep.fecha));
                    tvDepResultados.setText(nullSafe(dep.resultados));
                    tvDepObservaciones.setText(nullSafe(dep.observaciones));
                    tvResumenDeportiva.setText(brief(dep.resultados, dep.observaciones));
                } else {
                    tvDepFecha.setText("");
                    tvDepResultados.setText("Sin registros");
                    tvDepObservaciones.setText("");
                    tvResumenDeportiva.setText("Sin registros");
                }

                // Física: buscamos el primer bloque con datos y lo mostramos
                EvaluacionEntrenadorModel conFisica = delDeportista.stream()
                        .filter(e -> e.evaluacion_fisica != null && !e.evaluacion_fisica.isEmpty())
                        .findFirst().orElse(null);
                if (conFisica != null) {
                    com.gadder.appgadder.Model.EvaluacionFisicaModel f = conFisica.evaluacion_fisica.get(0);
                    tvFisPeso.setText(nullSafe(f.peso));
                    tvFisEstatura.setText(nullSafe(f.estatura));
                    tvFisImc.setText(nullSafe(f.imc));
                    tvFisTasaCorporal.setText(nullSafe(f.tasa_Corporal));
                    tvFisSprint.setText(nullSafe(f.sprint));
                    tvFisNavette.setText(String.valueOf(f.test_Course_Navette));
                    tvFisHombro.setText(nullSafe(f.flexibilidad_Hombro));
                    tvFisAgilidad.setText(nullSafe(f.agilidad));
                    tvResumenFisica.setText(resumenFisica(f));
                } else {
                    tvFisPeso.setText(""); tvFisEstatura.setText(""); tvFisImc.setText(""); tvFisTasaCorporal.setText("");
                    tvFisSprint.setText(""); tvFisNavette.setText(""); tvFisHombro.setText(""); tvFisAgilidad.setText("");
                    tvResumenFisica.setText("Sin registros");
                }

                // Técnica: similar, tomamos el primer bloque con datos
                EvaluacionEntrenadorModel conTecnica = delDeportista.stream()
                        .filter(e -> e.evaluacion_tecnica != null && !e.evaluacion_tecnica.isEmpty())
                        .findFirst().orElse(null);
                if (conTecnica != null) {
                    com.gadder.appgadder.Model.EvaluacionTecnicaModel t = conTecnica.evaluacion_tecnica.get(0);
                    tvTecSaque.setText(nullSafe(t.SAQUE));
                    tvTecPot1.setText(nullSafe(t.potencia_1));
                    tvTecTec1.setText(nullSafe(t.tecnica_1));
                    tvTecConsistencia.setText(nullSafe(t.consistencia));
                    tvTecDificultad.setText(nullSafe(t.dificultad));
                    tvTecRecepcion.setText(nullSafe(t.RECEPCION));
                    tvTecTec2.setText(nullSafe(t.tecnica_2));
                    tvTecPrecision.setText(nullSafe(t.presicion));
                    tvTecControl.setText(nullSafe(t.control));
                    tvTecDesplazamiento.setText(nullSafe(t.desplazamiento));
                    tvTecAtaque.setText(nullSafe(t.ATAQUE));
                    tvTecTec3.setText(nullSafe(t.tecnica_3));
                    tvTecPot2.setText(nullSafe(t.potencia_2));
                    tvTecDireccion.setText(nullSafe(t.direccion));
                    tvTecColocacion.setText(nullSafe(t.colocacion));
                    tvTecVariedad.setText(nullSafe(t.variedad_De_Golpes));
                    tvTecBloqueo.setText(nullSafe(t.BLOQUEO));
                    tvTecDefensa.setText(nullSafe(t.DEFENSA));
                    tvResumenTecnica.setText(resumenTecnica(t));
                } else {
                    tvTecSaque.setText(""); tvTecPot1.setText(""); tvTecTec1.setText(""); tvTecConsistencia.setText(""); tvTecDificultad.setText("");
                    tvTecRecepcion.setText(""); tvTecTec2.setText(""); tvTecPrecision.setText(""); tvTecControl.setText(""); tvTecDesplazamiento.setText("");
                    tvTecAtaque.setText(""); tvTecTec3.setText(""); tvTecPot2.setText(""); tvTecDireccion.setText(""); tvTecColocacion.setText("");
                    tvTecVariedad.setText(""); tvTecBloqueo.setText(""); tvTecDefensa.setText("");
                    tvResumenTecnica.setText("Sin registros");
                }
            }

            @Override
            public void onFailure(Call<List<EvaluacionEntrenadorModel>> call, Throwable t) { }
        });
    }

    private static String nullSafe(String s) {
        return s == null ? "" : s;
    }

    private static String brief(String resultados, String observaciones) {
        String base = resultados == null ? "" : resultados;
        if (observaciones != null && !observaciones.isEmpty()) {
            if (!base.isEmpty()) base += ". ";
            base += observaciones;
        }
        return base.isEmpty() ? "Sin registros" : base;
    }

    private static String resumenFisica(com.gadder.appgadder.Model.EvaluacionFisicaModel f) {
        return String.format("Sprint %s • Navette %s • Agilidad %s", nullOrDash(f.sprint), f.test_Course_Navette, nullOrDash(f.agilidad));
    }

    private static String resumenTecnica(com.gadder.appgadder.Model.EvaluacionTecnicaModel t) {
        return String.format("Saque %s • Recepción %s • Ataque %s", nullOrDash(t.SAQUE), nullOrDash(t.RECEPCION), nullOrDash(t.ATAQUE));
    }

    private static String nullOrDash(String s) {
        return s == null || s.isEmpty() ? "-" : s;
    }
}