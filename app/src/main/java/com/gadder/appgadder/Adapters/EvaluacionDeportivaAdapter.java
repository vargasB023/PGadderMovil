package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gadder.appgadder.Model.EvaluacionDeportistaModels.EvaluacionRoot;
import com.gadder.appgadder.R;

import java.util.ArrayList;
import java.util.List;

public class EvaluacionDeportivaAdapter extends RecyclerView.Adapter<EvaluacionDeportivaAdapter.ViewHolder> {

    private final List<EvaluacionRoot> data = new ArrayList<>();

    public void submit(List<EvaluacionRoot> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evaluacion_deportiva, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        EvaluacionRoot it = data.get(position);
        h.tvFecha.setText(it.fecha);
        h.tvObs.setText(it.observaciones);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFecha; TextView tvObs;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvObs = itemView.findViewById(R.id.tvObservaciones);
        }
    }
}


