package com.seniormove.ui.usuario;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.FrameLayout;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.seniormove.R;
import com.seniormove.model.Usuario;
import com.seniormove.repository.UsuarioRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.util.Sessao;

import java.util.List;

/** Tela só do Administrador: ver as contas, mudar o perfil e redefinir senhas. */
public class UsuariosActivity extends BaseActivity {

    private UsuarioRepository usuarios;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!Sessao.isAdmin(this)) {
            finish();
            return;
        }
        setContentView(R.layout.activity_lista_simples);
        configurarToolbar(getString(R.string.menu_usuarios), true);
        configurarEstadoVazio(R.drawable.ic_usuarios, getString(R.string.usuarios_vazio), "");

        usuarios = new UsuarioRepository(this);
        recyclerView = findViewById(R.id.recyclerLista);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (usuarios != null) carregarLista();
    }

    private void carregarLista() {
        List<Usuario> lista = usuarios.listarTodos();
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);
        recyclerView.setAdapter(new UsuarioAdapter(lista, Sessao.usuario(this), new UsuarioAdapter.OnUsuarioListener() {
            @Override
            public void onMudarPerfil(Usuario usuario) {
                mudarPerfil(usuario);
            }

            @Override
            public void onRedefinirSenha(Usuario usuario) {
                pedirNovaSenha(usuario);
            }
        }));
    }

    private void mudarPerfil(Usuario usuario) {
        boolean eraAdmin = Usuario.PERFIL_ADMIN.equals(usuario.getPerfil());
        String novoPerfil = eraAdmin ? Usuario.PERFIL_CUIDADOR : Usuario.PERFIL_ADMIN;
        if (!usuarios.alterarPerfil(usuario, novoPerfil)) {
            mostrarMensagem("O sistema precisa ter pelo menos um Administrador.");
            return;
        }
        mostrarMensagem(usuario.getLogin() + " agora é "
                + getString(eraAdmin ? R.string.perfil_nome_cuidador : R.string.perfil_nome_administrador) + ".");
        carregarLista();
    }

    private void pedirNovaSenha(Usuario usuario) {
        EditText campo = new EditText(this);
        campo.setHint(R.string.nova_senha);
        campo.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        int margem = (int) (24 * getResources().getDisplayMetrics().density);
        FrameLayout caixa = new FrameLayout(this);
        caixa.setPadding(margem, margem / 2, margem, 0);
        caixa.addView(campo);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Redefinir senha de " + usuario.getLogin())
                .setView(caixa)
                .setPositiveButton(R.string.salvar, (dialogo, botao) -> {
                    String nova = campo.getText().toString();
                    if (nova.length() < 4) {
                        mostrarMensagem("A senha precisa ter pelo menos 4 caracteres.");
                        return;
                    }
                    usuarios.redefinirSenha(usuario, nova);
                    mostrarMensagem("Senha de " + usuario.getLogin() + " redefinida.");
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
