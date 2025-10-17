package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.AsistenciaEntrenadorAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.AsistenciaEntrenadorModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.AsistenciaEntrenadorApi;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AsistenciaEntrenador extends AppCompatActivity {

    private RecyclerView recyclerEquipos;
    private EditText etFiltro;
    private AsistenciaEntrenadorAdapter adapter;
    private List<AsistenciaEntrenadorModel> equipos = new ArrayList<>();
    private AsistenciaEntrenadorApi api;
    private EquipoApiEquipo apiEquipos;
    private SessionManager session;
    private int idEntrenador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asistencia_entrenador);

        session = new SessionManager(this);
        idEntrenador = session.getIdEntrenador();

        if (idEntrenador == -1) {
            Toast.makeText(this, "Error: ID de entrenador no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        recyclerEquipos = findViewById(R.id.recyclerEquipos);
        etFiltro = findViewById(R.id.etFiltro);

        recyclerEquipos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AsistenciaEntrenadorAdapter(equipos, new AsistenciaEntrenadorAdapter.OnEquipoClickListener() {
            @Override
            public void onEquipoClick(AsistenciaEntrenadorModel equipo) {
                Log.d("AsistenciaEntrenador", "Equipo clickeado: " + equipo.getNombre_Equipo());
            }
        });
        recyclerEquipos.setAdapter(adapter);

        etFiltro.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filtrar(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        api = ApiClient.getClient().create(AsistenciaEntrenadorApi.class);
        apiEquipos = ApiClient.getClient().create(EquipoApiEquipo.class);

        cargarEquipos();
    }

    private void cargarEquipos() {
        Log.d("AsistenciaEntrenador", "Cargando equipos para entrenador ID: " + idEntrenador);

        apiEquipos.getEquiposByEntrenador(idEntrenador).enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<EquipoModelEquipo> equiposEntrenador = response.body();
                    Log.d("AsistenciaEntrenador", "Equipos recibidos: " + equiposEntrenador.size());

                    for (EquipoModelEquipo equipo : equiposEntrenador) {
                        cargarAsistenciasEquipo(equipo.getID_Equipo());
                    }
                } else {
                    Log.e("AsistenciaEntrenador", "Error al cargar equipos: " + response.code() + " - " + response.message());
                    Toast.makeText(AsistenciaEntrenador.this, "No se pudieron cargar los equipos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                Log.e("AsistenciaEntrenador", "Fallo al cargar equipos: " + t.getMessage());
                Toast.makeText(AsistenciaEntrenador.this, "Error de conexión al cargar equipos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarAsistenciasEquipo(int idEquipo) {
        Log.d("AsistenciaEntrenador", "Cargando asistencias para equipo ID: " + idEquipo);

        api.getAsistenciaEquipo(idEquipo).enqueue(new Callback<AsistenciaEntrenadorModel>() {
            @Override
            public void onResponse(Call<AsistenciaEntrenadorModel> call, Response<AsistenciaEntrenadorModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    AsistenciaEntrenadorModel equipo = response.body();
                    equipos.add(equipo);
                    adapter.actualizarLista();

                    Log.d("AsistenciaEntrenador", "Asistencias cargadas exitosamente para equipo: " + equipo.getNombre_Equipo());
                    Log.d("AsistenciaEntrenador", "Total deportistas: " + equipo.getTotalDeportistas());
                } else {
                    Log.e("AsistenciaEntrenador", "Error al cargar asistencias para equipo " + idEquipo + ": " + response.code() + " - " + response.message());
                }
            }

            @Override
            public void onFailure(Call<AsistenciaEntrenadorModel> call, Throwable t) {
                Log.e("AsistenciaEntrenador", "Fallo al cargar asistencias para equipo " + idEquipo + ": " + t.getMessage());
            }
        });
    }
}