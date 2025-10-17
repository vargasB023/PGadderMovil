package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.DashboardEquipoAdapter;
import com.gadder.appgadder.Adapters.DashboardEventoAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.DashEntrenadorEquipoModel;
import com.gadder.appgadder.Model.DashEntrenadorEventoModel;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.Network.EventoDashApi;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DashEntrenador extends AppCompatActivity {

    private RecyclerView recyclerEquipos, recyclerEventos;
    private DashboardEquipoAdapter equipoAdapter;
    private DashboardEventoAdapter eventoAdapter;

    private List<DashEntrenadorEquipoModel> listaEquipos = new ArrayList<>();
    private List<DashEntrenadorEventoModel> listaEventos = new ArrayList<>();

    private EquipoApiEquipo apiEquipos;
    private EventoDashApi apiEventos;
    private SessionManager session;
    private int idEntrenador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dash_entrenador);

        session = new SessionManager(this);
        idEntrenador = session.getIdEntrenador();

        Log.d("DashEntrenador", "=== INICIO DASHBOARD ENTRENADOR ===");
        Log.d("DashEntrenador", "ID del entrenador obtenido: " + idEntrenador);

        if (idEntrenador == -1) {
            Log.e("DashEntrenador", "ERROR: ID de entrenador no encontrado en sesión");
            Toast.makeText(this, "Error: ID de entrenador no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        recyclerEquipos = findViewById(R.id.recyclerEquipos);
        recyclerEventos = findViewById(R.id.recyclerEventos);

        recyclerEquipos.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerEventos.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        equipoAdapter = new DashboardEquipoAdapter(listaEquipos);
        eventoAdapter = new DashboardEventoAdapter(listaEventos);

        recyclerEquipos.setAdapter(equipoAdapter);
        recyclerEventos.setAdapter(eventoAdapter);

        Retrofit retrofit = ApiClient.getClient();
        apiEquipos = retrofit.create(EquipoApiEquipo.class);
        apiEventos = retrofit.create(EventoDashApi.class);

        cargarEquipos();
        cargarEventos();
    }

    private void cargarEquipos() {
        Log.d("DashEntrenador", "=== INICIANDO CARGA DE EQUIPOS ===");
        Log.d("DashEntrenador", "Cargando equipos para entrenador ID: " + idEntrenador);
        Log.d("DashEntrenador", "URL de la API: equipo (todos los equipos)");

        apiEquipos.getEquipos().enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                Log.d("DashEntrenador", "=== RESPUESTA EQUIPOS ===");
                Log.d("DashEntrenador", "Código de respuesta: " + response.code());
                Log.d("DashEntrenador", "¿Es exitosa?: " + response.isSuccessful());
                Log.d("DashEntrenador", "¿Body es null?: " + (response.body() == null));

                if (response.isSuccessful() && response.body() != null) {
                    Log.d("DashEntrenador", "Equipos totales recibidos: " + response.body().size());
                    listaEquipos.clear();

                    int equiposFiltrados = 0;
                    for (EquipoModelEquipo equipo : response.body()) {
                        Log.d("DashEntrenador", "Equipo - ID_Entrenador: " + equipo.getID_Entrenador() + ", Mi ID: " + idEntrenador);

                        if (equipo.getID_Entrenador() == idEntrenador) {
                            DashEntrenadorEquipoModel equipoFiltrado = new DashEntrenadorEquipoModel();
                            equipoFiltrado.setNombre(equipo.getNombre_Equipo());
                            equipoFiltrado.setCategoria(equipo.getCategoria());
                            equipoFiltrado.setLiga(equipo.getLiga());
                            equipoFiltrado.setFoto(equipo.getFoto_Equipo());

                            listaEquipos.add(equipoFiltrado);
                            equiposFiltrados++;
                            Log.d("DashEntrenador", "Equipo agregado: " + equipo.getNombre_Equipo() + " - " + equipo.getCategoria());
                        }
                    }

                    Log.d("DashEntrenador", "Equipos filtrados para el entrenador: " + equiposFiltrados);
                    equipoAdapter.notifyDataSetChanged();

                    if (listaEquipos.isEmpty()) {
                        Log.d("DashEntrenador", "No hay equipos asignados para este entrenador");
                    }
                } else {
                    Log.e("DashEntrenador", "ERROR en respuesta de equipos:");
                    Log.e("DashEntrenador", "Código: " + response.code());
                    Log.e("DashEntrenador", "Mensaje: " + response.message());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("DashEntrenador", "Error body: " + response.errorBody().string());
                        } catch (Exception e) {
                            Log.e("DashEntrenador", "Error al leer error body: " + e.getMessage());
                        }
                    }
                    // Toast.makeText(DashEntrenador.this, "No se pudieron cargar los equipos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                Log.e("DashEntrenador", "=== FALLO EN CARGA DE EQUIPOS ===");
                Log.e("DashEntrenador", "Error: " + t.getMessage());
                t.printStackTrace();
                // Toast.makeText(DashEntrenador.this, "Error de conexión al cargar equipos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarEventos() {
        Log.d("DashEntrenador", "=== INICIANDO CARGA DE EVENTOS ===");
        Log.d("DashEntrenador", "Cargando eventos para entrenador ID: " + idEntrenador);
        Log.d("DashEntrenador", "URL de la API: cronograma/entrenador/" + idEntrenador);

        apiEventos.obtenerEventosPorEntrenador(idEntrenador).enqueue(new Callback<List<DashEntrenadorEventoModel>>() {
            @Override
            public void onResponse(Call<List<DashEntrenadorEventoModel>> call, Response<List<DashEntrenadorEventoModel>> response) {
                Log.d("DashEntrenador", "=== RESPUESTA EVENTOS ===");
                Log.d("DashEntrenador", "Código de respuesta: " + response.code());
                Log.d("DashEntrenador", "¿Es exitosa?: " + response.isSuccessful());
                Log.d("DashEntrenador", "¿Body es null?: " + (response.body() == null));

                if (response.isSuccessful() && response.body() != null) {
                    Log.d("DashEntrenador", "Eventos recibidos: " + response.body().size());
                    listaEventos.clear();
                    listaEventos.addAll(response.body());

                    Log.d("DashEntrenador", "Eventos cargados para el entrenador: " + listaEventos.size());
                    for (DashEntrenadorEventoModel evento : listaEventos) {
                        Log.d("DashEntrenador", "Evento: " + evento.getNombreEvento() + " - " + evento.getFecha());
                    }

                    eventoAdapter.notifyDataSetChanged();
                } else {
                    Log.e("DashEntrenador", "ERROR en respuesta de eventos:");
                    Log.e("DashEntrenador", "Código: " + response.code());
                    Log.e("DashEntrenador", "Mensaje: " + response.message());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("DashEntrenador", "Error body: " + response.errorBody().string());
                        } catch (Exception e) {
                            Log.e("DashEntrenador", "Error al leer error body: " + e.getMessage());
                        }
                    }
                    // Toast.makeText(DashEntrenador.this, "No se pudieron cargar los eventos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<DashEntrenadorEventoModel>> call, Throwable t) {
                Log.e("DashEntrenador", "=== FALLO EN CARGA DE EVENTOS ===");
                Log.e("DashEntrenador", "Error: " + t.getMessage());
                t.printStackTrace();
                // Toast.makeText(DashEntrenador.this, "Error de conexión al cargar eventos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}