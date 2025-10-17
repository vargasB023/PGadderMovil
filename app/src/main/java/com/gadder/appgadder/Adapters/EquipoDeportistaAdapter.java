package com.gadder.appgadder.Adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.Model.PerfilEntrenadorResponse;
import com.gadder.appgadder.Network.ApiClient;
import com.gadder.appgadder.Network.PerfilEntrenadorApi;
import com.gadder.appgadder.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EquipoDeportistaAdapter extends RecyclerView.Adapter<EquipoDeportistaAdapter.EquipoViewHolder> {
    private List<EquipoModelEquipo> listaEquipos;
    private Context context;

    public EquipoDeportistaAdapter(List<EquipoModelEquipo> listaEquipos, Context context) {
        this.listaEquipos = listaEquipos;
        this.context = context;
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_equipo_deportista, parent, false);
        return new EquipoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {
        EquipoModelEquipo equipo = listaEquipos.get(position);
        Log.d("DEBUG-Adapter", "Mostrando equipo: " + equipo.getNombre_Equipo());

        // Información del equipo
        holder.nombreEquipo.setText(equipo.getNombre_Equipo());
        holder.categoriaEquipo.setText(equipo.getCategoria());
        holder.ligaEquipo.setText(equipo.getLiga());
        
        // Mostrar foto del equipo
        if (equipo.getFoto_Equipo() != null && !equipo.getFoto_Equipo().isEmpty()) {
            Glide.with(context)
                    .load(equipo.getFoto_Equipo())
                    .placeholder(R.drawable.usuario)
                    .into(holder.fotoEquipo);
        } else {
            holder.fotoEquipo.setImageResource(R.drawable.usuario);
        }

        // Configurar RecyclerView de deportistas
        if (equipo.getDeportista() != null && !equipo.getDeportista().isEmpty()) {
            holder.numDeportistas.setText("Deportistas: " + equipo.getDeportista().size());
            
            // Crear adapter para deportistas (solo teléfonos)
            DeportistaDeportistaAdapter deportistaAdapter = new DeportistaDeportistaAdapter(equipo.getDeportista(), context);
            holder.recyclerDeportistas.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
            holder.recyclerDeportistas.setAdapter(deportistaAdapter);
        } else {
            holder.numDeportistas.setText("Deportistas: 0");
        }
    }

    @Override
    public int getItemCount() {
        return listaEquipos != null ? listaEquipos.size() : 0;
    }

    public static class EquipoViewHolder extends RecyclerView.ViewHolder {
        TextView nombreEquipo, categoriaEquipo, ligaEquipo, numDeportistas;
        ImageView fotoEquipo;
        RecyclerView recyclerDeportistas;

        public EquipoViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreEquipo = itemView.findViewById(R.id.txtNombreEquipo);
            categoriaEquipo = itemView.findViewById(R.id.txtCategoriaEquipo);
            ligaEquipo = itemView.findViewById(R.id.txtLigaEquipo);
            numDeportistas = itemView.findViewById(R.id.txtNumDeportistas);
            fotoEquipo = itemView.findViewById(R.id.imgFotoEquipo);
            recyclerDeportistas = itemView.findViewById(R.id.recyclerDeportistas);
        }
    }
}
