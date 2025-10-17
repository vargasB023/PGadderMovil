package com.gadder.appgadder.Views;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.CronogramaAdapter;
import com.gadder.appgadder.CalendarioHelper;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.Model.CronogramaModel;
import com.gadder.appgadder.Model.EquipoModel;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.CronogramaApi;
import com.gadder.appgadder.Network.EquipoApi;
import com.gadder.appgadder.R;
import com.google.android.material.button.MaterialButton;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class CronogramaEntrenador extends AppCompatActivity implements CalendarioHelper.OnDateSelectedListener {


    private LinearLayout linearLayoutEventos;
    private SessionManager session;
    private CronogramaApi cronogramaApi;
    private EquipoApi equipoApi;
    private int idEntrenador;
    private List<CronogramaModel> todosLosCronogramas = new ArrayList<>();
    private List<CronogramaModel> cronogramasFiltrados = new ArrayList<>();

    // filtro
    private MaterialButton btnTodos, btnEntrenamientos, btnPartidos;

    // Footer
    private LinearLayout footer;

    // Calendario
    private LinearLayout contenedorCalendario;
    private ImageView btnMostrarCalendario;
    private boolean calendarioVisible = false;
    private CalendarioHelper calendarioView;

    // Mensaje de eventos
    private TextView tvMensajeEventos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cronograma_entrenador);

        // footer
        footer = findViewById(R.id.footer);
        if (footer != null) {
            FooterHelper.setupFooter(this, footer);
        } else {
            Toast.makeText(this, "Error al cargar el footer", Toast.LENGTH_SHORT).show();
        }

        // vistas
        linearLayoutEventos = findViewById(R.id.linearLayoutEventos);

        // Mensaje de eventos
        tvMensajeEventos = findViewById(R.id.tvMensajeEventos);

        btnTodos = findViewById(R.id.btnTodos);
        btnEntrenamientos = findViewById(R.id.btnEntrenamientos);
        btnPartidos = findViewById(R.id.btnPartidos);

        btnTodos.setOnClickListener(v -> filtrarCronograma("Todos"));
        btnEntrenamientos.setOnClickListener(v -> filtrarCronograma("Entrenamiento"));
        btnPartidos.setOnClickListener(v -> filtrarCronograma("Partido"));

        // Calendario
        contenedorCalendario = findViewById(R.id.contenedorCalendario);
        btnMostrarCalendario = findViewById(R.id.btnMostrarCalendario);

        // Configurar calendario
        calendarioView = new CalendarioHelper(this);
        calendarioView.setOnDateSelectedListener(this);
        contenedorCalendario.addView(calendarioView);
        contenedorCalendario.setVisibility(View.GONE); // Ocultar inicialmente

        // Configurar botón para mostrar/ocultar calendario
        btnMostrarCalendario.setOnClickListener(v -> {
            if (calendarioVisible) {
                contenedorCalendario.setVisibility(View.GONE);
                btnMostrarCalendario.setImageResource(R.drawable.calendario2);
            } else {
                contenedorCalendario.setVisibility(View.VISIBLE);
                btnMostrarCalendario.setImageResource(R.drawable.calendario3);
                // Actualizar fechas con eventos en el calendario
                actualizarFechasConEventos();
            }
            calendarioVisible = !calendarioVisible;
        });

        // sesion manager y APIs
        session = new SessionManager(this);
        Retrofit retrofit = ApiClient.getClient();
        cronogramaApi = retrofit.create(CronogramaApi.class);
        equipoApi = retrofit.create(EquipoApi.class);

        // Obtener datos del entrenador desde la sesion
        String datosJson = session.getUserData();
        if (datosJson != null) {
            JsonObject entrenadorData = new Gson().fromJson(datosJson, JsonObject.class);
            idEntrenador = entrenadorData.get("ID_Entrenador").getAsInt();

            btnTodos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.azuloscuro)));
            btnTodos.setTextColor(getResources().getColor(android.R.color.white));

            // cargar cronograma del entrenador
            cargarCronograma();
        } else {
            Toast.makeText(this, "Error al obtener datos de sesion", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void cargarCronograma() {
        // se obtienen directamente los cronogramas del entrenador
        obtenerCronogramasDelEntrenador();
    }

    private void obtenerEquiposDelEntrenador() {
        Call<List<EquipoModel>> callEquipos = equipoApi.obtenerEquiposPorEntrenador(idEntrenador);
        callEquipos.enqueue(new Callback<List<EquipoModel>>() {
            @Override
            public void onResponse(Call<List<EquipoModel>> call, Response<List<EquipoModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<EquipoModel> equipos = response.body();
                    if (equipos.isEmpty()) {
                        Toast.makeText(CronogramaEntrenador.this, "No tienes equipos asignados", Toast.LENGTH_SHORT).show();
                        // Lista vacía
                        configurarVistas();
                    } else {
                        // se obtienen directamente los cronogramas del entrenador
                        obtenerCronogramasDelEntrenador();
                    }
                } else {
                    Toast.makeText(CronogramaEntrenador.this, "Error al cargar los equipos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModel>> call, Throwable t) {
                Toast.makeText(CronogramaEntrenador.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void obtenerCronogramasDelEntrenador() {
        Call<List<CronogramaModel>> callCronogramas = cronogramaApi.obtenerCronogramasPorEntrenador(idEntrenador);
        callCronogramas.enqueue(new Callback<List<CronogramaModel>>() {
            @Override
            public void onResponse(Call<List<CronogramaModel>> call, Response<List<CronogramaModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    todosLosCronogramas = response.body();
                    cronogramasFiltrados = new ArrayList<>(todosLosCronogramas);

                    if (cronogramasFiltrados.isEmpty()) {
                        Toast.makeText(CronogramaEntrenador.this, "No hay eventos en el cronograma", Toast.LENGTH_SHORT).show();
                    }

                    configurarVistas();

                    // Ocultar mensaje inicialmente
                    tvMensajeEventos.setVisibility(View.GONE);

                } else {
                    Toast.makeText(CronogramaEntrenador.this, "Error al cargar el cronograma", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<CronogramaModel>> call, Throwable t) {
                Toast.makeText(CronogramaEntrenador.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filtrarCronograma(String tipoEvento) {
        resetearBotones();

        // Animacinn de escala para el boton presionado
        final View[] buttonToAnimate = {null};

        // filtro segun el tipo de evento
        List<CronogramaModel> listaFiltrada = new ArrayList<>();

        if (tipoEvento.equals("Todos")) {
            listaFiltrada.addAll(cronogramasFiltrados);
            btnTodos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.azuloscuro2)));
            btnTodos.setTextColor(getResources().getColor(android.R.color.white));
            buttonToAnimate[0] = btnTodos;
        } else {
            for (CronogramaModel evento : cronogramasFiltrados) {
                if (evento.tipo_Evento.equalsIgnoreCase(tipoEvento)) {
                    listaFiltrada.add(evento);
                }
            }

            if (tipoEvento.equals("Entrenamiento")) {
                btnEntrenamientos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.azuloscuro2)));
                btnEntrenamientos.setTextColor(getResources().getColor(android.R.color.white));
                buttonToAnimate[0] = btnEntrenamientos;
            } else if (tipoEvento.equals("Partido")) {
                btnPartidos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.azuloscuro2)));
                btnPartidos.setTextColor(getResources().getColor(android.R.color.white));
                buttonToAnimate[0] = btnPartidos;
            }
        }


        if (buttonToAnimate[0] != null) {
            final View finalButtonToAnimate = buttonToAnimate[0];
            finalButtonToAnimate.animate()
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(100)
                    .withEndAction(() -> finalButtonToAnimate.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(100)
                            .start())
                    .start();
        }

        configurarVistas();

        // Ocultar mensaje cuando se usa filtro
        tvMensajeEventos.setVisibility(View.GONE);

        if (listaFiltrada.isEmpty()) {
            Toast.makeText(this, "No hay eventos de tipo " + tipoEvento, Toast.LENGTH_SHORT).show();
        }
    }

    private void resetearBotones() {
        btnTodos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.blancoFooter)));
        btnTodos.setTextColor(getResources().getColor(R.color.azuloscuro2));

        btnEntrenamientos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.blancoFooter)));
        btnEntrenamientos.setTextColor(getResources().getColor(R.color.azuloscuro2));

        btnPartidos.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.blancoFooter)));
        btnPartidos.setTextColor(getResources().getColor(R.color.azuloscuro2));
    }

    private void actualizarFechasConEventos() {
        List<String> fechasConEventos = new ArrayList<>();
        for (CronogramaModel evento : todosLosCronogramas) {
            if (!fechasConEventos.contains(evento.fecha)) {
                fechasConEventos.add(evento.fecha);
            }
        }
        calendarioView.setFechasConEventos(fechasConEventos);
    }

    @Override
    public void onDateSelected(String fecha) {
        // Filtrar eventos por la fecha seleccionada
        List<CronogramaModel> eventosDelDia = new ArrayList<>();
        for (CronogramaModel evento : cronogramasFiltrados) {
            if (evento.fecha.equals(fecha)) {
                eventosDelDia.add(evento);
            }
        }

        // Mostrar mensaje según la cantidad de eventos
        if (eventosDelDia.size() == 1) {
            tvMensajeEventos.setText("Tienes un evento para este día");
        } else if (eventosDelDia.size() > 1) {
            tvMensajeEventos.setText("Tienes " + eventosDelDia.size() + " eventos para este día");
        } else {
            tvMensajeEventos.setText("No hay eventos programados para este día");
        }
        tvMensajeEventos.setVisibility(View.VISIBLE);

        // Actualizar las vistas
        configurarVistas();

        // Ocultar el calendario después de seleccionar una fecha
        contenedorCalendario.setVisibility(View.GONE);
        calendarioVisible = false;
        btnMostrarCalendario.setImageResource(R.drawable.calendario2);
    }

    private void configurarVistas() {
        // Limpiar el LinearLayout
        linearLayoutEventos.removeAllViews();

        // Crear vistas dinámicamente para cada cronograma
        for (CronogramaModel cronograma : cronogramasFiltrados) {
            View itemView = LayoutInflater.from(this).inflate(R.layout.item_cronograma, linearLayoutEventos, false);
            configurarItemView(itemView, cronograma);
            linearLayoutEventos.addView(itemView);
        }
    }

    private void configurarItemView(View itemView, CronogramaModel cronograma) {
        TextView tvNombre = itemView.findViewById(R.id.tvNombreEvento);
        TextView tvHora = itemView.findViewById(R.id.tvHora);
        TextView tvTipo = itemView.findViewById(R.id.tvTipoEvento);
        TextView tvLugar = itemView.findViewById(R.id.tvLugar);
        TextView tvEquipo = itemView.findViewById(R.id.tvEquipo);

        // Configurar datos usando los métodos correctos del modelo
        tvNombre.setText(cronograma.getNombre_Evento());
        tvHora.setText(cronograma.getHora());
        tvTipo.setText(cronograma.getTipoEvento());
        tvLugar.setText(cronograma.getLugar());
        tvEquipo.setText("Equipo ID: " + cronograma.getID_Equipo()); // No hay método getNombreEquipo en este modelo
    }
}