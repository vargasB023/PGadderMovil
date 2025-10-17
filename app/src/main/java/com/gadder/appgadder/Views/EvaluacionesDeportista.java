package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Adapters.EvaluacionDeportivaAdapter;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.EvaluacionDeportistaModels.EvaluacionFisica;
import com.gadder.appgadder.Model.EvaluacionDeportistaModels.EvaluacionRoot;
import com.gadder.appgadder.Model.EvaluacionDeportistaModels.EvaluacionTecnica;
import com.gadder.appgadder.Model.SessionManager;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.EvaluacionesDeportistaApi;
import com.gadder.appgadder.R;
import com.gadder.appgadder.FooterHelper;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EvaluacionesDeportista extends AppCompatActivity {

    private TextView tvTitulo, tvTotal, tvEntrenador;
    private LinearLayout cardFisica, cardTecnica;
    private LinearLayout contentDeportiva, contentFisica, contentTecnica;
    private ImageButton ivChevronDeportivaBtn; // not used, but keep consistent type
    private View ivChevronDeportiva, ivChevronFisica, ivChevronTecnica;
    private TextView tvSprint, tvNavette, tvAgilidad, tvHombro;
    private TextView tvSaque, tvSaquePotencia, tvSaqueTecnica;
    private TextView tvRecepcion, tvRecepcionTecnica, tvRecepcionPrecision;
    private TextView tvAtaque, tvAtaqueTecnica, tvAtaquePotencia, tvColocacion;
    private TextView tvBloqueo, tvDefensa;

    private RecyclerView rvDeportiva;
    private EvaluacionDeportivaAdapter deportivaAdapter;

    private EvaluacionesDeportistaApi api;
    private int idDeportista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluaciones_deportista);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);
        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        tvTitulo = findViewById(R.id.tvTitulo);
        tvTotal = findViewById(R.id.tvTotal);
        tvEntrenador = findViewById(R.id.tvEntrenador);

        rvDeportiva = findViewById(R.id.rvDeportiva);
        rvDeportiva.setLayoutManager(new LinearLayoutManager(this));
        deportivaAdapter = new EvaluacionDeportivaAdapter();
        rvDeportiva.setAdapter(deportivaAdapter);

        cardFisica = findViewById(R.id.cardFisica);
        cardTecnica = findViewById(R.id.cardTecnica);

        contentDeportiva = findViewById(R.id.contentDeportiva);
        contentFisica = findViewById(R.id.contentFisica);
        contentTecnica = findViewById(R.id.contentTecnica);

        ivChevronDeportiva = findViewById(R.id.ivChevronDeportiva);
        ivChevronFisica = findViewById(R.id.ivChevronFisica);
        ivChevronTecnica = findViewById(R.id.ivChevronTecnica);

        tvSprint = findViewById(R.id.tvSprint);
        tvNavette = findViewById(R.id.tvNavette);
        tvAgilidad = findViewById(R.id.tvAgilidad);
        tvHombro = findViewById(R.id.tvHombro);

        tvSaque = findViewById(R.id.tvSaque);
        tvSaquePotencia = findViewById(R.id.tvSaquePotencia);
        tvSaqueTecnica = findViewById(R.id.tvSaqueTecnica);

        tvRecepcion = findViewById(R.id.tvRecepcion);
        tvRecepcionTecnica = findViewById(R.id.tvRecepcionTecnica);
        tvRecepcionPrecision = findViewById(R.id.tvRecepcionPrecision);

        tvAtaque = findViewById(R.id.tvAtaque);
        tvAtaqueTecnica = findViewById(R.id.tvAtaqueTecnica);
        tvAtaquePotencia = findViewById(R.id.tvAtaquePotencia);
        tvColocacion = findViewById(R.id.tvColocacion);

        tvBloqueo = findViewById(R.id.tvBloqueo);
        tvDefensa = findViewById(R.id.tvDefensa);

        View headerDeportiva = findViewById(getResources().getIdentifier("headerDeportiva", "id", getPackageName()));
        View headerFisica = findViewById(getResources().getIdentifier("headerFisica", "id", getPackageName()));
        View headerTecnica = findViewById(getResources().getIdentifier("headerTecnica", "id", getPackageName()));

        headerDeportiva.setOnClickListener(v -> openOnly(contentDeportiva, ivChevronDeportiva));
        headerFisica.setOnClickListener(v -> openOnly(contentFisica, ivChevronFisica));
        headerTecnica.setOnClickListener(v -> openOnly(contentTecnica, ivChevronTecnica));

        SessionManager session = new SessionManager(this);
        idDeportista = session.getIdDeportista();
        if (idDeportista == -1) {
            Toast.makeText(this, "Error: ID de deportista no encontrado en sesión", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        api = ApiClient.getClient().create(EvaluacionesDeportistaApi.class);
        cargarDatos();
    }

    private void cargarDatos() {
        api.obtenerEvaluaciones(idDeportista).enqueue(new Callback<List<EvaluacionRoot>>() {
            @Override
            public void onResponse(Call<List<EvaluacionRoot>> call, Response<List<EvaluacionRoot>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(EvaluacionesDeportista.this, "No se pudieron cargar las evaluaciones", Toast.LENGTH_LONG).show();
                    return;
                }
                List<EvaluacionRoot> lista = response.body();

                tvTitulo.setText("Mis Evaluaciones");
                tvTotal.setText(String.valueOf(lista.size()));

                String entrenador = lista.isEmpty() || lista.get(0).entrenador == null ? "" : lista.get(0).entrenador.nombre_Completo;
                tvEntrenador.setText(entrenador);

                deportivaAdapter.submit(lista);

                EvaluacionFisica f = null;
                for (EvaluacionRoot e : lista) {
                    if (e.evaluacion_fisica != null && !e.evaluacion_fisica.isEmpty()) {
                        f = e.evaluacion_fisica.get(0);
                        break;
                    }
                }
                if (f != null) {
                    tvSprint.setText(f.sprint);
                    tvNavette.setText(String.valueOf(f.test_Course_Navette));
                    tvAgilidad.setText(f.agilidad);
                    tvHombro.setText(f.flexibilidad_Hombro);
                }

                EvaluacionTecnica t = null;
                for (EvaluacionRoot e : lista) {
                    if (e.evaluacion_tecnica != null && !e.evaluacion_tecnica.isEmpty()) {
                        t = e.evaluacion_tecnica.get(0);
                        break;
                    }
                }
                if (t != null) {
                    tvSaque.setText(t.SAQUE);
                    tvSaquePotencia.setText(t.potencia_1);
                    tvSaqueTecnica.setText(t.tecnica_1);

                    tvRecepcion.setText(t.RECEPCION);
                    tvRecepcionTecnica.setText(t.tecnica_2);
                    tvRecepcionPrecision.setText(t.presicion);

                    tvAtaque.setText(t.ATAQUE);
                    tvAtaqueTecnica.setText(t.tecnica_3);
                    tvAtaquePotencia.setText(t.potencia_2);
                    tvColocacion.setText(t.colocacion);

                    tvBloqueo.setText(t.BLOQUEO);
                    tvDefensa.setText(t.DEFENSA);
                }
            }

            @Override
            public void onFailure(Call<List<EvaluacionRoot>> call, Throwable t) {
                Toast.makeText(EvaluacionesDeportista.this, t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void openOnly(View toOpen, View chevronToOpen) {
        contentDeportiva.setVisibility(View.GONE);
        ivChevronDeportiva.setRotation(0f);
        contentFisica.setVisibility(View.GONE);
        ivChevronFisica.setRotation(0f);
        contentTecnica.setVisibility(View.GONE);
        ivChevronTecnica.setRotation(0f);

        if (toOpen.getTag() != null && Boolean.TRUE.equals(toOpen.getTag())) {
            toOpen.setTag(false);
            return;
        }

        contentDeportiva.setTag(false);
        contentFisica.setTag(false);
        contentTecnica.setTag(false);

        toOpen.setVisibility(View.VISIBLE);
        chevronToOpen.setRotation(180f);
        toOpen.setTag(true);
    }
}