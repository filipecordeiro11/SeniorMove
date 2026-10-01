package com.seniormove.ui.exercicio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Exercicio;

import java.util.List;

public class ExercicioAdapter extends RecyclerView.Adapter<ExercicioAdapter.ViewHolder> {

    public interface OnExercicioClickListener {
        void onExercicioClick(Exercicio exercicio);
    }

    private final List<Exercicio> lista;
    private final OnExercicioClickListener listener;

    public ExercicioAdapter(List<Exercicio> lista, OnExercicioClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exercicio, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Exercicio exercicio = lista.get(position);
        holder.txtNome.setText(exercicio.getNome());
        holder.txtDetalhes.setText(exercicio.getCategoria() + " · " + exercicio.getDuracaoMinutos() + " min");
        holder.itemView.setOnClickListener(v -> listener.onExercicioClick(exercicio));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtDetalhes;
        ViewHolder(View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNomeExercicio);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhesExercicio);
        }
    }
}
