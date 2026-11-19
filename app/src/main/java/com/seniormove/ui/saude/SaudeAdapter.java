package com.seniormove.ui.saude;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.CatalogoSaude;
import com.seniormove.model.Idoso;
import com.seniormove.util.FotoUtil;

import java.util.List;
import java.util.Set;

public class SaudeAdapter extends RecyclerView.Adapter<SaudeAdapter.ViewHolder> {

    public interface OnSaudeClickListener {
        void onSaudeClick(Idoso idoso);
    }

    private final List<Idoso> lista;
    private final OnSaudeClickListener listener;

    public SaudeAdapter(List<Idoso> lista, OnSaudeClickListener listener) {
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

        List<String> doencas = CatalogoSaude.paraLista(idoso.getDoencas());
        Set<String> restricoes = CatalogoSaude.restricoesEfetivas(idoso);
        String detalhe;
        if (doencas.isEmpty() && restricoes.isEmpty()) {
            detalhe = "Sem doenças ou restrições cadastradas";
        } else {
            detalhe = "Doenças: " + (doencas.isEmpty() ? "nenhuma" : TextUtils.join(", ", doencas))
                    + " · Restrições: " + (restricoes.isEmpty() ? "nenhuma" : TextUtils.join(", ", restricoes));
        }
        holder.txtDetalhes.setText(detalhe);
        FotoUtil.carregar(holder.imgFoto, idoso.getFotoPath());
        holder.itemView.setOnClickListener(v -> listener.onSaudeClick(idoso));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtDetalhes;
        ImageView imgFoto;

        ViewHolder(View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNomeIdoso);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhesIdoso);
            imgFoto = itemView.findViewById(R.id.imgFotoIdoso);
        }
    }
}
