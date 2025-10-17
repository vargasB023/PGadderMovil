package com.gadder.appgadder.Adapters;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.Notificacion;
import com.gadder.appgadder.R;

import java.util.List;

public class NotificacionesAdapter extends RecyclerView.Adapter<NotificacionesAdapter.ViewHolder> {

    private List<Notificacion> lista;

    public NotificacionesAdapter(List<Notificacion> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notificacion, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Notificacion noti = lista.get(position);

        // Manejo de posibles null
        holder.tvTitulo.setText(noti.getTitulo() != null ? noti.getTitulo() : "");
        holder.tvDescripcion.setText(noti.getCuerpo() != null ? noti.getCuerpo() : "");
        holder.tvFecha.setText("Fecha: " + (noti.getFecha() != null ? noti.getFecha() : ""));

        // Como no hay lugar ni hora en Notificacion, los dejamos vacíos
        holder.tvLugar.setText("Lugar: ");
        holder.tvHora.setText("Hora: ");
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvDescripcion, tvLugar, tvFecha, tvHora;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvLugar = itemView.findViewById(R.id.tvLugar);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvHora = itemView.findViewById(R.id.tvHora);
        }
    }
}
