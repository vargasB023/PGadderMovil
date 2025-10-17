package com.gadder.appgadder.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.gadder.appgadder.Model.CronogramaModel;
import com.gadder.appgadder.R;
import java.util.List;

public class CronogramaAdapter extends RecyclerView.Adapter<CronogramaAdapter.ViewHolder> {

    private List<CronogramaModel> lista;

    public CronogramaAdapter(List<CronogramaModel> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cronograma, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CronogramaModel item = lista.get(position);
        holder.txtTipoEvento.setText(item.getTipoEvento());
        holder.txtLugar.setText(item.getLugar());
        holder.txtFechaHora.setText(item.getFecha() + " " + item.getHora());
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTipoEvento, txtLugar, txtFechaHora;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTipoEvento = itemView.findViewById(R.id.txtTipoEvento);
            txtLugar = itemView.findViewById(R.id.txtLugar);
            txtFechaHora = itemView.findViewById(R.id.txtFechaHora);
        }
    }
}
