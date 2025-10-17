package com.gadder.appgadder.Adapters;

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

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CompaneroAdapter extends RecyclerView.Adapter<CompaneroAdapter.ViewHolder> {
    private List<DeportistaModelEquipo> lista;
    private int idDeportista; // para identificar al usuario logueado

    public CompaneroAdapter(List<DeportistaModelEquipo> lista) {
        this.lista = lista;
        this.idDeportista = idDeportista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_companero, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DeportistaModelEquipo d = lista.get(position);

        // Seteamos los datos básicos
        holder.txtTelefono.setText("Tel: " + d.getTelefono());
        holder.txtContacto.setText("Contacto: " + d.getNombre_Contacto() + " (" + d.getTelefono_Contacto() + ")");

        // 🔎 Llamamos a la API de perfil para obtener la foto
        PerfilDeportistaApi perfilApi = ApiClient.getClient().create(PerfilDeportistaApi.class);

        perfilApi.getPerfilDeportista(d.getID_Deportista())
                .enqueue(new Callback<PerfilDeportistaResponse>() {
                    @Override
                    public void onResponse(Call<PerfilDeportistaResponse> call, Response<PerfilDeportistaResponse> response) {
                        if (response.isSuccessful() && response.body() != null &&
                                response.body().getPerfilDeportista() != null) {
                            String urlFoto = response.body().getPerfilDeportista().getFoto_Perfil();

                            Glide.with(holder.itemView.getContext())
                                    .load(urlFoto)
                                    .placeholder(R.drawable.usuario) // 👈 placeholder por defecto
                                    .into(holder.imgCompanero);
                        } else {
                            holder.imgCompanero.setImageResource(R.drawable.usuario);
                        }
                    }

                    @Override
                    public void onFailure(Call<PerfilDeportistaResponse> call, Throwable t) {
                        holder.imgCompanero.setImageResource(R.drawable.usuario);
                    }
                });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCompanero;
        TextView txtTelefono, txtContacto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCompanero = itemView.findViewById(R.id.imgCompanero);
            txtTelefono = itemView.findViewById(R.id.txtTelefono);
            txtContacto = itemView.findViewById(R.id.txtContacto);
        }
    }
}