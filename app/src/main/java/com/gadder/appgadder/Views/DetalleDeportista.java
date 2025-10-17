package com.gadder.appgadder.Views;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.PerfilDeportistaResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.PerfilDeportistaApi;
import com.gadder.appgadder.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleDeportista extends AppCompatActivity {
    private ImageView imgFotoDeportista;
    private TextView txtNombreCompleto, txtNoDocumento, txtFechaNacimiento, txtGenero, 
                     txtDireccion, txtTelefono, txtEps, txtPosicion, txtDorsal, 
                     txtTipoSangre, txtAlergias, txtNombreContacto, txtParentescoContacto, 
                     txtTelefonoContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_deportista);

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        initViews();

        DeportistaModelEquipo deportista = (DeportistaModelEquipo) getIntent().getSerializableExtra("deportista");
        
        if (deportista != null) {
            mostrarDatosDeportista(deportista);
        } else {
            Toast.makeText(this, "Error al cargar datos del deportista", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void initViews() {
        imgFotoDeportista = findViewById(R.id.imgFotoDeportista);
        txtNombreCompleto = findViewById(R.id.txtNombreCompleto);
        txtNoDocumento = findViewById(R.id.txtNoDocumento);
        txtFechaNacimiento = findViewById(R.id.txtFechaNacimiento);
        txtGenero = findViewById(R.id.txtGenero);
        txtDireccion = findViewById(R.id.txtDireccion);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtEps = findViewById(R.id.txtEps);
        txtPosicion = findViewById(R.id.txtPosicion);
        txtDorsal = findViewById(R.id.txtDorsal);
        txtTipoSangre = findViewById(R.id.txtTipoSangre);
        txtAlergias = findViewById(R.id.txtAlergias);
        txtNombreContacto = findViewById(R.id.txtNombreContacto);
        txtParentescoContacto = findViewById(R.id.txtParentescoContacto);
        txtTelefonoContacto = findViewById(R.id.txtTelefonoContacto);
    }

    private void mostrarDatosDeportista(DeportistaModelEquipo deportista) {
        // Mostrar datos básicos
        txtNombreCompleto.setText(deportista.getNombre_Completo());
        txtNoDocumento.setText("Documento: " + deportista.getNo_Documento());
        txtFechaNacimiento.setText("Fecha de nacimiento: " + deportista.getFecha_Nacimiento());
        txtGenero.setText("Género: " + deportista.getGenero());
        txtDireccion.setText("Dirección: " + deportista.getDireccion());
        txtTelefono.setText("Teléfono: " + deportista.getTelefono());
        txtEps.setText("EPS: " + deportista.getEps());
        txtPosicion.setText("Posición: " + deportista.getPosicion());
        txtDorsal.setText("Dorsal: " + deportista.getDorsal());
        txtTipoSangre.setText("Tipo de sangre: " + deportista.getTipo_De_Sangre());
        txtAlergias.setText("Alergias: " + deportista.getAlergias());
        txtNombreContacto.setText("Contacto: " + deportista.getNombre_Contacto());
        txtParentescoContacto.setText("Parentesco: " + deportista.getParentesco_Contacto());
        txtTelefonoContacto.setText("Teléfono contacto: " + deportista.getTelefono_Contacto());

        cargarFotoDeportista(deportista.getID_Deportista());
    }

    private void cargarFotoDeportista(int idDeportista) {
        PerfilDeportistaApi perfilApi = ApiClient.getClient().create(PerfilDeportistaApi.class);

        perfilApi.getPerfilDeportista(idDeportista)
                .enqueue(new Callback<PerfilDeportistaResponse>() {
                    @Override
                    public void onResponse(Call<PerfilDeportistaResponse> call, Response<PerfilDeportistaResponse> response) {
                        if (response.isSuccessful() && response.body() != null &&
                                response.body().getPerfilDeportista() != null) {

                            String urlFoto = response.body().getPerfilDeportista().getFoto_Perfil();

                            Glide.with(DetalleDeportista.this)
                                    .load(urlFoto)
                                    .placeholder(R.drawable.usuario)
                                    .into(imgFotoDeportista);
                        } else {
                            imgFotoDeportista.setImageResource(R.drawable.usuario);
                        }
                    }

                    @Override
                    public void onFailure(Call<PerfilDeportistaResponse> call, Throwable t) {
                        imgFotoDeportista.setImageResource(R.drawable.usuario);
                    }
                });
    }
}
