package com.gadder.appgadder.Views;

import android.content.Intent;
import android.graphics.Color;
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
import com.gadder.appgadder.Network.RestablecerContrasenaRequest;
import com.gadder.appgadder.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RestablecerContrasena extends AppCompatActivity {

    private EditText etOtp, etNuevaContrasena;
    private Button btnRestablecer;
    private TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restablecer_contrasena);

        // Referencias a la vista
        etOtp = findViewById(R.id.etOtp);
        etNuevaContrasena = findViewById(R.id.etNuevaContrasena);
        btnRestablecer = findViewById(R.id.btnRestablecer);
        tvMensaje = findViewById(R.id.tvMensaje);

        // Acción al presionar el botón
        btnRestablecer.setOnClickListener(v -> {
            String otp = etOtp.getText().toString().trim();
            String nuevaContrasena = etNuevaContrasena.getText().toString().trim();

            if (otp.isEmpty() || nuevaContrasena.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            restablecerPassword(otp, nuevaContrasena);
        });
    }

    private void restablecerPassword(String otp, String nuevaContrasena) {
        RecuperarContrasenaApi api = ApiClient.getClient().create(RecuperarContrasenaApi.class);

        // Nueva request solo con otp y nueva contraseña
        RestablecerContrasenaRequest request = new RestablecerContrasenaRequest(otp, nuevaContrasena);

        Call<RecuperarContrasenaResponse> call = api.restablecerContrasena(request);

        call.enqueue(new Callback<RecuperarContrasenaResponse>() {
            @Override
            public void onResponse(Call<RecuperarContrasenaResponse> call, Response<RecuperarContrasenaResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String mensaje = response.body().getMessage();
                    tvMensaje.setText(mensaje);
                    tvMensaje.setTextColor(Color.parseColor("#388E3C")); // verde éxito

                    // Ir a login o home después de 2s
                    tvMensaje.postDelayed(() -> {
                        Intent intent = new Intent(RestablecerContrasena.this, Home.class);
                        startActivity(intent);
                        finish();
                    }, 2000);

                } else {
                    tvMensaje.setText("Error al restablecer la contraseña");
                    tvMensaje.setTextColor(Color.parseColor("#D32F2F"));
                }
            }

            @Override
            public void onFailure(Call<RecuperarContrasenaResponse> call, Throwable t) {
                tvMensaje.setText("Error de conexión: " + t.getMessage());
                tvMensaje.setTextColor(Color.parseColor("#D32F2F"));
            }
        });
    }
}