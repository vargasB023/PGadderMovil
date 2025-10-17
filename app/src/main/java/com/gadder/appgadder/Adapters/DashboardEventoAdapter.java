package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.DashEntrenadorEventoModel;
import com.gadder.appgadder.R;

import java.util.List;

public class DashboardEventoAdapter extends RecyclerView.Adapter<DashboardEventoAdapter.EventoViewHolder> {

    private final List<DashEntrenadorEventoModel> listaEventos;

    public DashboardEventoAdapter(List<DashEntrenadorEventoModel> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        DashEntrenadorEventoModel evento = listaEventos.get(position);

        holder.txtNombreEvento.setText(evento.getNombreEvento());
        holder.txtTipoEvento.setText(evento.getTipoEvento());
        holder.txtFechaHora.setText(evento.getFecha() + "  " + evento.getHora());
        holder.txtLugar.setText(evento.getLugar());

        // ✅ Muestra correctamente los datos del equipo anidado
        if (evento.getEquipo() != null) {
            String nombreEquipo = evento.getEquipo().getNombreEquipo() != null ?
                    evento.getEquipo().getNombreEquipo() : "Sin nombre";

            String categoria = evento.getEquipo().getCategoria() != null ?
                    evento.getEquipo().getCategoria() : "Sin categoría";

            holder.txtEquipo.setText(nombreEquipo + " - " + categoria);
        } else {
            holder.txtEquipo.setText("Equipo no asignado");
        }
    }

    @Override
    public int getItemCount() {
        return listaEventos != null ? listaEventos.size() : 0;
    }

    static class EventoViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreEvento, txtTipoEvento, txtFechaHora, txtLugar, txtEquipo;

        public EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreEvento = itemView.findViewById(R.id.txtNombreEvento);
            txtTipoEvento = itemView.findViewById(R.id.txtTipoEvento);
            txtFechaHora = itemView.findViewById(R.id.txtFechaHora);
            txtLugar = itemView.findViewById(R.id.txtLugar);
            txtEquipo = itemView.findViewById(R.id.txtEquipo);
        }
    }
}