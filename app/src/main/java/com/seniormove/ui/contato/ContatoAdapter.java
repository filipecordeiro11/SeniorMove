package com.seniormove.ui.contato;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Idoso;
import com.seniormove.util.FotoUtil;

import java.util.List;

public class ContatoAdapter extends RecyclerView.Adapter<ContatoAdapter.ViewHolder> {

    public interface OnContatoListener {
        void onLigar(Idoso idoso);
        void onMensagem(Idoso idoso);
    }

    private final List<Idoso> lista;
    private final OnContatoListener listener;

    public ContatoAdapter(List<Idoso> lista, OnContatoListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contato, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Idoso idoso = lista.get(position);
        String telefone = idoso.getTelefone() == null ? "" : idoso.getTelefone().trim();
        boolean temTelefone = !telefone.isEmpty();

        holder.txtNome.setText(idoso.getNome());
        FotoUtil.carregar(holder.imgFoto, idoso.getFotoPath());
        holder.txtTelefone.setText(temTelefone ? telefone : "Sem telefone cadastrado");
        holder.btnLigar.setEnabled(temTelefone);
        holder.btnMensagem.setEnabled(temTelefone);
        holder.btnLigar.setOnClickListener(v -> listener.onLigar(idoso));
        holder.btnMensagem.setOnClickListener(v -> listener.onMensagem(idoso));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtTelefone;
        Button btnLigar, btnMensagem;
        ImageView imgFoto;

        ViewHolder(View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNomeContato);
            txtTelefone = itemView.findViewById(R.id.txtTelefoneContato);
            imgFoto = itemView.findViewById(R.id.imgFotoContato);
            btnLigar = itemView.findViewById(R.id.btnLigar);
            btnMensagem = itemView.findViewById(R.id.btnMensagem);
        }
    }
}
