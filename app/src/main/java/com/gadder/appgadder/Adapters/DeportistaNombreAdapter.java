package com.gadder.appgadder.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.R;
import com.gadder.appgadder.Views.EvaluacionDeportistaDetalle;

import java.util.List;

public class DeportistaNombreAdapter extends RecyclerView.Adapter<DeportistaNombreAdapter.VH> {
    private final List<DeportistaModelEquipo> deportistas;
    private final Context context;

    public DeportistaNombreAdapter(List<DeportistaModelEquipo> deportistas, Context context) {
        this.deportistas = deportistas;
        this.context = context;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_deportista_nombre, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        DeportistaModelEquipo d = deportistas.get(position);
        holder.nombre.setText(d.getNombre_Completo());
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent i = new android.content.Intent(context, EvaluacionDeportistaDetalle.class);
            i.putExtra("idDeportista", d.getID_Deportista());
            i.putExtra("nombreDeportista", d.getNombre_Completo());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return deportistas != null ? deportistas.size() : 0;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView nombre;
        VH(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.tvNombreDeportista);
        }
    }
}


