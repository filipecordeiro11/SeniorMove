package com.seniormove.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.seniormove.R;
import com.seniormove.model.Usuario;
import com.seniormove.repository.UsuarioRepository;
import com.seniormove.ui.BaseActivity;

/** Recuperar a senha sem internet: o usuário responde a pergunta de segurança e define uma senha nova. */
public class RecuperarSenhaActivity extends BaseActivity {

    private UsuarioRepository usuarios;
    private Usuario usuario;
    private EditText edtUsuario, edtResposta, edtNovaSenha, edtConfirmar;
    private TextView txtPergunta;
    private View containerResposta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperar_senha);
        configurarToolbar(getString(R.string.recuperar_titulo), true);

        usuarios = new UsuarioRepository(this);
        edtUsuario = findViewById(R.id.edtRecUsuario);
        edtResposta = findViewById(R.id.edtRecResposta);
        edtNovaSenha = findViewById(R.id.edtRecNovaSenha);
        edtConfirmar = findViewById(R.id.edtRecConfirmar);
        txtPergunta = findViewById(R.id.txtPerguntaSeguranca);
        containerResposta = findViewById(R.id.containerResposta);

        findViewById(R.id.btnContinuar).setOnClickListener(v -> continuar());
        findViewById(R.id.btnRedefinir).setOnClickListener(v -> redefinir());
    }

    /** Passo 1: acha o usuário e mostra a pergunta de segurança dele. */
    private void continuar() {
        usuario = usuarios.buscarPorLogin(edtUsuario.getText().toString());
        if (usuario == null || usuario.getPerguntaSeguranca() == null) {
            containerResposta.setVisibility(View.GONE);
            mostrarMensagem("Usuário não encontrado ou sem pergunta de segurança. Peça ao Administrador para redefinir a senha.");
            return;
        }
        txtPergunta.setText(usuario.getPerguntaSeguranca());
        containerResposta.setVisibility(View.VISIBLE);
    }

    /** Passo 2: confere a resposta e troca a senha. */
    private void redefinir() {
        if (usuario == null) return;

        String nova = edtNovaSenha.getText().toString();
        if (!usuarios.respostaCorreta(usuario, edtResposta.getText().toString())) {
            mostrarMensagem("Resposta incorreta.");
            return;
        }
        if (nova.length() < 4) {
            mostrarMensagem("A senha precisa ter pelo menos 4 caracteres.");
            return;
        }
        if (!nova.equals(edtConfirmar.getText().toString())) {
            mostrarMensagem("As senhas não são iguais.");
            return;
        }

        usuarios.redefinirSenha(usuario, nova);
        Intent resultado = new Intent()
                .putExtra(EXTRA_MENSAGEM, "Senha alterada! Entre com a senha nova.")
                .putExtra(CadastroUsuarioActivity.EXTRA_LOGIN, usuario.getLogin());
        setResult(RESULT_OK, resultado);
        finish();
    }
}
