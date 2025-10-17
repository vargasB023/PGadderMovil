package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.AsistenciaDeportistaAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.AsistenciaDeportistaItemModel;
import com.gadder.appgadder.Model.AsistenciaDeportistaModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.AsistenciaDeportistaApi;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AsistenciaDeportista extends AppCompatActivity {

    private RecyclerView recyclerAsistencias;
    private AsistenciaDeportistaAdapter adapter;
    private List<AsistenciaDeportistaItemModel> asistencias = new ArrayList<>();
    private AsistenciaDeportistaApi api;
    private SessionManager session;
    private int idDeportista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asistencia_deportista);

        session = new SessionManager(this);
        idDeportista = session.getIdDeportista();

        if (idDeportista == -1) {
            Toast.makeText(this, "Error: ID de deportista no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        recyclerAsistencias = findViewById(R.id.recyclerAsistencias);

        recyclerAsistencias.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AsistenciaDeportistaAdapter(asistencias);
        recyclerAsistencias.setAdapter(adapter);

        api = ApiClient.getClient().create(AsistenciaDeportistaApi.class);
        cargarAsistencias();
    }

    private void cargarAsistencias() {
        Log.d("AsistenciaDeportista", "Cargando asistencias para deportista ID: " + idDeportista);

        api.getAsistenciaDeportista(idDeportista).enqueue(new Callback<AsistenciaDeportistaModel>() {
            @Override
            public void onResponse(Call<AsistenciaDeportistaModel> call, Response<AsistenciaDeportistaModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    AsistenciaDeportistaModel deportista = response.body();
                    asistencias.clear();

                    if (deportista.getAsistencia() != null) {
                        asistencias.addAll(deportista.getAsistencia());
                    }

                    adapter.notifyDataSetChanged();

                    Log.d("AsistenciaDeportista", "Asistencias cargadas exitosamente para deportista: " + deportista.getNombre_Completo());
                    Log.d("AsistenciaDeportista", "Total asistencias: " + asistencias.size());

                    // Log de cada asistencia para debug
                    for (AsistenciaDeportistaItemModel asistencia : asistencias) {
                        Log.d("AsistenciaDeportista", "Asistencia: " + asistencia.getEstado() + " - " +
                                (asistencia.getCronograma() != null ? asistencia.getCronograma().getNombre_Evento() : "Sin evento"));
                    }
                } else {
                    Log.e("AsistenciaDeportista", "Error al cargar asistencias: " + response.code() + " - " + response.message());
                    Toast.makeText(AsistenciaDeportista.this, "No se pudieron cargar las asistencias", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AsistenciaDeportistaModel> call, Throwable t) {
                Log.e("AsistenciaDeportista", "Fallo al cargar asistencias: " + t.getMessage());
                Toast.makeText(AsistenciaDeportista.this, "Error de conexión al cargar asistencias", Toast.LENGTH_SHORT).show();
            }
        });
    }
}