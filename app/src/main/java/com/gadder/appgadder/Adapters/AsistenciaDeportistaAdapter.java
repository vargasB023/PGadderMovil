package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.AsistenciaDeportistaItemModel;
import com.gadder.appgadder.R;

import java.util.List;

public class AsistenciaDeportistaAdapter extends RecyclerView.Adapter<AsistenciaDeportistaAdapter.ViewHolder> {

    private List<AsistenciaDeportistaItemModel> asistencias;

    public AsistenciaDeportistaAdapter(List<AsistenciaDeportistaItemModel> asistencias) {
        this.asistencias = asistencias;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asistencia_deportista, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AsistenciaDeportistaItemModel asistencia = asistencias.get(position);
        holder.bind(asistencia);
    }

    @Override
    public int getItemCount() {
        return asistencias.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView txtNombreEquipo;
        private TextView txtEstado;
        private TextView txtNombreEvento;
        private TextView txtFecha;
        private TextView txtObservaciones;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreEquipo = itemView.findViewById(R.id.txtNombreEquipo);
            txtEstado = itemView.findViewById(R.id.txtEstado);
            txtNombreEvento = itemView.findViewById(R.id.txtNombreEvento);
            txtFecha = itemView.findViewById(R.id.txtFecha);
            txtObservaciones = itemView.findViewById(R.id.txtObservaciones);
        }

        public void bind(AsistenciaDeportistaItemModel asistencia) {
            // Estado
            String estado = asistencia.getEstado();
            txtEstado.setText(estado);

            // Color del estado
            if ("ASISTIO".equals(estado)) {
                txtEstado.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
            } else {
                txtEstado.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
            }

            // Observaciones
            String observaciones = asistencia.getObservaciones();
            if (observaciones == null || observaciones.isEmpty()) {
                observaciones = "Ninguna";
            }
            txtObservaciones.setText(observaciones);

            // Evento y fecha
            if (asistencia.getCronograma() != null) {
                txtNombreEvento.setText(asistencia.getCronograma().getNombre_Evento());
                txtFecha.setText(asistencia.getCronograma().getFecha());
                txtNombreEquipo.setText("Equipo " + asistencia.getCronograma().getID_Equipo());
            } else {
                txtNombreEvento.setText("Sin información");
                txtFecha.setText("Sin fecha");
                txtNombreEquipo.setText("Sin equipo");
            }
        }
    }
}