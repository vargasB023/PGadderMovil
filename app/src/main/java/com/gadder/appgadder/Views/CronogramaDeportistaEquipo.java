package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CalendarView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Adapters.CronogramaExpandableAdapter;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.CronogramaModelEquipo;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.CronogramaApiEquipo;
import com.gadder.appgadder.Network.EquipoApiEquipo;
import com.gadder.appgadder.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class CronogramaDeportistaEquipo extends AppCompatActivity {

    private LinearLayout linearLayoutEventos;
    private TextView tvMensajeEventos;
    private LinearLayout contenedorCalendario;
    private ImageView btnMostrarCalendario;
    private CalendarView calendarView;

    private final List<CronogramaModelEquipo> todosEventos = new ArrayList<>();
    private final List<CronogramaModelEquipo> eventosFiltrados = new ArrayList<>();
    private final Map<Integer, EquipoModelEquipo> equiposPorId = new HashMap<>();
    private final List<Integer> equiposDelDeportista = new ArrayList<>();
    private String fechaSeleccionadaISO;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cronograma_deportista);

        sessionManager = new SessionManager(this);
        contenedorCalendario = findViewById(R.id.contenedorCalendario);
        btnMostrarCalendario = findViewById(R.id.btnMostrarCalendario);
        tvMensajeEventos = findViewById(R.id.tvMensajeEventos);
        linearLayoutEventos = findViewById(R.id.linearLayoutEventos);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        setupCalendar();
        setupFilters();
        cargarDatos();
    }

    private void setupCalendar() {
        calendarView = new CalendarView(this);
        contenedorCalendario.addView(calendarView);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        fechaSeleccionadaISO = sdf.format(new Date(calendarView.getDate()));

        btnMostrarCalendario.setOnClickListener(v -> {
            contenedorCalendario.setVisibility(
                    contenedorCalendario.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE
            );
        });

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            String mm = String.format(Locale.getDefault(), "%02d", month + 1);
            String dd = String.format(Locale.getDefault(), "%02d", dayOfMonth);
            fechaSeleccionadaISO = year + "-" + mm + "-" + dd;
            aplicarFiltrosYActualizarLista(TipoFiltro.TODOS);
        });
    }

    private enum TipoFiltro { TODOS, ENTRENAMIENTOS, PARTIDOS }

    private void setupFilters() {
        findViewById(R.id.btnTodos).setOnClickListener(v -> aplicarFiltrosYActualizarLista(TipoFiltro.TODOS));
        findViewById(R.id.btnEntrenamientos).setOnClickListener(v -> aplicarFiltrosYActualizarLista(TipoFiltro.ENTRENAMIENTOS));
        findViewById(R.id.btnPartidos).setOnClickListener(v -> aplicarFiltrosYActualizarLista(TipoFiltro.PARTIDOS));
    }

    private void cargarDatos() {
        Retrofit retrofit = ApiClient.getClient();
        CronogramaApiEquipo cronogramaApiEquipo = retrofit.create(CronogramaApiEquipo.class);
        EquipoApiEquipo equipoApi = retrofit.create(EquipoApiEquipo.class);

        // Obtener ID del deportista de la sesión
        int idDeportista = sessionManager.getIdDeportista();

        if (idDeportista == -1) {
            mostrarMensaje("Error: No se encontró ID del deportista");
            return;
        }

        // Debug: mostrar ID del deportista
        mostrarMensaje("Cargando datos para deportista ID: " + idDeportista);

        // Cargar todos los equipos primero
        equipoApi.getEquipos().enqueue(new Callback<List<EquipoModelEquipo>>() {
            @Override
            public void onResponse(Call<List<EquipoModelEquipo>> call, Response<List<EquipoModelEquipo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    equiposDelDeportista.clear();

                    // Filtrar equipos donde está el deportista
                    for (EquipoModelEquipo eq : response.body()) {
                        if (eq.getDeportista() != null) {
                            for (com.gadder.appgadder.Model.DeportistaModelEquipo dep : eq.getDeportista()) {
                                if (dep.getID_Deportista() == idDeportista) {
                                    equiposDelDeportista.add(eq.getID_Equipo());
                                    equiposPorId.put(eq.getID_Equipo(), eq);
                                    break;
                                }
                            }
                        }
                    }

                    // Debug: mostrar equipos encontrados
                    mostrarMensaje("Equipos encontrados: " + equiposDelDeportista.size());

                    // Ahora cargar cronogramas del deportista directamente
                    cronogramaApiEquipo.obtenerCronogramasPorDeportista(idDeportista).enqueue(new Callback<List<CronogramaModelEquipo>>() {
                        @Override
                        public void onResponse(Call<List<CronogramaModelEquipo>> call, Response<List<CronogramaModelEquipo>> response) {
                            if (response.isSuccessful() && response.body() != null) {
                                todosEventos.clear();
                                todosEventos.addAll(response.body());

                                // Debug: mostrar eventos encontrados
                                mostrarMensaje("Eventos encontrados: " + todosEventos.size());

                                configurarAdapter();
                                aplicarFiltrosYActualizarLista(TipoFiltro.TODOS);
                            } else {
                                mostrarMensaje("Sin eventos");
                            }
                        }

                        @Override
                        public void onFailure(Call<List<CronogramaModelEquipo>> call, Throwable t) {
                            mostrarMensaje("Error de red: " + t.getMessage());
                        }
                    });
                } else {
                    mostrarMensaje("Error al cargar equipos");
                }
            }

            @Override
            public void onFailure(Call<List<EquipoModelEquipo>> call, Throwable t) {
                mostrarMensaje("Error al cargar equipos: " + t.getMessage());
            }
        });
    }

    private void configurarAdapter() {
        // Limpiar el LinearLayout
        linearLayoutEventos.removeAllViews();

        // Crear vistas dinámicamente para cada evento
        for (CronogramaModelEquipo evento : eventosFiltrados) {
            View itemView = LayoutInflater.from(this).inflate(R.layout.item_cronograma_expandible, linearLayoutEventos, false);
            configurarItemView(itemView, evento);
            linearLayoutEventos.addView(itemView);
        }
    }

    private void configurarItemView(View itemView, CronogramaModelEquipo evento) {
        TextView tvNombre = itemView.findViewById(R.id.tvNombreEvento);
        TextView tvHora = itemView.findViewById(R.id.tvHora);
        TextView tvTipo = itemView.findViewById(R.id.tvTipoEvento);
        TextView tvLugar = itemView.findViewById(R.id.tvLugar);
        TextView tvEquipo = itemView.findViewById(R.id.tvEquipo);
        ImageView ivEquipo = itemView.findViewById(R.id.ivEquipo);
        LinearLayout headerEquipo = itemView.findViewById(R.id.headerEquipo);
        LinearLayout listaDeportistas = itemView.findViewById(R.id.listaDeportistas);

        // Configurar datos
        tvNombre.setText(evento.getNombreEvento());
        tvHora.setText(evento.getHora());
        tvTipo.setText(evento.getTipoEvento());
        tvLugar.setText(evento.getLugar());

        EquipoModelEquipo equipo = equiposPorId.get(evento.getID_Equipo());
        String nombreEquipo = equipo != null ? equipo.getNombre_Equipo() : evento.getNombreEquipo();
        tvEquipo.setText(nombreEquipo);

        // Configurar imagen del equipo
        if (equipo != null && equipo.getFoto_Equipo() != null && !equipo.getFoto_Equipo().isEmpty()) {
            Glide.with(this).load(equipo.getFoto_Equipo()).placeholder(R.drawable.usuario).into(ivEquipo);
        } else {
            ivEquipo.setImageResource(R.drawable.usuario);
        }

        // Configurar deportistas
        listaDeportistas.removeAllViews();
        if (equipo != null && equipo.getDeportista() != null) {
            for (DeportistaModelEquipo deportista : equipo.getDeportista()) {
                TextView tvDeportista = new TextView(this);
                tvDeportista.setText("• " + deportista.getNombre_Completo());
                tvDeportista.setTextSize(12);
                tvDeportista.setPadding(0, 4, 0, 4);
                listaDeportistas.addView(tvDeportista);
            }
        }

        // Configurar click para expandir/colapsar
        headerEquipo.setOnClickListener(v -> {
            if (listaDeportistas.getVisibility() == View.VISIBLE) {
                listaDeportistas.setVisibility(View.GONE);
            } else {
                listaDeportistas.setVisibility(View.VISIBLE);
            }
        });

        // Inicialmente colapsado
        listaDeportistas.setVisibility(View.GONE);
    }

    private void aplicarFiltrosYActualizarLista(TipoFiltro tipo) {
        eventosFiltrados.clear();
        for (CronogramaModelEquipo ev : todosEventos) {
            boolean coincideFecha = fechaSeleccionadaISO == null || fechaSeleccionadaISO.equals(ev.getFecha());
            boolean coincideTipo = tipo == TipoFiltro.TODOS ||
                    (tipo == TipoFiltro.ENTRENAMIENTOS && "ENTRENAMIENTO".equalsIgnoreCase(ev.getTipoEvento())) ||
                    (tipo == TipoFiltro.PARTIDOS && "PARTIDO".equalsIgnoreCase(ev.getTipoEvento()));
            if (coincideFecha && coincideTipo) {
                eventosFiltrados.add(ev);
            }
        }

        // Actualizar la vista directamente
        configurarAdapter();
        if (eventosFiltrados.isEmpty()) {
            mostrarMensaje("No hay eventos para esta fecha");
        } else {
            ocultarMensaje();
        }
    }

    private void mostrarMensaje(String msg) {
        tvMensajeEventos.setText(msg);
        tvMensajeEventos.setVisibility(View.VISIBLE);
    }

    private void ocultarMensaje() {
        tvMensajeEventos.setVisibility(View.GONE);
    }
}