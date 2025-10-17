package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.AsistenciaEntrenadorModel;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class AsistenciaEntrenadorAdapter extends RecyclerView.Adapter<AsistenciaEntrenadorAdapter.ViewHolder> {

    private List<AsistenciaEntrenadorModel> equipos;
    private List<AsistenciaEntrenadorModel> equiposFiltrados;
    private OnEquipoClickListener listener;

    public interface OnEquipoClickListener {
        void onEquipoClick(AsistenciaEntrenadorModel equipo);
    }

    public AsistenciaEntrenadorAdapter(List<AsistenciaEntrenadorModel> equipos, OnEquipoClickListener listener) {
        this.equipos = equipos;
        this.equiposFiltrados = new ArrayList<>(equipos);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asistencia_entrenador, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AsistenciaEntrenadorModel equipo = equiposFiltrados.get(position);
        holder.bind(equipo);
    }

    @Override
    public int getItemCount() {
        return equiposFiltrados.size();
    }

    public void filtrar(String texto) {
        equiposFiltrados.clear();
        if (texto.isEmpty()) {
            equiposFiltrados.addAll(equipos);
        } else {
            texto = texto.toLowerCase();
            for (AsistenciaEntrenadorModel equipo : equipos) {
                if (equipo.getNombre_Equipo().toLowerCase().contains(texto) ||
                        equipo.getCategoria().toLowerCase().contains(texto)) {
                    equiposFiltrados.add(equipo);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void actualizarLista() {
        equiposFiltrados.clear();
        equiposFiltrados.addAll(equipos);
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView txtNombreEquipo;
        private TextView txtCategoria;
        private TextView txtTotalDeportistas;
        private ImageView imgExpandir;
        private LinearLayout layoutExpandible;
        private RecyclerView recyclerDeportistas;
        private DeportistaAsistenciaAdapter deportistaAdapter;
        private boolean isExpanded = false;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreEquipo = itemView.findViewById(R.id.txtNombreEquipo);
            txtCategoria = itemView.findViewById(R.id.txtCategoria);
            txtTotalDeportistas = itemView.findViewById(R.id.txtTotalDeportistas);
            imgExpandir = itemView.findViewById(R.id.imgExpandir);
            layoutExpandible = itemView.findViewById(R.id.layoutExpandible);
            recyclerDeportistas = itemView.findViewById(R.id.recyclerDeportistas);

            recyclerDeportistas.setLayoutManager(new LinearLayoutManager(itemView.getContext()));
            deportistaAdapter = new DeportistaAsistenciaAdapter(new ArrayList<>());
            recyclerDeportistas.setAdapter(deportistaAdapter);

            txtTotalDeportistas.setOnClickListener(v -> toggleExpansion());
            imgExpandir.setOnClickListener(v -> toggleExpansion());
        }

        public void bind(AsistenciaEntrenadorModel equipo) {
            txtNombreEquipo.setText(equipo.getNombre_Equipo());
            txtCategoria.setText(equipo.getCategoria());
            txtTotalDeportistas.setText(String.valueOf(equipo.getTotalDeportistas()));

            deportistaAdapter.updateData(equipo.getDeportista());

            layoutExpandible.setVisibility(View.GONE);
            imgExpandir.setRotation(0);
            isExpanded = false;
        }

        private void toggleExpansion() {
            if (isExpanded) {
                layoutExpandible.setVisibility(View.GONE);
                imgExpandir.setRotation(0);
                isExpanded = false;
            } else {
                layoutExpandible.setVisibility(View.VISIBLE);
                imgExpandir.setRotation(180);
                isExpanded = true;
            }
        }
    }
}