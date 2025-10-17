package com.gadder.appgadder.Views;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.gadder.appgadder.Model.RecuperarContrasenaResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.RecuperarContrasenaApi;
import com.gadder.appgadder.Network.RecuperarContrasenaRequest;
import com.gadder.appgadder.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RecuperarContrasena extends AppCompatActivity {

    private EditText etCorreo;
    private Spinner spRol;
    private Button btnEnviar;
    private TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperar_contrasena);

        etCorreo = findViewById(R.id.etCorreo);
        spRol = findViewById(R.id.spRol);
        btnEnviar = findViewById(R.id.btnEnviar);
        tvMensaje = findViewById(R.id.tvMensaje);

        btnEnviar.setOnClickListener(v -> {
            String correo = etCorreo.getText().toString().trim();
            String rol = spRol.getSelectedItem().toString();

            if (correo.isEmpty()) {
                etCorreo.setError("Ingresa tu correo");
                return;
            }

            RecuperarContrasenaApi api = ApiClient.getClient().create(RecuperarContrasenaApi.class);
            RecuperarContrasenaRequest request = new RecuperarContrasenaRequest(correo, rol);

            // 👇 Cambiamos Void -> RecuperarContrasenaResponse
            Call<RecuperarContrasenaResponse> call = api.recuperarContrasena(request);
            call.enqueue(new Callback<RecuperarContrasenaResponse>() {
                @Override
                public void onResponse(Call<RecuperarContrasenaResponse> call, Response<RecuperarContrasenaResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                        tvMensaje.setText(response.body().getMessage());

                        Intent intent = new Intent(RecuperarContrasena.this, RestablecerContrasena.class);

                        intent.putExtra("correo", etCorreo.getText().toString().trim());
                        intent.putExtra("rol", spRol.getSelectedItem().toString());

                        startActivity(intent);
                        finish();
                    } else {
                        tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                        tvMensaje.setText("Error al enviar: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<RecuperarContrasenaResponse> call, Throwable t) {
                    tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                    tvMensaje.setText("Error: " + t.getMessage());
                }
            });
        });
    }
}