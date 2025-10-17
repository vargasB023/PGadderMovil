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

import com.gadder.appgadder.Adapters.EquipoEvaluacionAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class EvaluacionesEntrenador extends AppCompatActivity {

    private RecyclerView recyclerEquipos;
    private EquipoEvaluacionAdapter adapter;
    private EditText etBuscar;
    private final List<EquipoModelEquipo> equipos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluaciones_entrenador);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);


        recyclerEquipos = findViewById(R.id.recyclerEquipos);
        etBuscar = findViewById(R.id.etBuscar);
        recyclerEquipos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EquipoEvaluacionAdapter(equipos, this);
        recyclerEquipos.setAdapter(adapter);

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filtrar(s.toString()); }
            @Override public void afterTextChanged(Editable s) {}
        });

        cargarEquipos();
    }

    private void cargarEquipos() {
        SessionManager session = new SessionManager(this);
        int idEntrenador = session.getIdEntrenador();
        if (idEntrenador == -1) return;

        Retrofit retrofit = ApiClient.getClient();
        EquipoApiEquipo api = retrofit.create(EquipoApiEquipo.class);
        api.getEquiposByEntrenador(idEntrenador).enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    equipos.clear();
                    equipos.addAll(response.body());
                    adapter.update(equipos);
                } else {
                    Log.e("EvalEntrenador", "Error respuesta equipos");
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                Log.e("EvalEntrenador", "Fallo equipos: " + t.getMessage());
            }
        });
    }

    private void filtrar(String query) {
        if (query == null) {
            adapter.update(equipos);
            return;
        }
        String q = query.toLowerCase();
        List<EquipoModelEquipo> filtrados = new ArrayList<>();
        for (EquipoModelEquipo e : equipos) {
            String nombre = e.getNombre_Equipo() != null ? e.getNombre_Equipo().toLowerCase() : "";
            if (nombre.contains(q)) filtrados.add(e);
        }
        adapter.update(filtrados);
    }
}