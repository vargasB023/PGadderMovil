package com.gadder.appgadder.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.PerfilDeportistaResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.PerfilDeportistaApi;
import com.gadder.appgadder.R;
import com.gadder.appgadder.Views.DetalleDeportista;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DeportistaEntrenadorAdapter extends RecyclerView.Adapter<DeportistaEntrenadorAdapter.DeportistaViewHolder> {
    private List<DeportistaModelEquipo> listaDeportistas;
    private Context context;

    public DeportistaEntrenadorAdapter(List<DeportistaModelEquipo> listaDeportistas, Context context) {
        this.listaDeportistas = listaDeportistas;
        this.context = context;
    }

    @NonNull
    @Override
    public DeportistaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_deportista_entrenador, parent, false);
        return new DeportistaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DeportistaViewHolder holder, int position) {
        DeportistaModelEquipo deportista = listaDeportistas.get(position);

        // Información del deportista
        holder.nombreDeportista.setText(deportista.getNombre_Completo());
        holder.posicionDeportista.setText(deportista.getPosicion());
        holder.dorsalDeportista.setText("#" + deportista.getDorsal());
        holder.telefonoDeportista.setText("Tel: " + deportista.getTelefono());
        holder.contactoDeportista.setText(deportista.getNombre_Contacto() + " (" + deportista.getTelefono_Contacto() + ")");

        // Obtener foto del deportista
        PerfilDeportistaApi perfilApi = ApiClient.getClient().create(PerfilDeportistaApi.class);

        perfilApi.getPerfilDeportista(deportista.getID_Deportista())
                .enqueue(new Callback<PerfilDeportistaResponse>() {
                    @Override
                    public void onResponse(Call<PerfilDeportistaResponse> call, Response<PerfilDeportistaResponse> response) {
                        if (response.isSuccessful() && response.body() != null &&
                                response.body().getPerfilDeportista() != null) {

                            String urlFoto = response.body().getPerfilDeportista().getFoto_Perfil();

                            Glide.with(context)
                                    .load(urlFoto)
                                    .placeholder(R.drawable.usuario)
                                    .into(holder.fotoDeportista);
                        } else {
                            holder.fotoDeportista.setImageResource(R.drawable.usuario);
                        }
                    }

                    @Override
                    public void onFailure(Call<PerfilDeportistaResponse> call, Throwable t) {
                        holder.fotoDeportista.setImageResource(R.drawable.usuario);
                    }
                });

        // Agregar click listener para abrir detalles del deportista
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetalleDeportista.class);
            intent.putExtra("deportista", deportista);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaDeportistas != null ? listaDeportistas.size() : 0;
    }

    public static class DeportistaViewHolder extends RecyclerView.ViewHolder {
        TextView nombreDeportista, posicionDeportista, dorsalDeportista, telefonoDeportista, contactoDeportista;
        ImageView fotoDeportista;

        public DeportistaViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreDeportista = itemView.findViewById(R.id.txtNombreDeportista);
            posicionDeportista = itemView.findViewById(R.id.txtPosicionDeportista);
            dorsalDeportista = itemView.findViewById(R.id.txtDorsalDeportista);
            telefonoDeportista = itemView.findViewById(R.id.txtTelefonoDeportista);
            contactoDeportista = itemView.findViewById(R.id.txtContactoDeportista);
            fotoDeportista = itemView.findViewById(R.id.imgFotoDeportista);
        }
    }
}
