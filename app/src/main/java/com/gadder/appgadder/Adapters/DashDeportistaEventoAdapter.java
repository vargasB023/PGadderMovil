package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.DashDeportistaEventoModel;
import com.gadder.appgadder.R;

import java.util.List;

public class DashDeportistaEventoAdapter extends RecyclerView.Adapter<DashDeportistaEventoAdapter.EventoViewHolder> {

    private final List<DashDeportistaEventoModel> listaEventos;

    public DashDeportistaEventoAdapter(List<DashDeportistaEventoModel> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        DashDeportistaEventoModel evento = listaEventos.get(position);

        holder.txtNombreEvento.setText(evento.getNombreEvento());
        holder.txtTipoEvento.setText(evento.getTipoEvento());

        String fecha = evento.getFecha();
        String hora = evento.getHora();
        if (!fecha.isEmpty() && !hora.isEmpty()) {
            holder.txtFechaHora.setText(fecha + " | " + hora);
        } else {
            holder.txtFechaHora.setText(fecha + hora);
        }

        holder.txtLugar.setText(evento.getLugar());

        String equipo = evento.getNombreEquipo();
        String categoria = evento.getCategoria();
        if (!equipo.isEmpty() && !categoria.isEmpty()) {
            holder.txtEquipo.setText(equipo + " - " + categoria);
        } else {
            holder.txtEquipo.setText(equipo + categoria);
        }
    }

    @Override
    public int getItemCount() {
        return listaEventos.size();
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