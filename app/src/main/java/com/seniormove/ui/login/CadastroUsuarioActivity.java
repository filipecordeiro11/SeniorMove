package com.seniormove.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import com.seniormove.R;
import com.seniormove.repository.UsuarioRepository;
import com.seniormove.ui.BaseActivity;

/** Tela para criar uma conta nova. Quem se cadastra por aqui entra sempre como Cuidador. */
public class CadastroUsuarioActivity extends BaseActivity {

    public static final String EXTRA_LOGIN = "login";

    private UsuarioRepository usuarios;
    private EditText edtUsuario, edtSenha, edtConfirmar, edtPergunta, edtResposta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuario);
        configurarToolbar(getString(R.string.criar_conta), true);

        usuarios = new UsuarioRepository(this);
        edtUsuario = findViewById(R.id.edtNovoUsuario);
        edtSenha = findViewById(R.id.edtNovaSenha);
        edtConfirmar = findViewById(R.id.edtConfirmarSenha);
        edtPergunta = findViewById(R.id.edtPergunta);
        edtResposta = findViewById(R.id.edtResposta);
        findViewById(R.id.btnCriarConta).setOnClickListener(v -> criar());
    }

    private void criar() {
        String login = edtUsuario.getText().toString().trim();
        String senha = edtSenha.getText().toString();
        String confirmar = edtConfirmar.getText().toString();
        String pergunta = edtPergunta.getText().toString().trim();
        String resposta = edtResposta.getText().toString().trim();

        if (login.length() < 3) {
            mostrarMensagem("O usuário precisa ter pelo menos 3 letras.");
            return;
        }
        if (senha.length() < 4) {
            mostrarMensagem("A senha precisa ter pelo menos 4 caracteres.");
            return;
        }
        if (!senha.equals(confirmar)) {
            mostrarMensagem("As senhas não são iguais.");
            return;
        }
        if (pergunta.length() < 5 || resposta.isEmpty()) {
            mostrarMensagem("Preencha a pergunta de segurança e a resposta (ela serve para recuperar a senha).");
            return;
        }
        if (!usuarios.criarConta(login, senha, LoginActivity.PERFIL_CUIDADOR, pergunta, resposta)) {
            mostrarMensagem("Esse usuário já existe. Escolha outro.");
            return;
        }

        Intent resultado = new Intent()
                .putExtra(EXTRA_MENSAGEM, "Conta criada! Entre com seu usuário e senha.")
                .putExtra(EXTRA_LOGIN, login);
        setResult(RESULT_OK, resultado);
        finish();
    }
}
