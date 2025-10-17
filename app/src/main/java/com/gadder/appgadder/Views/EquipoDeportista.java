package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.EquipoDeportistaAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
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

public class EquipoDeportista extends AppCompatActivity {
    private RecyclerView recycler;
    private EquipoDeportistaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_deportista);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        recycler = findViewById(R.id.recyclerCompaneros);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        SessionManager session = new SessionManager(this);
        int idDeportista = session.getIdDeportista();
        Log.d("DEBUG", "idDeportista guardado en SessionManager = " + idDeportista);

        if (idDeportista != -1) {
            EquipoApiEquipo api = ApiClient.getClient().create(EquipoApiEquipo.class);

            Log.d("DEBUG", "Solicitando equipos por deportista: " + idDeportista);
            api.getEquiposByDeportista(idDeportista).enqueue(new Callback<List<EquipoModelEquipo>>() {
                @Override
                public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<EquipoModelEquipo> equipos = response.body();
                        Log.d("DEBUG", "Equipos recibidos para deportista(" + idDeportista + ") = " + equipos.size());

                        if (!equipos.isEmpty()) {
                            adapter = new EquipoDeportistaAdapter(equipos, EquipoDeportista.this);
                            recycler.setAdapter(adapter);
                        } else {
                            Toast.makeText(EquipoDeportista.this, "No tienes equipos asignados", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Log.e("DEBUG", "Respuesta inválida equiposByDeportista. Código: " + response.code());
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
                                                if (e.getDeportista() != null) {
                                                    for (DeportistaModelEquipo d : e.getDeportista()) {
                                                        if (d.getID_Deportista() == idDeportista) {
                                                            equipos.add(e);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }

                                            if (!equipos.isEmpty()) {
                                                adapter = new EquipoDeportistaAdapter(equipos, EquipoDeportista.this);
                                                recycler.setAdapter(adapter);
                                            } else {
                                                Toast.makeText(EquipoDeportista.this, "No tienes equipos asignados", Toast.LENGTH_SHORT).show();
                                            }
                                        } else {
                                            Toast.makeText(EquipoDeportista.this, "No se pudieron cargar tus equipos", Toast.LENGTH_SHORT).show();
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<List<EquipoModelEquipo>> call2, Throwable t2) {
                                        Log.e("DEBUG", "Fallo en fallback getEquipos: " + t2.getMessage(), t2);
                                        Toast.makeText(EquipoDeportista.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                                    }
                                });
                    }
                }

                @Override
                public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                    Log.e("DEBUG", "Fallo en equiposByDeportista: " + t.getMessage(), t);
                    Toast.makeText(EquipoDeportista.this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }
            });

        } else {
            Toast.makeText(this, "ID de deportista no encontrado", Toast.LENGTH_SHORT).show();
        }
    }
}