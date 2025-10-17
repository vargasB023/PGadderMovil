package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gadder.appgadder.Model.CronogramaModelEquipo;
import com.gadder.appgadder.Model.DeportistaModelEquipo;
import com.gadder.appgadder.Model.EquipoModelEquipo;
import com.gadder.appgadder.R;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CronogramaExpandableAdapter extends RecyclerView.Adapter<CronogramaExpandableAdapter.ViewHolder> {
    private final List<CronogramaModelEquipo> eventos;
    private final Map<Integer, EquipoModelEquipo> equiposPorId;
    private final Set<Integer> itemsExpandibles = new HashSet<>();

    public CronogramaExpandableAdapter(List<CronogramaModelEquipo> eventos, Map<Integer, EquipoModelEquipo> equiposPorId) {
        this.eventos = eventos;
        this.equiposPorId = equiposPorId;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cronograma_expandible, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        CronogramaModelEquipo e = eventos.get(position);
        h.tvNombre.setText(e.getNombreEvento());
        h.tvHora.setText(e.getHora());
        h.tvTipo.setText(e.getTipoEvento());
        h.tvLugar.setText(e.getLugar());

        EquipoModelEquipo equipo = equiposPorId.get(e.getID_Equipo());
        String nombreEquipo = equipo != null ? equipo.getNombre_Equipo() : e.getNombreEquipo();
        h.tvEquipo.setText(nombreEquipo);

        String foto = equipo != null ? equipo.getFoto_Equipo() : null;
        if (foto != null && !foto.isEmpty()) {
            Glide.with(h.itemView.getContext()).load(foto).placeholder(R.drawable.usuario).into(h.ivEquipo);
        } else {
            h.ivEquipo.setImageResource(R.drawable.usuario);
        }

        // Expand/collapse
        boolean expandido = itemsExpandibles.contains(e.getID_Cronograma());
        h.listaDeportistas.setVisibility(expandido ? View.VISIBLE : View.GONE);

        h.headerEquipo.setOnClickListener(v -> {
            if (expandido) {
                itemsExpandibles.remove(e.getID_Cronograma());
            } else {
                itemsExpandibles.add(e.getID_Cronograma());
            }
            notifyItemChanged(position);
        });

        // Nombres deportistas compactos
        h.listaDeportistas.removeAllViews();
        if (equipo != null && equipo.getDeportista() != null) {
            for (DeportistaModelEquipo d : equipo.getDeportista()) {
                TextView tv = new TextView(h.itemView.getContext());
                tv.setText("• " + d.getNombre_Completo());
                tv.setTextSize(12);
                tv.setPadding(0, 4, 0, 4);
                h.listaDeportistas.addView(tv);
            }
        }
    }

    @Override
    public int getItemCount() {
        return eventos.size();
    }

    @Override
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        // Forzar el cálculo de altura para todos los elementos
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(() -> {
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().requestLayout();
            }
        });
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvHora, tvTipo, tvLugar, tvEquipo;
        ImageView ivEquipo;
        LinearLayout headerEquipo;
        LinearLayout listaDeportistas;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreEvento);
            tvHora = itemView.findViewById(R.id.tvHora);
            tvTipo = itemView.findViewById(R.id.tvTipoEvento);
            tvLugar = itemView.findViewById(R.id.tvLugar);
            tvEquipo = itemView.findViewById(R.id.tvEquipo);
            ivEquipo = itemView.findViewById(R.id.ivEquipo);
            headerEquipo = itemView.findViewById(R.id.headerEquipo);
            listaDeportistas = itemView.findViewById(R.id.listaDeportistas);
        }
    }
}


