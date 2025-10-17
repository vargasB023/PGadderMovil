package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.EquipoEntrenadorAdapter;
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

public class EquipoEntrenador extends AppCompatActivity {
    private RecyclerView recycler;
    private EquipoEntrenadorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_entrenador);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        recycler = findViewById(R.id.recyclerDeportistas);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        SessionManager session = new SessionManager(this);
        int idEntrenador = session.getIdEntrenador();
        Log.d("DEBUG", "idEntrenador (tabla entrenador) = " + idEntrenador);

        if (idEntrenador == -1) {
            Toast.makeText(this, "ID de entrenador no encontrado", Toast.LENGTH_SHORT).show();
            return;
        }

        EquipoApiEquipo api = ApiClient.getClient().create(EquipoApiEquipo.class);
        api.getEquiposByEntrenador(idEntrenador).enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<EquipoModelEquipo> equipos = response.body();
                    Log.d("DEBUG", "Equipos recibidos de la API = " + equipos.size());

                    for (EquipoModelEquipo e : equipos) {
                        Log.d("DEBUG", "Equipo recibido: " + e.getNombre_Equipo());
                    }

                    adapter = new EquipoEntrenadorAdapter(equipos, EquipoEntrenador.this);
                    recycler.setAdapter(adapter);
                } else {
                    Log.e("DEBUG", "Respuesta inválida equiposByEntrenador. Código: " + response.code());
                    // Fallback: el backend podría no tener la ruta. Traer todos y filtrar.
                    ApiClient.getClient().create(EquipoApiEquipo.class)
                            .getEquipos()
                            .enqueue(new Callback<List<EquipoModelEquipo>>() {
                                @Override
                                public void onResponse(Call<List<EquipoModelEquipo>> call2, Response<List<EquipoModelEquipo>> resp2) {
                                    if (resp2.isSuccessful() && resp2.body() != null) {
                                        Log.d("DEBUG", "Fallback activo: total equipos = " + resp2.body().size());

                                        List<EquipoModelEquipo> equipos = new ArrayList<>();
                                        for (EquipoModelEquipo e : resp2.body()) {
                                            if (e.getID_Entrenador() == idEntrenador) {
                                                equipos.add(e);
                                                Log.d("DEBUG", "Equipo filtrado: " + e.getNombre_Equipo());
                                            }
                                        }

                                        if (!equipos.isEmpty()) {
                                            adapter = new EquipoEntrenadorAdapter(equipos, EquipoEntrenador.this);
                                            recycler.setAdapter(adapter);
                                        } else {
                                            Toast.makeText(EquipoEntrenador.this, "No tienes equipos asignados", Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        Toast.makeText(EquipoEntrenador.this, "No se pudieron cargar tus equipos", Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<List<EquipoModelEquipo>> call2, Throwable t2) {
                                    Log.e("DEBUG", "Fallo en fallback getEquipos: " + t2.getMessage(), t2);
                                    Toast.makeText(EquipoEntrenador.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                                }
                            });
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                Log.e("DEBUG", "Fallo en equiposByEntrenador: " + t.getMessage(), t);
                // Fallback también en caso de fallo de red
                ApiClient.getClient().create(EquipoApiEquipo.class)
                        .getEquipos()
                        .enqueue(new Callback<List<EquipoModelEquipo>>() {
                            @Override
                            public void onResponse(Call<List<EquipoModelEquipo>> call2, Response<List<EquipoModelEquipo>> resp2) {
                                if (resp2.isSuccessful() && resp2.body() != null) {
                                    Log.d("DEBUG", "Fallback por fallo de red: total equipos = " + resp2.body().size());

                                    List<EquipoModelEquipo> equipos = new ArrayList<>();
                                    for (EquipoModelEquipo e : resp2.body()) {
                                        if (e.getID_Entrenador() == idEntrenador) {
                                            equipos.add(e);
                                            Log.d("DEBUG", "Equipo filtrado: " + e.getNombre_Equipo());
                                        }
                                    }

                                    if (!equipos.isEmpty()) {
                                        adapter = new EquipoEntrenadorAdapter(equipos, EquipoEntrenador.this);
                                        recycler.setAdapter(adapter);
                                    } else {
                                        Toast.makeText(EquipoEntrenador.this, "No tienes equipos asignados", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    Toast.makeText(EquipoEntrenador.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<List<EquipoModelEquipo>> call2, Throwable t2) {
                                Log.e("DEBUG", "Fallo en fallback getEquipos: " + t2.getMessage(), t2);
                                Toast.makeText(EquipoEntrenador.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });
    }
}