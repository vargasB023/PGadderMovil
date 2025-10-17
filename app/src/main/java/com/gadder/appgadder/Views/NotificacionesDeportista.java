package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.NotificacionesAdapter;
import com.gadder.appgadder.Model.Notificacion;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.NotificacionesFetchApi;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificacionesDeportista extends AppCompatActivity {

    private RecyclerView rvNotificaciones;
    private NotificacionesAdapter adapter;
    private List<Notificacion> lista = new ArrayList<>();
    private NotificacionesFetchApi api;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificaciones_deportista);

        rvNotificaciones = findViewById(R.id.rvNotificaciones);
        rvNotificaciones.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificacionesAdapter(lista);
        rvNotificaciones.setAdapter(adapter);

        api = ApiClient.getClient().create(NotificacionesFetchApi.class);

        cargarNotificaciones();
    }

    private void cargarNotificaciones() {
        api.obtenerNotificacionesDeportista().enqueue(new Callback<List<Notificacion>>() {
            @Override
            public void onResponse(Call<List<Notificacion>> call, Response<List<Notificacion>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    lista.clear();
                    lista.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(NotificacionesDeportista.this,
                            "No se pudieron cargar las notificaciones", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Notificacion>> call, Throwable t) {
                Toast.makeText(NotificacionesDeportista.this,
                        "Error al cargar notificaciones: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
