package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Model.DashEntrenadorDeportistaModel;
import com.gadder.appgadder.R;

import java.util.List;

public class DashboardDeportistaAdapter extends RecyclerView.Adapter<DashboardDeportistaAdapter.ViewHolder> {

    private List<DashEntrenadorDeportistaModel> lista;

    public DashboardDeportistaAdapter(List<DashEntrenadorDeportistaModel> lista) {
        this.lista = lista;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_deportista, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        DashEntrenadorDeportistaModel dep = lista.get(position);
        holder.nombre.setText(dep.getNombre());
        holder.posicion.setText(dep.getPosicion());
        Glide.with(holder.itemView.getContext())
                .load(dep.getFoto())
                .into(holder.foto);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, posicion;
        ImageView foto;

        public ViewHolder(View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.txtNombreDeportista);
            posicion = itemView.findViewById(R.id.txtPosicion);
            foto = itemView.findViewById(R.id.imgDeportista);
        }
    }
}
