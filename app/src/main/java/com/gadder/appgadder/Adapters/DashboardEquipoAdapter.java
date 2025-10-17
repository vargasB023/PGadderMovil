package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Model.DashEntrenadorEquipoModel;
import com.gadder.appgadder.R;

import java.util.List;

public class DashboardEquipoAdapter extends RecyclerView.Adapter<DashboardEquipoAdapter.ViewHolder> {

    private List<DashEntrenadorEquipoModel> lista;

    public DashboardEquipoAdapter(List<DashEntrenadorEquipoModel> lista) {
        this.lista = lista;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_equipo, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        DashEntrenadorEquipoModel eq = lista.get(position);
        holder.nombre.setText(eq.getNombre());
        holder.categoria.setText(eq.getCategoria());
        holder.liga.setText(eq.getLiga());

        // Cargar imagen con Glide
        Glide.with(holder.imagen.getContext())
                .load(eq.getFoto())
                .placeholder(R.drawable.usuario) // imagen de ejemplo mientras carga
                .error(R.drawable.usuario) // imagen si falla
                .into(holder.imagen);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, categoria, liga;
        ImageView imagen;

        public ViewHolder(View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.txtNombreEquipo);
            categoria = itemView.findViewById(R.id.txtCategoria);
            liga = itemView.findViewById(R.id.txtLiga);
            imagen = itemView.findViewById(R.id.imgEquipo); // NUEVO
        }
    }
}
