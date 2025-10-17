package com.gadder.appgadder.Views;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.Entrenador_model;
import com.gadder.appgadder.Model.PerfilEntrenadorModel;
import com.gadder.appgadder.Model.PerfilEntrenadorResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.PerfilEntrenadorApi;
import com.gadder.appgadder.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilEntrenador extends AppCompatActivity {

    private CircleImageView imgFotoPerfilEntrenador;
    private EditText edtNombreCompleto, edtDocumento, edtFechaNacimiento, edtDireccion, edtTelefono,
            edtCertificacion, edtExperiencia, edtCorreo;
    private FloatingActionButton btnCambiarFoto;
    private View btnGuardarCambios, btnEditarPerfil;

    private ActivityResultLauncher<Intent> galeriaLauncher;
    private ActivityResultLauncher<Intent> camaraLauncher;
    private Uri fotoUri;
    private boolean modoEdicion = false;

    private static final String PREFS_NAME = "perfil_entrenador";
    private static final int REQUEST_CODE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_entrenador);
        // Recuperar el ID que viene del Intent
        int idPerfilEntrenador = getIntent().getIntExtra("idPerfilEntrenador", -1);

        if (idPerfilEntrenador == -1) {
            Toast.makeText(this, "Error: no se recibió el ID del perfil", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        LinearLayout footer = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        verificarPermisos();

        // Referencias UI
        imgFotoPerfilEntrenador = findViewById(R.id.imgFotoPerfilEntrenador);
        //Aquí pones la imagen por defecto
        imgFotoPerfilEntrenador.setImageResource(R.drawable.entrenador);
        btnCambiarFoto = findViewById(R.id.btnEditarFotoEntrenador);
        edtNombreCompleto = findViewById(R.id.edtNombreCompletoEntrenador);
        edtDocumento = findViewById(R.id.edtDocumentoEntrenador);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimientoEntrenador);
        edtDireccion = findViewById(R.id.edtDireccionEntrenador);
        edtTelefono = findViewById(R.id.edtTelefonoEntrenador);
        edtCertificacion = findViewById(R.id.edtCertificacionEntrenador);
        edtExperiencia = findViewById(R.id.edtExperienciaEntrenador);
        edtCorreo = findViewById(R.id.edtCorreoEntrenador);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambiosEntrenador);
        btnEditarPerfil = findViewById(R.id.btnEditarPerfilEntrenador);

        btnGuardarCambios.setVisibility(View.GONE);
        btnCambiarFoto.setVisibility(View.GONE);
        habilitarCampos(false);

        // Lanzadores para resultado de cámara y galería
        galeriaLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        fotoUri = result.getData().getData();
                        imgFotoPerfilEntrenador.setImageURI(fotoUri);
                        subirFotoAlServidor(fotoUri, idPerfilEntrenador);
                    }
                }
        );
        camaraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        imgFotoPerfilEntrenador.setImageURI(fotoUri);

                        //SUBIR AL SERVIDOR AUTOMÁTICAMENTE
                        subirFotoAlServidor(fotoUri, idPerfilEntrenador);
                    }
                }
        );
        // Botón cambiar foto
        btnCambiarFoto.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v, Gravity.END);
            popup.getMenu().add("Tomar foto");
            popup.getMenu().add("Elegir de galería");

            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Tomar foto")) {
                    abrirCamara();
                } else {
                    Intent intentGaleria = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    galeriaLauncher.launch(intentGaleria);
                }
                return true;
            });
            popup.show();
        });

        // Botón editar perfil
        btnEditarPerfil.setOnClickListener(v -> {
            modoEdicion = true;
            habilitarCampos(true);
            btnEditarPerfil.setVisibility(View.GONE);
            btnGuardarCambios.setVisibility(View.VISIBLE);
            btnCambiarFoto.setVisibility(View.VISIBLE);
        });

        // Botón guardar cambios
        btnGuardarCambios.setOnClickListener(v -> {
            if (modoEdicion) {
                guardarDatos();
                habilitarCampos(false);
                btnGuardarCambios.setVisibility(View.GONE);
                btnEditarPerfil.setVisibility(View.VISIBLE);
                btnCambiarFoto.setVisibility(View.GONE);
                modoEdicion = false;
            }
        });

        // Fecha de nacimiento: abrir datepicker solo en modo edición
        edtFechaNacimiento.setOnClickListener(v -> {
            if (modoEdicion) mostrarDatePicker();
        });

        cargarDatos();
        cargarPerfilDesdeAPI(idPerfilEntrenador);

    }
    //Configuracion foto del perfil entrenador
    private void mostrarFotoPerfil(String urlFoto) {
        if (urlFoto == null || urlFoto.trim().isEmpty()) {
            // No hay foto -> pongo la de Ronaldo
            Glide.with(this)
                    //si todo esta bien debe cargar la foto de entrenador
                    .load(R.drawable.entrenador)
                    .circleCrop()
                    .into(imgFotoPerfilEntrenador);
        } else {
            // Hay URL -> cargo desde el servidor
            Glide.with(this)
                    .load(urlFoto)
                    .placeholder(R.drawable.ronaldinho) // mientras carga
                    .error(R.drawable.entrenador)  // si falla debe aparecer esta imagen
                    .circleCrop()
                    .into(imgFotoPerfilEntrenador);
        }
    }

    private void cargarPerfilDesdeAPI(int idPerfilEntrenador) {
        PerfilEntrenadorApi api = ApiClient.getClient().create(PerfilEntrenadorApi.class);

        Call<PerfilEntrenadorResponse> call = api.getPerfilEntrenador(idPerfilEntrenador);

        call.enqueue(new Callback<PerfilEntrenadorResponse>() {
            @Override
            public void onResponse(Call<PerfilEntrenadorResponse> call, Response<PerfilEntrenadorResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PerfilEntrenadorResponse perfilResponse = response.body();

                    // --- Datos del entrenador ---
                    Entrenador_model entrenador = perfilResponse.getEntrenador();
                    edtNombreCompleto.setText(entrenador.getNombre_Completo());
                    edtDocumento.setText(entrenador.getNo_Documento());
                    edtFechaNacimiento.setText(entrenador.getFecha_Nacimiento());
                    edtDireccion.setText(entrenador.getDireccion());
                    edtTelefono.setText(entrenador.getTelefono());
                    edtCertificacion.setText(entrenador.getCertificacion());
                    edtExperiencia.setText(entrenador.getExperiencia());
                    edtCorreo.setText(entrenador.getEmail());

                    //aqui se llama la funcion de Foto del perfil
                    PerfilEntrenadorModel perfil = perfilResponse.getPerfil_Entrenador();
                    String urlFoto = perfil.getFoto_Perfil();

                    mostrarFotoPerfil(urlFoto);

                } else {
                    Toast.makeText(PerfilEntrenador.this, "Error cargando perfil", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<PerfilEntrenadorResponse> call, Throwable t) {
                Toast.makeText(PerfilEntrenador.this, "Fallo conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void verificarPermisos() {
        // Permiso cámara
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CODE);
        }

        // Permiso lectura imágenes según versión Android
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_CODE);
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_CODE);
            }
        }
    }
    private boolean tienePermisoDeLectura() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED;
        } else {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        }
    }
    private void abrirCamara() {
        Intent intentCamara = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intentCamara.resolveActivity(getPackageManager()) != null) {
            try {
                File fotoFile = crearArchivoImagen();
                if (fotoFile != null) {
                    fotoUri = FileProvider.getUriForFile(
                            this,
                            getPackageName() + ".fileprovider",
                            fotoFile
                    );
                    intentCamara.putExtra(MediaStore.EXTRA_OUTPUT, fotoUri);
                    camaraLauncher.launch(intentCamara);
                }
            } catch (IOException e) {
                Toast.makeText(this, "Error al crear archivo para la foto", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private File crearArchivoImagen() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String nombreArchivo = "JPEG_" + timeStamp + "_";
        File almacenamientoDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(nombreArchivo, ".jpg", almacenamientoDir);
    }

    private void mostrarDatePicker() {
        final Calendar calendario = Calendar.getInstance();
        int año = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String fechaFormateada = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    edtFechaNacimiento.setText(fechaFormateada);
                },
                año, mes, dia
        );

        Calendar fechaMin = Calendar.getInstance();
        fechaMin.set(1950, Calendar.JANUARY, 1);
        datePicker.getDatePicker().setMinDate(fechaMin.getTimeInMillis());
        datePicker.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePicker.show();
    }

    private void guardarDatos() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("direccion", edtDireccion.getText().toString());
        editor.putString("telefono", edtTelefono.getText().toString());
        editor.putString("certificacion", edtCertificacion.getText().toString());
        editor.putString("experiencia", edtExperiencia.getText().toString());

        if (fotoUri != null) {
            editor.putString("fotoUri", fotoUri.toString());
        }

        editor.apply();
        Snackbar.make(findViewById(android.R.id.content), "Cambios guardados ✅", Snackbar.LENGTH_LONG).show();
    }

    private void cargarDatos() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        edtNombreCompleto.setText(prefs.getString("nombre", ""));
        edtDocumento.setText(prefs.getString("documento", ""));
        edtFechaNacimiento.setText(prefs.getString("fechaNacimiento", ""));
        edtDireccion.setText(prefs.getString("direccion", ""));
        edtTelefono.setText(prefs.getString("telefono", ""));
        edtCertificacion.setText(prefs.getString("certificacion", ""));
        edtExperiencia.setText(prefs.getString("experiencia", ""));
        edtCorreo.setText(prefs.getString("correo", ""));

        String fotoGuardada = prefs.getString("fotoUri", null);
        if (fotoGuardada != null && tienePermisoDeLectura()) {
            fotoUri = Uri.parse(fotoGuardada);
            imgFotoPerfilEntrenador.setImageURI(fotoUri);
        } else if (fotoGuardada != null) {
            Toast.makeText(this, "No tienes permisos para cargar la imagen guardada", Toast.LENGTH_SHORT).show();
        }
    }

    private void habilitarCampos(boolean habilitar) {
        edtNombreCompleto.setEnabled(false);
        edtDocumento.setEnabled(false);
        edtFechaNacimiento.setEnabled(false);

        edtDireccion.setEnabled(habilitar);
        edtDireccion.setBackgroundColor(habilitar ? Color.WHITE : Color.LTGRAY);
        edtTelefono.setEnabled(habilitar);
        edtCertificacion.setEnabled(habilitar);
        edtExperiencia.setEnabled(habilitar);
        edtCorreo.setEnabled(false);
    }

    // Opcional: manejar respuesta a permisos
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE) {
            // Aquí podrías manejar si los permisos fueron denegados y mostrar mensajes o cerrar funciones
        }
    }

    private void subirFotoAlServidor(Uri uri, int idPerfil) {
        String filePath = getPathFromUri(uri);
        if (filePath == null) {
            Toast.makeText(this, "No se pudo obtener la ruta de la imagen", Toast.LENGTH_SHORT).show();
            return;
        }

        File file = new File(filePath);
        RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), file);
        MultipartBody.Part body = MultipartBody.Part.createFormData("foto_Perfil", file.getName(), requestFile);

        PerfilEntrenadorApi api = ApiClient.getClient().create(PerfilEntrenadorApi.class);
        Call<PerfilEntrenadorResponse> call = api.actualizarFotoPerfil(idPerfil, body);

        call.enqueue(new Callback<PerfilEntrenadorResponse>() {
            @Override
            public void onResponse(Call<PerfilEntrenadorResponse> call, Response<PerfilEntrenadorResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PerfilEntrenadorResponse perfilResponse = response.body();
                    String nuevaFotoUrl = perfilResponse.getPerfil_Entrenador().getFoto_Perfil();

                    mostrarFotoPerfil(nuevaFotoUrl);

                    Toast.makeText(PerfilEntrenador.this, "Foto actualizada en servidor ", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(PerfilEntrenador.this, "Error al subir la foto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PerfilEntrenadorResponse> call, Throwable t) {
                Toast.makeText(PerfilEntrenador.this, "Fallo conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getPathFromUri(Uri uri) {
        String[] projection = {MediaStore.Images.Media.DATA};
        Cursor cursor = getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            String path = cursor.getString(column_index);
            cursor.close();
            return path;
        }
        return null;
    }
}
