package com.seniormove.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;
import com.seniormove.R;
import com.seniormove.model.Usuario;
import com.seniormove.repository.UsuarioRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.menu.MenuActivity;
import com.seniormove.util.Sessao;

public class LoginActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "seniormove_prefs";
    public static final String CHAVE_PERFIL = "perfil";
    public static final String CHAVE_USUARIO = "usuario";
    public static final String PERFIL_CUIDADOR = Usuario.PERFIL_CUIDADOR;
    public static final String PERFIL_ADMIN = Usuario.PERFIL_ADMIN;

    private UsuarioRepository usuarios;
    private EditText edtUsuario, edtSenha;

    /** Serve para "Criar conta" e "Esqueci a senha": ao voltar, mostra a mensagem e preenche o usuário. */
    private final ActivityResultLauncher<Intent> launcherConta =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), resultado -> {
                Intent dados = resultado.getData();
                if (resultado.getResultCode() == RESULT_OK && dados != null) {
                    edtUsuario.setText(dados.getStringExtra(CadastroUsuarioActivity.EXTRA_LOGIN));
                    edtSenha.setText("");
                    String mensagem = dados.getStringExtra(BaseActivity.EXTRA_MENSAGEM);
                    if (mensagem != null) {
                        Snackbar.make(findViewById(R.id.raiz), mensagem, Snackbar.LENGTH_LONG).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usuarios = new UsuarioRepository(this);
        // Contas de demonstração (criadas só na primeira vez)
        usuarios.criarSeNaoExistir("admin", "admin123", PERFIL_ADMIN);
        usuarios.criarSeNaoExistir("cuidador", "cuidador123", PERFIL_CUIDADOR);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtSenha = findViewById(R.id.edtSenha);

        findViewById(R.id.btnEntrar).setOnClickListener(v ->
                entrar(edtUsuario.getText().toString(), edtSenha.getText().toString()));
        findViewById(R.id.btnCriarConta).setOnClickListener(v ->
                launcherConta.launch(new Intent(this, CadastroUsuarioActivity.class)));
        findViewById(R.id.btnEsqueciSenha).setOnClickListener(v ->
                launcherConta.launch(new Intent(this, RecuperarSenhaActivity.class)));
        findViewById(R.id.btnDemoAdmin).setOnClickListener(v -> entrar("admin", "admin123"));
        findViewById(R.id.btnDemoCuidador).setOnClickListener(v -> entrar("cuidador", "cuidador123"));
    }

    private void entrar(String login, String senha) {
        Usuario usuario = usuarios.autenticar(login, senha);
        if (usuario == null) {
            Snackbar.make(findViewById(R.id.raiz), "Usuário ou senha incorretos.", Snackbar.LENGTH_SHORT).show();
            return;
        }

        Sessao.entrar(this, usuario);
        String nomePerfil = getString(PERFIL_ADMIN.equals(usuario.getPerfil())
                ? R.string.perfil_nome_administrador : R.string.perfil_nome_cuidador);

        Intent menu = new Intent(this, MenuActivity.class);
        menu.putExtra(BaseActivity.EXTRA_MENSAGEM, "Você entrou como " + nomePerfil + ".");
        startActivity(menu);
        finish();
    }
}
