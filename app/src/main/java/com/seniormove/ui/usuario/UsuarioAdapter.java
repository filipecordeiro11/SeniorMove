package com.seniormove.ui.usuario;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.Usuario;

import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.ViewHolder> {

    public interface OnUsuarioListener {
        void onMudarPerfil(Usuario usuario);
        void onRedefinirSenha(Usuario usuario);
    }

    private final List<Usuario> lista;
    private final String usuarioAtual;
    private final OnUsuarioListener listener;

    public UsuarioAdapter(List<Usuario> lista, String usuarioAtual, OnUsuarioListener listener) {
        this.lista = lista;
        this.usuarioAtual = usuarioAtual;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Usuario usuario = lista.get(position);
        boolean souEu = usuario.getLogin().equals(usuarioAtual);

        holder.txtLogin.setText(usuario.getLogin() + (souEu ? " (você)" : ""));
        holder.txtPerfil.setText(Usuario.PERFIL_ADMIN.equals(usuario.getPerfil())
                ? R.string.perfil_nome_administrador : R.string.perfil_nome_cuidador);

        // Ninguém muda o próprio perfil (evita ficar sem Administrador por engano)
        holder.btnMudarPerfil.setEnabled(!souEu);
        holder.btnMudarPerfil.setOnClickListener(v -> listener.onMudarPerfil(usuario));
        holder.btnRedefinir.setOnClickListener(v -> listener.onRedefinirSenha(usuario));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtLogin, txtPerfil;
        Button btnMudarPerfil, btnRedefinir;

        ViewHolder(View itemView) {
            super(itemView);
            txtLogin = itemView.findViewById(R.id.txtLoginUsuario);
            txtPerfil = itemView.findViewById(R.id.txtPerfilUsuario);
            btnMudarPerfil = itemView.findViewById(R.id.btnMudarPerfil);
            btnRedefinir = itemView.findViewById(R.id.btnRedefinirSenha);
        }
    }
}
