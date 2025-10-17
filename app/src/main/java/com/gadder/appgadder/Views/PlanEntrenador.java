package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.EjercicioAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.PlanEntrenamientoModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.Network.PlanEntrenamientoApi;
import com.gadder.appgadder.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlanEntrenador extends AppCompatActivity {

    private static final String TAG = "PlanEntrenador";
    
    // UI Components
    private Spinner spinnerEquipos;
    private TextView tvNombrePlan, tvObjetivo, tvDuracion, tvFechaInicio, tvFechaFin, tvEstado;
    private TextView tvNombreMicrociclo, tvFechaMicrociclo, tvDescripcionMicrociclo, tvObjetivosMicrociclo, tvIntensidadMicrociclo;
    private TextView tvDiaSesion, tvHorarioSesion, tvObjetivoSesion, tvObservacionesSesion;
    private TextView tvDebugEjercicios;
    private RecyclerView recyclerViewEjercicios;
    private ProgressBar progressBar;
    
    // Data
    private List<EquipoModelEquipo> equipos;
    private List<PlanEntrenamientoModel> planesCompletos;
    private List<String> nombresEquipos;
    private EjercicioAdapter ejercicioAdapter;
    private PlanEntrenamientoModel planActual;
    private SessionManager session;
    private int idEntrenador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_plan_entrenador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        // Inicializar sesión
        session = new SessionManager(this);
        idEntrenador = session.getIdEntrenador();
        
        if (idEntrenador == -1) {
            Toast.makeText(this, "Error: ID de entrenador no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        initViews();
        setupRecyclerView();
        cargarEquipos();
    }

    private void initViews() {
        spinnerEquipos = findViewById(R.id.spinnerEquipos);
        tvNombrePlan = findViewById(R.id.tvNombrePlan);
        tvObjetivo = findViewById(R.id.tvObjetivo);
        tvDuracion = findViewById(R.id.tvDuracion);
        tvFechaInicio = findViewById(R.id.tvFechaInicio);
        tvFechaFin = findViewById(R.id.tvFechaFin);
        tvEstado = findViewById(R.id.tvEstado);
        tvNombreMicrociclo = findViewById(R.id.tvNombreMicrociclo);
        tvFechaMicrociclo = findViewById(R.id.tvFechaMicrociclo);
        tvDescripcionMicrociclo = findViewById(R.id.tvDescripcionMicrociclo);
        tvObjetivosMicrociclo = findViewById(R.id.tvObjetivosMicrociclo);
        tvIntensidadMicrociclo = findViewById(R.id.tvIntensidadMicrociclo);
        tvDiaSesion = findViewById(R.id.tvDiaSesion);
        tvHorarioSesion = findViewById(R.id.tvHorarioSesion);
        tvObjetivoSesion = findViewById(R.id.tvObjetivoSesion);
        tvObservacionesSesion = findViewById(R.id.tvObservacionesSesion);
        tvDebugEjercicios = findViewById(R.id.tvDebugEjercicios);
        recyclerViewEjercicios = findViewById(R.id.recyclerViewEjercicios);
        progressBar = findViewById(R.id.progressBar);

        // Configurar spinner
        spinnerEquipos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (equipos != null && position > 0 && position <= equipos.size()) {
                    // position > 0 porque la primera opción es "Seleccione un equipo"
                    EquipoModelEquipo equipoSeleccionado = equipos.get(position - 1);
                    cargarPlanesPorEquipo(equipoSeleccionado.getID_Equipo());
                } else if (position == 0) {
                    // Limpiar datos cuando se selecciona "Seleccione un equipo"
                    limpiarDatos();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No hacer nada
            }
        });
    }

    private void setupRecyclerView() {
        ejercicioAdapter = new EjercicioAdapter(new ArrayList<>());
        recyclerViewEjercicios.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewEjercicios.setAdapter(ejercicioAdapter);
    }

    private void cargarEquipos() {
        progressBar.setVisibility(View.VISIBLE);
        
        EquipoApiEquipo api = ApiClient.getClient().create(EquipoApiEquipo.class);
        Call<List<EquipoModelEquipo>> call = api.getEquiposByEntrenador(idEntrenador);
        
        call.enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                progressBar.setVisibility(View.GONE);
                
                if (response.isSuccessful() && response.body() != null) {
                    equipos = response.body();
                    Log.d(TAG, "Equipos cargados: " + equipos.size());
                    configurarSpinnerEquipos();
                } else {
                    Toast.makeText(PlanEntrenador.this, 
                            "Error al cargar los equipos", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error response equipos: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(PlanEntrenador.this, 
                        "Error de conexión al cargar equipos: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error en la llamada de equipos: ", t);
            }
        });
    }

    private void cargarPlanesPorEquipo(int idEquipo) {
        progressBar.setVisibility(View.VISIBLE);
        
        PlanEntrenamientoApi api = ApiClient.getClient().create(PlanEntrenamientoApi.class);
        Call<List<PlanEntrenamientoModel>> call = api.obtenerPlanesPorEquipo(idEquipo);
        
        call.enqueue(new Callback<List<PlanEntrenamientoModel>>() {
            @Override
            public void onResponse(Call<List<PlanEntrenamientoModel>> call, Response<List<PlanEntrenamientoModel>> response) {
                progressBar.setVisibility(View.GONE);
                
                if (response.isSuccessful() && response.body() != null) {
                    planesCompletos = response.body();
                    Log.d(TAG, "Planes cargados para equipo " + idEquipo + ": " + planesCompletos.size());
                    
                    // Log para debuggear la estructura de datos
                    if (!planesCompletos.isEmpty()) {
                        PlanEntrenamientoModel plan = planesCompletos.get(0);
                        Log.d(TAG, "Plan: " + plan.getNombre_Plan());
                        Log.d(TAG, "Microciclos: " + (plan.getMicrociclo() != null ? plan.getMicrociclo().size() : 0));
                        
                        if (plan.getMicrociclo() != null && !plan.getMicrociclo().isEmpty()) {
                            PlanEntrenamientoModel.Microciclo micro = plan.getMicrociclo().get(0);
                            Log.d(TAG, "Sesiones en microciclo: " + (micro.sesion != null ? micro.sesion.size() : 0));
                            
                            if (micro.sesion != null && !micro.sesion.isEmpty()) {
                                PlanEntrenamientoModel.Sesion sesion = micro.sesion.get(0);
                                Log.d(TAG, "Ejercicios en sesión: " + (sesion.ejercicio != null ? sesion.ejercicio.size() : 0));
                            }
                        }
                        
                        planActual = plan;
                        mostrarPlanSeleccionado();
                    } else {
                        Toast.makeText(PlanEntrenador.this, 
                                "No hay planes de entrenamiento para este equipo", Toast.LENGTH_SHORT).show();
                        limpiarDatos();
                    }
                } else {
                    Toast.makeText(PlanEntrenador.this, 
                            "Error al cargar los planes de entrenamiento", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error response planes: " + response.code());
                    limpiarDatos();
                }
            }

            @Override
            public void onFailure(Call<List<PlanEntrenamientoModel>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(PlanEntrenador.this, 
                        "Error de conexión al cargar planes: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Error en la llamada de planes: ", t);
                limpiarDatos();
            }
        });
    }

    private void configurarSpinnerEquipos() {
        nombresEquipos = new ArrayList<>();
        nombresEquipos.add("Seleccione un equipo"); // Primera opción por defecto
        
        if (equipos != null) {
            for (EquipoModelEquipo equipo : equipos) {
                nombresEquipos.add(equipo.getNombre_Equipo());
            }
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, nombresEquipos);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEquipos.setAdapter(adapter);
    }

    private void mostrarPlanSeleccionado() {
        if (planActual == null) return;

        // Mostrar información del plan
        tvNombrePlan.setText(planActual.getNombre_Plan());
        tvObjetivo.setText(planActual.getObjetivo());
        tvDuracion.setText(planActual.getDuracion() + " Semanas");
        tvFechaInicio.setText(formatearFecha(planActual.getFecha_inicio()));
        tvFechaFin.setText(formatearFecha(planActual.getFecha_fin()));
        tvEstado.setText(planActual.getEstado());

        // Mostrar información del primer microciclo si existe
        if (planActual.getMicrociclo() != null && !planActual.getMicrociclo().isEmpty()) {
            PlanEntrenamientoModel.Microciclo microciclo = planActual.getMicrociclo().get(0);
            tvNombreMicrociclo.setText(microciclo.nombre_Microciclo);
            tvFechaMicrociclo.setText(formatearFecha(microciclo.fecha_Inicio) + " - " + formatearFecha(microciclo.fecha_Fin));
            tvDescripcionMicrociclo.setText(microciclo.descripcion);
            tvObjetivosMicrociclo.setText(microciclo.objetivos);
            tvIntensidadMicrociclo.setText(microciclo.intensidad);

            // Mostrar información de la primera sesión si existe
            if (microciclo.sesion != null && !microciclo.sesion.isEmpty()) {
                PlanEntrenamientoModel.Sesion sesion = microciclo.sesion.get(0);
                tvDiaSesion.setText(PlanEntrenamientoModel.getDiaSemana(sesion.Rel_Microciclo_Sesion.dia_Semana));
                tvHorarioSesion.setText(formatearHora(sesion.hora_Inicio) + " - " + formatearHora(sesion.hora_Fin));
                tvObjetivoSesion.setText(sesion.objetivo);
                tvObservacionesSesion.setText(sesion.observaciones);

                // Recopilar todos los ejercicios de todas las sesiones
                List<PlanEntrenamientoModel.Ejercicio> todosLosEjercicios = new ArrayList<>();
                for (PlanEntrenamientoModel.Sesion s : microciclo.sesion) {
                    if (s.ejercicio != null && !s.ejercicio.isEmpty()) {
                        todosLosEjercicios.addAll(s.ejercicio);
                    }
                }

                // Mostrar ejercicios
                if (!todosLosEjercicios.isEmpty()) {
                    Log.d(TAG, "Ejercicios encontrados en total: " + todosLosEjercicios.size());
                    ejercicioAdapter.actualizarEjercicios(todosLosEjercicios);
                    tvDebugEjercicios.setText("(" + todosLosEjercicios.size() + ")");
                } else {
                    Log.d(TAG, "No hay ejercicios en ninguna sesión");
                    ejercicioAdapter.actualizarEjercicios(new ArrayList<>());
                    tvDebugEjercicios.setText("(0)");
                }
            } else {
                limpiarDatosSesion();
            }
        } else {
            limpiarDatosMicrociclo();
        }
    }

    private void limpiarDatosMicrociclo() {
        tvNombreMicrociclo.setText("");
        tvFechaMicrociclo.setText("");
        tvDescripcionMicrociclo.setText("");
        tvObjetivosMicrociclo.setText("");
        tvIntensidadMicrociclo.setText("");
        limpiarDatosSesion();
    }

    private void limpiarDatos() {
        tvNombrePlan.setText("");
        tvObjetivo.setText("");
        tvDuracion.setText("");
        tvFechaInicio.setText("");
        tvFechaFin.setText("");
        tvEstado.setText("");
        limpiarDatosMicrociclo();
    }

    private void limpiarDatosSesion() {
        tvDiaSesion.setText("");
        tvHorarioSesion.setText("");
        tvObjetivoSesion.setText("");
        tvObservacionesSesion.setText("");
        tvDebugEjercicios.setText("(0)");
        ejercicioAdapter.actualizarEjercicios(new ArrayList<>());
    }

    private String formatearFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return "Fecha no disponible";
        }
        
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            Date date = inputFormat.parse(fecha);
            return outputFormat.format(date);
        } catch (ParseException e) {
            Log.e(TAG, "Error al formatear fecha: " + fecha, e);
            return fecha;
        }
    }

    private String formatearHora(String hora) {
        if (hora == null || hora.trim().isEmpty()) {
            return "Hora no disponible";
        }
        
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
            Date date = inputFormat.parse(hora);
            return outputFormat.format(date);
        } catch (ParseException e) {
            Log.e(TAG, "Error al formatear hora: " + hora, e);
            return hora;
        }
    }
}