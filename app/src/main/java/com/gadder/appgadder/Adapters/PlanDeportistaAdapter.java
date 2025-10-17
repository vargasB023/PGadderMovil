package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.PlanEntrenamientoModel;
import com.gadder.appgadder.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PlanDeportistaAdapter extends RecyclerView.Adapter<PlanDeportistaAdapter.PlanViewHolder> {

    private List<PlanEntrenamientoModel> planes;
    private OnPlanClickListener onPlanClickListener;

    public interface OnPlanClickListener {
        void onPlanClick(PlanEntrenamientoModel plan);
    }

    public PlanDeportistaAdapter() {
        this.planes = new ArrayList<>();
    }

    public void actualizarPlanes(List<PlanEntrenamientoModel> nuevosPlanes) {
        this.planes.clear();
        if (nuevosPlanes != null) {
            this.planes.addAll(nuevosPlanes);
        }
        notifyDataSetChanged();
    }

    public void setOnPlanClickListener(OnPlanClickListener listener) {
        this.onPlanClickListener = listener;
    }

    @NonNull
    @Override
    public PlanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_plan_deportista, parent, false);
        return new PlanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlanViewHolder holder, int position) {
        PlanEntrenamientoModel plan = planes.get(position);
        holder.bind(plan);
    }

    @Override
    public int getItemCount() {
        return planes.size();
    }

    class PlanViewHolder extends RecyclerView.ViewHolder {
        private TextView tvNombrePlan;
        private TextView tvObjetivo;
        private TextView tvDuracion;
        private TextView tvFechaInicio;
        private TextView tvFechaFin;
        private TextView tvEstado;
        private TextView tvEquipo;

        public PlanViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombrePlan = itemView.findViewById(R.id.tvNombrePlan);
            tvObjetivo = itemView.findViewById(R.id.tvObjetivo);
            tvDuracion = itemView.findViewById(R.id.tvDuracion);
            tvFechaInicio = itemView.findViewById(R.id.tvFechaInicio);
            tvFechaFin = itemView.findViewById(R.id.tvFechaFin);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            tvEquipo = itemView.findViewById(R.id.tvEquipo);

            itemView.setOnClickListener(v -> {
                if (onPlanClickListener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        onPlanClickListener.onPlanClick(planes.get(position));
                    }
                }
            });
        }

        public void bind(PlanEntrenamientoModel plan) {
            tvNombrePlan.setText(plan.getNombre_Plan() != null ? plan.getNombre_Plan() : "Sin nombre");
            tvObjetivo.setText(plan.getObjetivo() != null ? plan.getObjetivo() : "Sin objetivo");
            tvDuracion.setText(plan.getDuracion() != null ? plan.getDuracion() + " semanas" : "Sin duración");
            tvFechaInicio.setText(formatearFecha(plan.getFecha_inicio()));
            tvFechaFin.setText(formatearFecha(plan.getFecha_fin()));
            tvEstado.setText(plan.getEstado() != null ? plan.getEstado() : "Sin estado");
            tvEquipo.setText(plan.getNombreEquipo());
        }

        private String formatearFecha(String fecha) {
            if (fecha == null || fecha.trim().isEmpty()) {
                return "Fecha no disponible";
            }
            
            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                Date date = inputFormat.parse(fecha);
                return outputFormat.format(date);
            } catch (ParseException e) {
                return fecha;
            }
        }
    }
}
