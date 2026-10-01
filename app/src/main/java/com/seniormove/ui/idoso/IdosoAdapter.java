package com.seniormove.ui.idoso;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Idoso;

import java.util.List;

public class IdosoAdapter extends RecyclerView.Adapter<IdosoAdapter.ViewHolder> {

    public interface OnIdosoClickListener {
        void onIdosoClick(Idoso idoso);
    }

    private final List<Idoso> lista;
    private final OnIdosoClickListener listener;

    public IdosoAdapter(List<Idoso> lista, OnIdosoClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_idoso, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Idoso idoso = lista.get(position);
        holder.txtNome.setText(idoso.getNome());
        holder.txtDetalhes.setText(idoso.getIdade() + " anos · " + (idoso.isAtivo() ? "Ativo" : "Inativo"));
        holder.itemView.setOnClickListener(v -> listener.onIdosoClick(idoso));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtDetalhes;
        ViewHolder(View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNomeIdoso);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhesIdoso);
        }
    }
}
