package com.gadder.appgadder.Adapters;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.PlanEntrenamientoModel;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class EjercicioAdapter extends RecyclerView.Adapter<EjercicioAdapter.EjercicioViewHolder> {

    private List<PlanEntrenamientoModel.Ejercicio> ejercicios;

    public EjercicioAdapter(List<PlanEntrenamientoModel.Ejercicio> ejercicios) {
        this.ejercicios = ejercicios != null ? ejercicios : new ArrayList<>();
    }

    @NonNull
    @Override
    public EjercicioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ejercicio, parent, false);
        return new EjercicioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EjercicioViewHolder holder, int position) {
        PlanEntrenamientoModel.Ejercicio ejercicio = ejercicios.get(position);
        holder.bind(ejercicio);
    }

    @Override
    public int getItemCount() {
        return ejercicios.size();
    }

    public void actualizarEjercicios(List<PlanEntrenamientoModel.Ejercicio> nuevosEjercicios) {
        this.ejercicios = nuevosEjercicios != null ? nuevosEjercicios : new ArrayList<>();
        Log.d("EjercicioAdapter", "Actualizando ejercicios: " + this.ejercicios.size());
        notifyDataSetChanged();
    }

    static class EjercicioViewHolder extends RecyclerView.ViewHolder {
        private TextView tvNombreEjercicio;
        private TextView tvTipoEjercicio;
        private TextView tvDuracion;
        private TextView tvSeries;
        private TextView tvDescripcion;

        public EjercicioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreEjercicio = itemView.findViewById(R.id.tvNombreEjercicio);
            tvTipoEjercicio = itemView.findViewById(R.id.tvTipoEjercicio);
            tvDuracion = itemView.findViewById(R.id.tvDuracion);
            tvSeries = itemView.findViewById(R.id.tvSeries);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
        }

        public void bind(PlanEntrenamientoModel.Ejercicio ejercicio) {
            tvNombreEjercicio.setText(ejercicio.nombre_Ejer);
            tvTipoEjercicio.setText(ejercicio.tipo_Ejer);
            tvDescripcion.setText(ejercicio.descripcion);

            if (ejercicio.rel_Ejercicio_Sesion != null) {
                tvDuracion.setText(ejercicio.rel_Ejercicio_Sesion.duracion_min + " min");
                tvSeries.setText(ejercicio.rel_Ejercicio_Sesion.series + " x " + ejercicio.rel_Ejercicio_Sesion.repeticiones);
            } else {
                tvDuracion.setText("N/A");
                tvSeries.setText("N/A");
            }
        }
    }
}
