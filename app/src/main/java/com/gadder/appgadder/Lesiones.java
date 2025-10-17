package com.gadder.appgadder;

import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.gadder.appgadder.Adapters.LesionesAdapter;
import com.gadder.appgadder.Model.LesionModel;
import com.gadder.appgadder.Model.ResponseLesionModel;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.LesionesApi;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Lesiones extends AppCompatActivity {
    private RecyclerView recyclerLesiones;
    private LesionesAdapter adapter;
    private List<LesionModel> listaUnificada = new ArrayList<>();
    private LesionesApi apiLesiones;
    private SearchView searchLesiones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesiones);

        recyclerLesiones = findViewById(R.id.recyclerLesiones);
        searchLesiones = findViewById(R.id.searchLesiones);
        recyclerLesiones.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LesionesAdapter(listaUnificada);
        recyclerLesiones.setAdapter(adapter);

        apiLesiones = ApiClient.getClient().create(LesionesApi.class);

        // 🔹 Cargar inicialmente un deportista (opcional)
        cargarLesiones(1);

        // 🔹 Búsqueda dinámica por ID de deportista
        searchLesiones.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                if (!query.trim().isEmpty()) {
                    try {
                        int idDeportista = Integer.parseInt(query.trim());
                        cargarLesiones(idDeportista);
                    } catch (NumberFormatException e) {
                        Toast.makeText(Lesiones.this, "Ingrese un ID numérico válido", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (!newText.trim().isEmpty()) {
                    try {
                        int idDeportista = Integer.parseInt(newText.trim());
                        cargarLesiones(idDeportista);
                    } catch (NumberFormatException e) {
                        // No hace nada si no es número
                    }
                }
                return true;
            }
        });
    }
    private void cargarLesiones(int idDeportista) {
        Call<ResponseLesionModel> call = apiLesiones.getLesiones(idDeportista);
        call.enqueue(new Callback<ResponseLesionModel>() {
            @Override
            public void onResponse(Call<ResponseLesionModel> call, Response<ResponseLesionModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaUnificada.clear();

                    // 🔹 Lesiones antes
                    if (response.body().getH_lesiones_antes() != null) {
                        for (ResponseLesionModel.LesionAntesModel l : response.body().getH_lesiones_antes()) {
                            listaUnificada.add(new LesionModel(
                                    l.getID_Lesiones_Antes(),
                                    idDeportista,   // ✅ añadimos idDeportista
                                    l.getAñadir_Lesion_Antes(),
                                    l.getFecha(),
                                    l.getDetalles_Lesion(),
                                    l.getPosicion(),
                                    l.getGravedad()
                            ));
                        }
                    }

                    // 🔹 Lesiones después
                    if (response.body().getH_lesiones_despues() != null) {
                        for (ResponseLesionModel.LesionDespuesModel l : response.body().getH_lesiones_despues()) {
                            listaUnificada.add(new LesionModel(
                                    l.getID_Lesiones_Despues(),
                                    idDeportista,   // ✅ añadimos idDeportista
                                    l.getTipo_de_lesion_producida(),
                                    l.getFecha_lesion(),
                                    l.getDetalles_lesion(),
                                    l.getTipo_evento_producido(),
                                    l.getGravedad(),
                                    true
                            ));
                        }
                    }

                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(Lesiones.this, "No se encontraron lesiones", Toast.LENGTH_SHORT).show();
                }
            }



            @Override
            public void onFailure(Call<ResponseLesionModel> call, Throwable t) {
                Toast.makeText(Lesiones.this, "Fallo: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
