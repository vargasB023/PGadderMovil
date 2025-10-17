package com.gadder.appgadder.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class EquipoEvaluacionAdapter extends RecyclerView.Adapter<EquipoEvaluacionAdapter.EquipoViewHolder> {
    private List<EquipoModelEquipo> equipos;
    private final Context context;

    public EquipoEvaluacionAdapter(List<EquipoModelEquipo> equipos, Context context) {
        this.equipos = equipos;
        this.context = context;
    }

    public void update(List<EquipoModelEquipo> nuevaLista) {
        this.equipos = nuevaLista != null ? nuevaLista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_equipo_evaluacion, parent, false);
        return new EquipoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {
        EquipoModelEquipo equipo = equipos.get(position);
        holder.tvNombre.setText(equipo.getNombre_Equipo());
        holder.tvCategoria.setText("Categoría: " + (equipo.getCategoria() != null ? equipo.getCategoria() : ""));
        holder.tvLiga.setText("Liga: " + (equipo.getLiga() != null ? equipo.getLiga() : ""));

        List<DeportistaModelEquipo> lista = equipo.getDeportista();
        DeportistaNombreAdapter deportistaAdapter = new DeportistaNombreAdapter(lista, context);
        holder.recyclerDeportistas.setLayoutManager(new LinearLayoutManager(context));
        holder.recyclerDeportistas.setAdapter(deportistaAdapter);

        holder.tvLabel.setOnClickListener(v -> {
            holder.recyclerDeportistas.setVisibility(
                    holder.recyclerDeportistas.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE
            );
        });
    }

    @Override
    public int getItemCount() {
        return equipos != null ? equipos.size() : 0;
    }

    static class EquipoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvCategoria, tvLiga;
        RecyclerView recyclerDeportistas;
        TextView tvLabel;
        EquipoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreEquipo);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvLiga = itemView.findViewById(R.id.tvLiga);
            recyclerDeportistas = itemView.findViewById(R.id.recyclerDeportistas);
            tvLabel = itemView.findViewById(R.id.tvDeportistasLabel);
        }
    }
}


