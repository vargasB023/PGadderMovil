package com.gadder.appgadder.Views;

import static android.app.ProgressDialog.show;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.HeaderHelper;
import com.gadder.appgadder.Model.PerfilDeportistaResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.PerfilDeportistaApi;
import com.gadder.appgadder.R;
import com.gadder.appgadder.FooterHelper;
import com.gadder.appgadder.Model.Deportista_model;
import com.gadder.appgadder.Model.PerfilDeportistaModel;
import com.google.android.material.snackbar.Snackbar;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilDeportista extends AppCompatActivity {

    private de.hdodenhof.circleimageview.CircleImageView imgFotoPerfil;
    private EditText edtNombre, edtDocumento, edtFechaNacimiento, edtDireccion, edtTelefono, edtCorreo,
            edtEPS, edtDorsal, edtAlergias, edtContacto, edtTelefonoContacto;
    private Button btnGuardarCambios, btnEditarPerfil;
    private com.google.android.material.floatingactionbutton.FloatingActionButton btnEditarFoto;

    private ActivityResultLauncher<Intent> galeriaLauncher;
    private ActivityResultLauncher<Intent> camaraLauncher;
    private boolean modoEdicion = false;

    private Uri fotoUri;

    private static final String PREFS_NAME = "perfil_deportista"; // Nombre de SharedPreferences
    private static final int REQUEST_CODE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_deportista);

        int idPerfilDeportista = getIntent().getIntExtra("idPerfilDeportista", -1);

        if (idPerfilDeportista == -1) {
            Toast.makeText(this, "Error: no se recibió el ID del perfil", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        LinearLayout footer_app = findViewById(R.id.footer);
        FooterHelper.setupFooter(this, footer_app);

        ImageButton menuOpciones = findViewById(R.id.menuOpciones);
        HeaderHelper.setupHeader(this, menuOpciones);

        verificarPermisos();

        // Referencias
        imgFotoPerfil = findViewById(R.id.imgFotoPerfilDeportista);

        edtNombre = findViewById(R.id.edtNombreCompleto);
        edtDocumento = findViewById(R.id.edtDocumento);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);
        edtEPS = findViewById(R.id.edtEPS);
        edtDorsal = findViewById(R.id.edtDorsal);
        edtAlergias = findViewById(R.id.edtAlergias);
        edtContacto = findViewById(R.id.edtNombreContacto);
        edtTelefonoContacto = findViewById(R.id.edtTelefonoContacto);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambiosDeportista);
        btnEditarPerfil = findViewById(R.id.btneditarper);
        btnEditarFoto = findViewById(R.id.btnEditarFotoDeportista);

        // Estado inicial
        btnGuardarCambios.setVisibility(View.GONE);
        btnEditarFoto.setVisibility(View.GONE);
        habilitarCampos(false);

        // galeria
        galeriaLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        fotoUri = result.getData().getData();
                        imgFotoPerfil.setImageURI(fotoUri);
                        subirFotoServidor(fotoUri, idPerfilDeportista);
                    }
                }
        );

        // camara
        camaraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        imgFotoPerfil.setImageURI(fotoUri);

                        //SUBIR AL SERVIDOR AUTOMÁTICAMENTE
                        subirFotoServidor(fotoUri, idPerfilDeportista);
                    }
                }
        );

        // btn para editar la foto
        btnEditarFoto.setOnClickListener(v -> {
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
            btnEditarFoto.setVisibility(View.VISIBLE);
        });

        // Botón guardar
        btnGuardarCambios.setOnClickListener(v -> {
            if (modoEdicion) {
                guardarDatos();
                habilitarCampos(false);
                btnGuardarCambios.setVisibility(View.GONE);
                btnEditarPerfil.setVisibility(View.VISIBLE);
                btnEditarFoto.setVisibility(View.GONE);
                modoEdicion = false;
            }
        });

        // Fecha nacimiento con date picker
        edtFechaNacimiento.setOnClickListener(v -> {
            if (modoEdicion) mostrarDatePicker();
        });

        // Cargar datos guardados
        cargarDatos();
        cargarPerfilAPI(idPerfilDeportista);
    }
    //Configuracion foto del perfil entrenador
    private void mostrarFotoPerfil(String urlFoto) {
        if (urlFoto == null || urlFoto.trim().isEmpty()) {
            // No hay foto -> pongo la de Ronaldo
            Glide.with(this)
                    //si todo esta bien debe cargar la foto de entrenador
                    .load(R.drawable.depor)
                    .circleCrop()
                    .into(imgFotoPerfil);
        } else {
            // Hay URL -> cargo desde el servidor
            Glide.with(this)
                    .load(urlFoto)
                    .placeholder(R.drawable.depor) // mientras carga
                    .error(R.drawable.depor)  // si falla debe aparecer esta imagen
                    .circleCrop()
                    .into(imgFotoPerfil);
        }
    }
    private void cargarPerfilAPI(int idPerfilDeportista){
        PerfilDeportistaApi api = ApiClient.getClient().create(PerfilDeportistaApi.class);

        Call<PerfilDeportistaResponse> call = api.getPerfilDeportista(idPerfilDeportista);

        call.enqueue(new Callback<PerfilDeportistaResponse>() {

            @Override
            public void onResponse(Call<PerfilDeportistaResponse> call, Response<PerfilDeportistaResponse> response) {
                if(response.isSuccessful()&& response.body()!= null){
                    PerfilDeportistaResponse perfilDeportistaResponse = response.body();
                    Deportista_model deportista = perfilDeportistaResponse.getDeportista();
                    edtNombre.setText(deportista.getNombre_Completo());
                    edtDocumento.setText(deportista.getNo_Documento());
                    edtFechaNacimiento.setText(deportista.getFecha_Nacimiento());
                    edtDireccion.setText(deportista.getDireccion());
                    edtTelefono.setText(deportista.getTelefono());
                    edtCorreo.setText(deportista.getEmail());
                    edtEPS.setText(deportista.getEps());
                    edtDorsal.setText(deportista.getDorsal());
                    edtAlergias.setText(deportista.getAlergias());
                    edtContacto.setText(deportista.getNombre_Contacto());
                    edtTelefonoContacto.setText(deportista.getTelefono_Contacto());

                    PerfilDeportistaModel perfilDep = perfilDeportistaResponse.getPerfilDeportista();
                    String urlFoto = perfilDep.getFoto_Perfil();

                    mostrarFotoPerfil(urlFoto);

                } else {
                    Toast.makeText(PerfilDeportista.this, "Error cargando perfil", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<PerfilDeportistaResponse> call, Throwable t) {
                Toast.makeText(PerfilDeportista.this, "Fallo la conexion" + t.getMessage(), Toast.LENGTH_SHORT).show();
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
                Snackbar.make(findViewById(android.R.id.content),"Error al crear archivo para la foto", Snackbar.LENGTH_LONG).show();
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
        int año = calendario.get(Calendar.YEAR) - 18;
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

        Calendar fechaMax = Calendar.getInstance();
        fechaMax.set(Calendar.YEAR, año);
        datePicker.getDatePicker().setMaxDate(fechaMax.getTimeInMillis());

        datePicker.show();
    }

    private void guardarDatos() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("nombre", edtNombre.getText().toString());
        editor.putString("documento", edtDocumento.getText().toString());
        editor.putString("fechaNacimiento", edtFechaNacimiento.getText().toString());
        editor.putString("direccion", edtDireccion.getText().toString());
        editor.putString("telefono", edtTelefono.getText().toString());
        editor.putString("correo", edtCorreo.getText().toString());
        editor.putString("eps", edtEPS.getText().toString());
        editor.putString("dorsal", edtDorsal.getText().toString());
        editor.putString("alergias", edtAlergias.getText().toString());
        editor.putString("nombreContacto", edtContacto.getText().toString());
        editor.putString("telefonoContacto", edtTelefonoContacto.getText().toString());

        if (fotoUri != null) {
            editor.putString("fotoUri", fotoUri.toString());
        }

        editor.apply();
        Snackbar.make(findViewById(android.R.id.content), "Cambios guardados ✅", Snackbar.LENGTH_LONG).show();
    }

    private void cargarDatos() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        edtNombre.setText(prefs.getString("nombre", ""));
        edtDocumento.setText(prefs.getString("documento", ""));
        edtFechaNacimiento.setText(prefs.getString("fechaNacimiento", ""));
        edtDireccion.setText(prefs.getString("direccion", ""));
        edtTelefono.setText(prefs.getString("telefono", ""));
        edtCorreo.setText(prefs.getString("correo", ""));
        edtEPS.setText(prefs.getString("eps", ""));
        edtDorsal.setText(prefs.getString("dorsal", ""));
        edtAlergias.setText(prefs.getString("alergias", ""));
        edtContacto.setText(prefs.getString("nombreContacto", ""));
        edtTelefonoContacto.setText(prefs.getString("telefonoContacto", ""));

        String fotoGuardada = prefs.getString("fotoUri", null);
        if (fotoGuardada != null && tienePermisoDeLectura()) {
            fotoUri = Uri.parse(fotoGuardada);
            imgFotoPerfil.setImageURI(fotoUri);
        } else if (fotoGuardada != null) {
            Snackbar.make(findViewById(android.R.id.content), "No tienes permisos para cargar la imagen guardada", Snackbar.LENGTH_LONG).show();
        }
    }

    private void habilitarCampos(boolean habilitar) {
        edtNombre.setEnabled(false);
        edtDocumento.setEnabled(false);
        edtFechaNacimiento.setEnabled(false);
        edtDireccion.setEnabled(habilitar);
        edtTelefono.setEnabled(habilitar);
        edtCorreo.setEnabled(false);
        edtEPS.setEnabled(habilitar);
        edtDorsal.setEnabled(habilitar);
        edtAlergias.setEnabled(habilitar);
        edtContacto.setEnabled(habilitar);
        edtTelefonoContacto.setEnabled(habilitar);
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
    private void subirFotoServidor(Uri uri, int idDeportista) {
        try {
            File file = getFileFromUri(uri); // Nuevo método
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), file);
            MultipartBody.Part body = MultipartBody.Part.createFormData("foto_Perfil", file.getName(), requestFile);

            PerfilDeportistaApi api = ApiClient.getClient().create(PerfilDeportistaApi.class);
            Call<PerfilDeportistaResponse> call = api.actualizarFotoPerfil(idDeportista, body);

            call.enqueue(new Callback<PerfilDeportistaResponse>() {
                @Override
                public void onResponse(Call<PerfilDeportistaResponse> call, Response<PerfilDeportistaResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        String nuevaFotoUrl = response.body().getPerfilDeportista().getFoto_Perfil();
                        mostrarFotoPerfil(nuevaFotoUrl);
                        Toast.makeText(PerfilDeportista.this, "Foto actualizada en servidor ✅", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(PerfilDeportista.this, "Error al subir la foto", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<PerfilDeportistaResponse> call, Throwable t) {
                    Toast.makeText(PerfilDeportista.this,
                            "Fallo conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error procesando la imagen", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Convierte un Uri en un File temporal.
     * Compatible con URIs de galería y cámara.
     */
    private File getFileFromUri(Uri uri) throws IOException {
        InputStream inputStream = getContentResolver().openInputStream(uri);
        String extension = ".jpg"; // opcional: puedes detectar MIME real
        File tempFile = File.createTempFile("upload_", extension, getCacheDir());

        OutputStream outputStream = new FileOutputStream(tempFile);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) > 0) {
            outputStream.write(buffer, 0, length);
        }

        outputStream.close();
        inputStream.close();

        return tempFile;
    }

}