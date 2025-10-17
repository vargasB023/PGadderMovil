package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.AsistenciaModel;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class AsistenciaItemAdapter extends RecyclerView.Adapter<AsistenciaItemAdapter.ViewHolder> {

    private List<AsistenciaModel> asistencias;

    public AsistenciaItemAdapter(List<AsistenciaModel> asistencias) {
        this.asistencias = asistencias;
    }

    public void updateData(List<AsistenciaModel> newAsistencias) {
        this.asistencias = newAsistencias != null ? newAsistencias : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asistencia_detalle, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AsistenciaModel asistencia = asistencias.get(position);
        holder.bind(asistencia);
    }

    @Override
    public int getItemCount() {
        return asistencias.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView txtEstado;
        private TextView txtObservaciones;
        private TextView txtEvento;
        private TextView txtFecha;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtEstado = itemView.findViewById(R.id.txtEstado);
            txtObservaciones = itemView.findViewById(R.id.txtObservaciones);
            txtEvento = itemView.findViewById(R.id.txtEvento);
            txtFecha = itemView.findViewById(R.id.txtFecha);
        }

        public void bind(AsistenciaModel asistencia) {
            String estado = asistencia.getEstado();
            txtEstado.setText(estado);

            if ("ASISTIO".equals(estado)) {
                txtEstado.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
            } else {
                txtEstado.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
            }

            String observaciones = asistencia.getObservaciones();
            if (observaciones == null || observaciones.isEmpty()) {
                observaciones = "Ninguna";
            }
            txtObservaciones.setText(observaciones);

            if (asistencia.getCronograma() != null) {
                txtEvento.setText(asistencia.getCronograma().getNombre_Evento());
                txtFecha.setText(asistencia.getCronograma().getFecha());
            } else {
                txtEvento.setText("Sin información");
                txtFecha.setText("Sin fecha");
            }
        }
    }
}