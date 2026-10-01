package com.seniormove.ui.menu;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import com.seniormove.R;
import com.seniormove.ui.BaseActivity;
import com.seniormove.ui.exercicio.ExercicioListActivity;
import com.seniormove.ui.idoso.IdosoListActivity;
import com.seniormove.ui.contato.ContatoActivity;
import com.seniormove.ui.login.LoginActivity;
import com.seniormove.ui.notificacao.NotificacaoActivity;
import com.seniormove.ui.saude.SaudeListActivity;

public class MenuActivity extends BaseActivity {

    private String perfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        configurarToolbar(getString(R.string.app_name), false);

        SharedPreferences prefs = getSharedPreferences(LoginActivity.PREFS_NAME, Context.MODE_PRIVATE);
        perfil = prefs.getString(LoginActivity.CHAVE_PERFIL, LoginActivity.PERFIL_CUIDADOR);

        String nomePerfil = LoginActivity.PERFIL_ADMIN.equals(perfil)
                ? getString(R.string.perfil_nome_administrador)
                : getString(R.string.perfil_nome_cuidador);
        TextView txtPerfil = findViewById(R.id.txtPerfilAtual);
        txtPerfil.setText(getString(R.string.menu_perfil, nomePerfil));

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

        findViewById(R.id.cardNotificacoes).setOnClickListener(v ->
                startActivity(new Intent(this, NotificacaoActivity.class)));

        findViewById(R.id.btnSair).setOnClickListener(v -> {
            prefs.edit().remove(LoginActivity.CHAVE_PERFIL).apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
