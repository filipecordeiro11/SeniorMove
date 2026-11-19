package com.seniormove.ui.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.seniormove.R;
import com.seniormove.data.remote.FirestoreSyncService;
import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;
import com.seniormove.repository.ExercicioRepository;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.contato.ContatoActivity;
import com.seniormove.ui.exercicio.ExercicioListActivity;
import com.seniormove.ui.idoso.IdosoListActivity;
import com.seniormove.ui.login.LoginActivity;
import com.seniormove.ui.notificacao.NotificacaoActivity;
import com.seniormove.ui.saude.SaudeListActivity;
import com.seniormove.ui.usuario.UsuariosActivity;
import com.seniormove.util.Sessao;

public class MenuActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        configurarToolbar(getString(R.string.app_name), false);

        boolean admin = Sessao.isAdmin(this);
        String perfil = Sessao.perfil(this);

        // Quem está logado e o que esse perfil pode fazer
        String nomePerfil = getString(admin ? R.string.perfil_nome_administrador : R.string.perfil_nome_cuidador);
        String texto = getString(R.string.menu_boas_vindas, Sessao.usuario(this), nomePerfil)
                + "\n" + getString(admin ? R.string.perfil_desc_admin : R.string.perfil_desc_cuidador);
        if (admin) {
            FirestoreSyncService nuvem = new FirestoreSyncService(this);
            texto += "\n" + getString(nuvem.disponivel() ? R.string.nuvem_conectada : R.string.nuvem_desligada);
        }
        ((TextView) findViewById(R.id.txtPerfilAtual)).setText(texto);

        // Itens exclusivos do Administrador
        findViewById(R.id.cardUsuarios).setVisibility(admin ? View.VISIBLE : View.GONE);
        findViewById(R.id.btnSincronizar).setVisibility(admin ? View.VISIBLE : View.GONE);

        findViewById(R.id.cardIdosos).setOnClickListener(v ->
                startActivity(new Intent(this, IdosoListActivity.class)));

        findViewById(R.id.cardExercicios).setOnClickListener(v -> {
            Intent intent = new Intent(this, ExercicioListActivity.class);
            intent.putExtra(LoginActivity.CHAVE_PERFIL, perfil);
            startActivity(intent);
        });

        findViewById(R.id.cardSaude).setOnClickListener(v ->
                startActivity(new Intent(this, SaudeListActivity.class)));

        findViewById(R.id.cardContato).setOnClickListener(v ->
                startActivity(new Intent(this, ContatoActivity.class)));

        findViewById(R.id.cardUsuarios).setOnClickListener(v ->
                startActivity(new Intent(this, UsuariosActivity.class)));

        findViewById(R.id.cardNotificacoes).setOnClickListener(v ->
                startActivity(new Intent(this, NotificacaoActivity.class)));

        findViewById(R.id.btnSincronizar).setOnClickListener(v -> enviarParaNuvem());

        findViewById(R.id.btnSair).setOnClickListener(v -> {
            Sessao.sair(this);
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        // Mensagem de boas-vindas vinda do login ("Você entrou como ...")
        String boasVindas = getIntent().getStringExtra(EXTRA_MENSAGEM);
        if (boasVindas != null) {
            findViewById(R.id.raiz).post(() -> mostrarMensagem(boasVindas));
        }
    }

    /** Envia todos os idosos e exercícios para o Firestore (se o google-services.json estiver configurado). */
    private void enviarParaNuvem() {
        FirestoreSyncService nuvem = new FirestoreSyncService(this);
        if (!nuvem.disponivel()) {
            mostrarMensagem("Nuvem não configurada (falta o google-services.json).");
            return;
        }
        for (Idoso idoso : new IdosoRepository(this).listarTodos()) {
            nuvem.syncIdoso(idoso);
        }
        for (Exercicio exercicio : new ExercicioRepository(this).listarTodos()) {
            nuvem.syncExercicio(exercicio);
        }
        mostrarMensagem("Dados enviados para a nuvem.");
    }
}
