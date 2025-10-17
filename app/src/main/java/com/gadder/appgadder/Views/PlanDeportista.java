package com.gadder.appgadder.Views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.PlanDeportistaAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.PlanEntrenamientoModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.Network.PlanEntrenamientoApi;
import com.gadder.appgadder.R;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class PlanDeportista extends AppCompatActivity {

    private static final String TAG = "PlanDeportista";
    
    // UI Components
    private RecyclerView recyclerPlanesDeportista;
    private ProgressBar progressBar;
    private TextView tvMensajeVacio;
    
    // Data
    private PlanDeportistaAdapter adapter;
    private SessionManager session;
    private int idDeportista;
    private int idEquipo;
    private List<PlanEntrenamientoModel> planes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan_deportista);

        // --- Sesión ---
        session = new SessionManager(this);
        idDeportista = session.getIdDeportista();

        if (idDeportista == -1) {
            Toast.makeText(this, "Error: ID de deportista no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // --- Header y Footer ---
        LinearLayout footer = findViewById(R.id.footer_app);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        // Inicializar componentes
        inicializarComponentes();
        
        // Configurar UI (siempre se ejecuta)
        configurarUI();
        
        // Verificar sesión y cargar datos
        verificarSesionYCargarDatos();
    }

    private void inicializarComponentes() {
        session = new SessionManager(this);
        planes = new ArrayList<>();
        adapter = new PlanDeportistaAdapter();
    }

    private void verificarSesionYCargarDatos() {
        idDeportista = session.getIdDeportista();
        idEquipo = session.getIdEquipoDeportista();
        
        Log.d(TAG, "ID Deportista: " + idDeportista);
        Log.d(TAG, "ID Equipo: " + idEquipo);
        
        if (idDeportista == -1) {
            Toast.makeText(this, "Error: ID de deportista no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        
        if (idEquipo == -1) {
            // Si no hay equipo asignado, cargar todos los planes disponibles
            Log.w(TAG, "No se encontró equipo asignado, cargando todos los planes");
            cargarTodosLosPlanes();
        } else {
            // Si hay equipo asignado, cargar planes del equipo
            Log.d(TAG, "Cargando planes del equipo: " + idEquipo);
            cargarPlanesDeportista();
        }
    }

    private void configurarUI() {
        // Configurar header y footer
        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        // Configurar RecyclerView
        recyclerPlanesDeportista = findViewById(R.id.recyclerPlanesDeportista);
        recyclerPlanesDeportista.setLayoutManager(new LinearLayoutManager(this));
        recyclerPlanesDeportista.setAdapter(adapter);

        // Configurar otros componentes
        progressBar = findViewById(R.id.progressBar);
        tvMensajeVacio = findViewById(R.id.tvMensajeVacio);

        // Configurar click listener del adapter
        adapter.setOnPlanClickListener(plan -> {
            // Aquí puedes navegar a una vista de detalle del plan si lo deseas
            Toast.makeText(this, "Plan seleccionado: " + plan.getNombre_Plan(), Toast.LENGTH_SHORT).show();
        });
    }

    private void cargarPlanesDeportista() {
        Log.d(TAG, "Iniciando carga de planes para deportista: " + idDeportista);
        mostrarCargando(true);
        
        Retrofit retrofit = ApiClient.getClient();
        PlanEntrenamientoApi api = retrofit.create(PlanEntrenamientoApi.class);
        
        // Obtener todos los planes y filtrar por deportista
        Call<List<PlanEntrenamientoModel>> call = api.obtenerPlanesEntrenamiento();
        
        call.enqueue(new Callback<List<PlanEntrenamientoModel>>() {
            @Override
            public void onResponse(Call<List<PlanEntrenamientoModel>> call, Response<List<PlanEntrenamientoModel>> response) {
                Log.d(TAG, "Respuesta recibida - Código: " + response.code());
                mostrarCargando(false);
                
                if (response.isSuccessful() && response.body() != null) {
                    List<PlanEntrenamientoModel> todosLosPlanes = response.body();
                    Log.d(TAG, "Total planes recibidos: " + todosLosPlanes.size());
                    
                    // Filtrar planes que corresponden al deportista
                    planes = filtrarPlanesPorDeportista(todosLosPlanes, idDeportista);
                    Log.d(TAG, "Planes filtrados para deportista: " + planes.size());
                    
                    adapter.actualizarPlanes(planes);
                    
                    if (planes.isEmpty()) {
                        Log.d(TAG, "No hay planes disponibles para este deportista");
                        mostrarMensajeVacio(true);
                    } else {
                        mostrarMensajeVacio(false);
                        Log.d(TAG, "Planes cargados para deportista " + idDeportista + ": " + planes.size());
                    }
                } else {
                    Log.e(TAG, "Error en respuesta: " + response.code() + " - " + response.message());
                    mostrarError("Error al cargar los planes de entrenamiento");
                }
            }

            @Override
            public void onFailure(Call<List<PlanEntrenamientoModel>> call, Throwable t) {
                Log.e(TAG, "Error en la llamada: ", t);
                mostrarCargando(false);
                mostrarError("Error de conexión: " + t.getMessage());
            }
        });
    }

    private void mostrarCargando(boolean mostrar) {
        if (progressBar != null) {
            progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        }
        if (recyclerPlanesDeportista != null) {
            recyclerPlanesDeportista.setVisibility(mostrar ? View.GONE : View.VISIBLE);
        }
    }

    private void mostrarMensajeVacio(boolean mostrar) {
        if (tvMensajeVacio != null) {
            tvMensajeVacio.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        }
    }

    private void mostrarError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        Log.e(TAG, mensaje);
    }

    /**
     * Filtra los planes para mostrar solo los que corresponden al deportista
     * Basado en el equipo al que pertenece el deportista
     */
    private List<PlanEntrenamientoModel> filtrarPlanesPorDeportista(List<PlanEntrenamientoModel> todosLosPlanes, int idDeportista) {
        List<PlanEntrenamientoModel> planesFiltrados = new ArrayList<>();
        
        // Si tenemos el ID del equipo del deportista, filtrar por equipo
        if (idEquipo != -1) {
            Log.d(TAG, "Filtrando planes por equipo: " + idEquipo);
            for (PlanEntrenamientoModel plan : todosLosPlanes) {
                if (plan.getID_Equipo() == idEquipo) {
                    planesFiltrados.add(plan);
                    Log.d(TAG, "Plan agregado: " + plan.getNombre_Plan() + " (Equipo: " + plan.getID_Equipo() + ")");
                }
            }
        } else {
            // Si no tenemos equipo, mostrar todos los planes (fallback)
            Log.d(TAG, "No hay equipo asignado, mostrando todos los planes");
            planesFiltrados.addAll(todosLosPlanes);
        }
        
        return planesFiltrados;
    }

    private void cargarTodosLosPlanes() {
        Log.d(TAG, "Iniciando carga de todos los planes");
        mostrarCargando(true);
        
        Retrofit retrofit = ApiClient.getClient();
        PlanEntrenamientoApi api = retrofit.create(PlanEntrenamientoApi.class);
        
        // Cargar todos los planes disponibles
        Call<List<PlanEntrenamientoModel>> call = api.obtenerPlanesEntrenamiento();
        
        call.enqueue(new Callback<List<PlanEntrenamientoModel>>() {
            @Override
            public void onResponse(Call<List<PlanEntrenamientoModel>> call, Response<List<PlanEntrenamientoModel>> response) {
                Log.d(TAG, "Respuesta recibida - Código: " + response.code());
                mostrarCargando(false);
                
                if (response.isSuccessful() && response.body() != null) {
                    planes = response.body();
                    Log.d(TAG, "Planes recibidos: " + planes.size());
                    adapter.actualizarPlanes(planes);
                    
                    if (planes.isEmpty()) {
                        Log.d(TAG, "No hay planes disponibles");
                        mostrarMensajeVacio(true);
                    } else {
                        mostrarMensajeVacio(false);
                        Log.d(TAG, "Todos los planes cargados: " + planes.size());
                    }
                } else {
                    Log.e(TAG, "Error en respuesta: " + response.code() + " - " + response.message());
                    mostrarError("Error al cargar los planes de entrenamiento");
                }
            }

            @Override
            public void onFailure(Call<List<PlanEntrenamientoModel>> call, Throwable t) {
                Log.e(TAG, "Error en la llamada: ", t);
                mostrarCargando(false);
                mostrarError("Error de conexión: " + t.getMessage());
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar planes cuando la actividad se reanude
        if (idDeportista != -1) {
            if (idEquipo != -1) {
                cargarPlanesDeportista();
            } else {
                cargarTodosLosPlanes();
            }
        }
    }
}
