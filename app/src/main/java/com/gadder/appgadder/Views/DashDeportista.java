package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Adapters.DashDeportistaEventoAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.DashDeportistaEventoModel;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.PerfilEntrenadorResponse;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.DashboardDeportistaApi;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.Network.PerfilEntrenadorApi;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DashDeportista extends AppCompatActivity {

    private TextView txtNombreEntrenador, txtEspecialidadEntrenador;
    private ImageView imgEntrenador;
    private RecyclerView recyclerEventos;
    private DashDeportistaEventoAdapter eventoAdapter;
    private List<DashDeportistaEventoModel> listaEventos = new ArrayList<>();

    private EquipoApiEquipo apiEquipos;
    private PerfilEntrenadorApi apiEntrenador;
    private DashboardDeportistaApi api;
    private SessionManager session;
    private int idDeportista;
    private int idEntrenador;
    private String nombreEquipoDeportista;
    private String categoriaEquipoDeportista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dash_deportista);

        session = new SessionManager(this);
        idDeportista = session.getIdDeportista();

        if (idDeportista == -1) {
            Toast.makeText(this, "Error: ID de deportista no encontrado", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        txtNombreEntrenador = findViewById(R.id.txtNombreEntrenador);
        txtEspecialidadEntrenador = findViewById(R.id.txtEspecialidadEntrenador);
        imgEntrenador = findViewById(R.id.imgEntrenador);

        recyclerEventos = findViewById(R.id.recyclerEventos);
        recyclerEventos.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        eventoAdapter = new DashDeportistaEventoAdapter(listaEventos);
        recyclerEventos.setAdapter(eventoAdapter);

        Retrofit retrofit = ApiClient.getClient();
        apiEquipos = retrofit.create(EquipoApiEquipo.class);
        apiEntrenador = retrofit.create(PerfilEntrenadorApi.class);
        api = retrofit.create(DashboardDeportistaApi.class);

        cargarEquipoYEntrenador();
    }

    private void cargarEquipoYEntrenador() {
        apiEquipos.getEquipos().enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    EquipoModelEquipo equipoDelDeportista = null;

                    for (EquipoModelEquipo equipo : response.body()) {
                        if (equipo.getDeportista() != null) {
                            for (DeportistaModelEquipo deportista : equipo.getDeportista()) {
                                if (deportista.getID_Deportista() == idDeportista) {
                                    equipoDelDeportista = equipo;
                                    break;
                                }
                            }
                        }
                        if (equipoDelDeportista != null) break;
                    }

                    if (equipoDelDeportista != null) {
                        idEntrenador = equipoDelDeportista.getID_Entrenador();
                        nombreEquipoDeportista = equipoDelDeportista.getNombre_Equipo();
                        categoriaEquipoDeportista = equipoDelDeportista.getCategoria();

                        cargarDatosEntrenador(idEntrenador);
                        cargarEventos();
                    } else {
                        Toast.makeText(DashDeportista.this, "No se encontró equipo asignado", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(DashDeportista.this, "Error al obtener equipos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                Toast.makeText(DashDeportista.this, "Error de conexión equipos", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarDatosEntrenador(int idEntrenador) {
        apiEntrenador.getPerfilEntrenador(idEntrenador).enqueue(new Callback<PerfilEntrenadorResponse>() {
            @Override
            public void onResponse(Call<PerfilEntrenadorResponse> call, Response<PerfilEntrenadorResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PerfilEntrenadorResponse perfil = response.body();

                    String nombre = perfil.getEntrenador() != null ? perfil.getEntrenador().getNombre_Completo() : "Sin nombre";
                    String especialidad = perfil.getEntrenador() != null ? perfil.getEntrenador().getEspecialidad() : "Sin especialidad";
                    String foto = perfil.getPerfil_Entrenador() != null ? perfil.getPerfil_Entrenador().getFoto_Perfil() : null;

                    txtNombreEntrenador.setText(nombre);
                    txtEspecialidadEntrenador.setText(especialidad);

                    if (foto != null && !foto.isEmpty()) {
                        Glide.with(DashDeportista.this)
                                .load(foto)
                                .placeholder(R.drawable.entrenador)
                                .into(imgEntrenador);
                    } else {
                        imgEntrenador.setImageResource(R.drawable.entrenador);
                    }
                } else {
                    txtNombreEntrenador.setText("Entrenador del Equipo");
                    txtEspecialidadEntrenador.setText("Especialidad");
                    imgEntrenador.setImageResource(R.drawable.entrenador);
                }
            }

            @Override
            public void onFailure(Call<PerfilEntrenadorResponse> call, Throwable t) {
                txtNombreEntrenador.setText("Entrenador del Equipo");
                txtEspecialidadEntrenador.setText("Especialidad");
                imgEntrenador.setImageResource(R.drawable.entrenador);
            }
        });
    }

    private void cargarEventos() {
        api.obtenerEventosPorDeportista(idDeportista).enqueue(new Callback<List<DashDeportistaEventoModel>>() {
            @Override
            public void onResponse(Call<List<DashDeportistaEventoModel>> call, Response<List<DashDeportistaEventoModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaEventos.clear();

                    for (DashDeportistaEventoModel evento : response.body()) {
                        evento.setNombreEquipo(nombreEquipoDeportista);
                        evento.setCategoria(categoriaEquipoDeportista);
                        listaEventos.add(evento);
                    }

                    eventoAdapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(DashDeportista.this, "No se pudieron cargar los eventos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<DashDeportistaEventoModel>> call, Throwable t) {
                Toast.makeText(DashDeportista.this, "Error al cargar eventos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}