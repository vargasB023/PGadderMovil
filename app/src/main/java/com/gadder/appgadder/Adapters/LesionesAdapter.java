package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.gadder.appgadder.Model.LesionModel;
import com.gadder.appgadder.R;
import java.util.ArrayList;
import java.util.List;

public class LesionesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<LesionModel> listaLesiones = new ArrayList<>();
    private static final int VIEW_TYPE_ANTES = 0;
    private static final int VIEW_TYPE_DESPUES = 1;

    public LesionesAdapter(List<LesionModel> listaLesiones) {
        this.listaLesiones = listaLesiones != null ? listaLesiones : new ArrayList<>();
    }

    public void actualizarLista(List<LesionModel> nuevaLista) {
        this.listaLesiones = nuevaLista != null ? nuevaLista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return listaLesiones.get(position).esAntes() ? VIEW_TYPE_ANTES : VIEW_TYPE_DESPUES;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ANTES) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.itemcard_lesion_antes, parent, false);
            return new AntesViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.itemcard_lesiones_despues, parent, false);
            return new DespuesViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        LesionModel lesion = listaLesiones.get(position);
        if (holder instanceof AntesViewHolder) {
            AntesViewHolder h = (AntesViewHolder) holder;
            h.txtId.setText("ID Lesión: " + safe(String.valueOf(lesion.getId())));
            h.txtDeportista.setText("ID Deportista: " + safe(String.valueOf(lesion.getIdDeportista())));
            h.txtTipo.setText("Tipo: " + safe(lesion.getTipoAntes()));
            h.txtFecha.setText("Fecha: " + safe(lesion.getFechaAntes()));
            h.txtDetalles.setText("Detalles: " + safe(lesion.getDetallesAntes()));
            h.txtGravedad.setText("Gravedad: " + safe(lesion.getGravedadAntes()));
            h.txtPosicion.setText("Posición: " + safe(lesion.getPosicionAntes()));
        } else if (holder instanceof DespuesViewHolder) {
            DespuesViewHolder h = (DespuesViewHolder) holder;
            h.txtId.setText("ID Lesión: " + safe(String.valueOf(lesion.getId())));
            h.txtDeportista.setText("ID Deportista: " + safe(String.valueOf(lesion.getIdDeportista())));
            h.txtTipo.setText("Tipo: " + safe(lesion.getTipoDespues()));
            h.txtFecha.setText("Fecha: " + safe(lesion.getFechaDespues()));
            h.txtDetalles.setText("Detalles: " + safe(lesion.getDetallesDespues()));
            h.txtEvento.setText("Evento: " + safe(lesion.getEventoDespues()));
            h.txtGravedad.setText("Gravedad: " + safe(lesion.getGravedadDespues()));
        }
    }

    @Override
    public int getItemCount() {
        return listaLesiones != null ? listaLesiones.size() : 0;
    }

    private String safe(String value) {
        return (value != null && !value.trim().isEmpty()) ? value : "N/A";
    }

    static class AntesViewHolder extends RecyclerView.ViewHolder {
        TextView txtId, txtDeportista, txtTipo, txtFecha, txtDetalles, txtGravedad, txtPosicion;
        public AntesViewHolder(@NonNull View itemView) {
            super(itemView);
            txtId = itemView.findViewById(R.id.txtIdAntes);
            txtDeportista = itemView.findViewById(R.id.txtDeportistaAntes); // 🔹 nuevo en XML
            txtTipo = itemView.findViewById(R.id.txtTipoAntes);
            txtFecha = itemView.findViewById(R.id.txtFechaAntes);
            txtDetalles = itemView.findViewById(R.id.txtDetallesAntes);
            txtGravedad = itemView.findViewById(R.id.txtGravedadAntes);
            txtPosicion = itemView.findViewById(R.id.txtPosicionAntes);
        }
    }

    static class DespuesViewHolder extends RecyclerView.ViewHolder {
        TextView txtId, txtDeportista, txtTipo, txtFecha, txtDetalles, txtEvento, txtGravedad;
        public DespuesViewHolder(@NonNull View itemView) {
            super(itemView);
            txtId = itemView.findViewById(R.id.txtIdDespues);
            txtDeportista = itemView.findViewById(R.id.txtDeportistaDespues); // 🔹 nuevo en XML
            txtTipo = itemView.findViewById(R.id.txtTipoDespues);
            txtFecha = itemView.findViewById(R.id.txtFechaDespues);
            txtDetalles = itemView.findViewById(R.id.txtDetallesDespues);
            txtEvento = itemView.findViewById(R.id.txtEventoDespues);
            txtGravedad = itemView.findViewById(R.id.txtGravedadDespues);
        }
    }
}


