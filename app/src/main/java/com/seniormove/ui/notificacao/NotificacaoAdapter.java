package com.seniormove.ui.notificacao;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Notificacao;

import java.util.List;

public class NotificacaoAdapter extends RecyclerView.Adapter<NotificacaoAdapter.ViewHolder> {

    public interface OnNotificacaoClickListener {
        void onNotificacaoClick(Notificacao notificacao);
    }

    private final List<Notificacao> lista;
    private final OnNotificacaoClickListener listener;

    public NotificacaoAdapter(List<Notificacao> lista, OnNotificacaoClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notificacao, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Notificacao n = lista.get(position);
        holder.txtTitulo.setText(n.getIdosoNome() + " — " + n.getExercicioNome());

        String status = n.isConfirmada() ? "CONFIRMADA" : "PENDENTE (toque para confirmar)";
        holder.txtStatus.setText(status + " · " + n.getDataHora());

        int cor = n.isConfirmada() ? R.color.status_confirmada : R.color.status_pendente;
        holder.txtStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), cor));

        holder.itemView.setOnClickListener(v -> listener.onNotificacaoClick(n));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtStatus;

        ViewHolder(View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTituloNotificacao);
            txtStatus = itemView.findViewById(R.id.txtStatusNotificacao);
        }
    }
}
