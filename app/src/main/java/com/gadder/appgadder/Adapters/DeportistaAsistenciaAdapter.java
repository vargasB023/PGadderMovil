package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.DeportistaAsistenciaModel;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class DeportistaAsistenciaAdapter extends RecyclerView.Adapter<DeportistaAsistenciaAdapter.ViewHolder> {

    private List<DeportistaAsistenciaModel> deportistas;

    public DeportistaAsistenciaAdapter(List<DeportistaAsistenciaModel> deportistas) {
        this.deportistas = deportistas;
    }

    public void updateData(List<DeportistaAsistenciaModel> newDeportistas) {
        this.deportistas = newDeportistas != null ? newDeportistas : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_deportista_asistencia, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DeportistaAsistenciaModel deportista = deportistas.get(position);
        holder.bind(deportista);
    }

    @Override
    public int getItemCount() {
        return deportistas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView txtNombreDeportista;
        private RecyclerView recyclerAsistencias;
        private AsistenciaItemAdapter asistenciaAdapter;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreDeportista = itemView.findViewById(R.id.txtNombreDeportista);
            recyclerAsistencias = itemView.findViewById(R.id.recyclerAsistencias);

            recyclerAsistencias.setLayoutManager(new LinearLayoutManager(itemView.getContext()));
            asistenciaAdapter = new AsistenciaItemAdapter(new ArrayList<>());
            recyclerAsistencias.setAdapter(asistenciaAdapter);
        }

        public void bind(DeportistaAsistenciaModel deportista) {
            txtNombreDeportista.setText(deportista.getNombre_Completo());
            asistenciaAdapter.updateData(deportista.getAsistencia());
        }
    }
}