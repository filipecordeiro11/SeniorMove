package com.seniormove.ui.notificacao;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.seniormove.R;
import com.seniormove.model.CatalogoSaude;
import com.seniormove.model.Exercicio;
import com.seniormove.model.Idoso;
import com.seniormove.model.Notificacao;
import com.seniormove.repository.ExercicioRepository;
import com.seniormove.repository.IdosoRepository;
import com.seniormove.repository.NotificacaoRepository;
import com.seniormove.service.ConfirmarNotificacaoReceiver;
import com.seniormove.service.NotificationHelper;
import com.seniormove.ui.BaseActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class NotificacaoActivity extends BaseActivity {

    private NotificacaoRepository notificacaoRepository;
    private IdosoRepository idosoRepository;
    private ExercicioRepository exercicioRepository;
    private RecyclerView recyclerView;
    private TextView txtPendentes, txtConfirmadas, txtAdesao;
    private final BroadcastReceiver receptorAtualizacao = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            carregarHistorico();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificacao);
        configurarToolbar(getString(R.string.notificacoes_titulo), true);
        configurarEstadoVazio(R.drawable.ic_notificacoes,
                getString(R.string.notificacoes_vazio_titulo),
                getString(R.string.notificacoes_vazio_dica));

        notificacaoRepository = new NotificacaoRepository(this);
        idosoRepository = new IdosoRepository(this);
        exercicioRepository = new ExercicioRepository(this);

        recyclerView = findViewById(R.id.recyclerNotificacoes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        txtPendentes = findViewById(R.id.txtResumoPendentes);
        txtConfirmadas = findViewById(R.id.txtResumoConfirmadas);
        txtAdesao = findViewById(R.id.txtResumoAdesao);

        NotificationHelper.criarCanal(this);
        pedirPermissaoDeNotificacao();

        findViewById(R.id.btnDisparar).setOnClickListener(v -> dispararNotificacaoDeExemplo());
    }
    private void pedirPermissaoDeNotificacao() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, 100);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        ContextCompat.registerReceiver(this, receptorAtualizacao,
                new IntentFilter(ConfirmarNotificacaoReceiver.ACAO_ATUALIZAR),
                ContextCompat.RECEIVER_NOT_EXPORTED);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(receptorAtualizacao);
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarHistorico();
    }

    private void carregarHistorico() {
        List<Notificacao> lista = notificacaoRepository.listarTodas();
        recyclerView.setAdapter(new NotificacaoAdapter(lista, this::confirmar));
        atualizarResumo(lista);
        atualizarEstadoVazio(lista.isEmpty(), recyclerView);
    }

    private void confirmar(Notificacao n) {
        if (n.isConfirmada()) return;
        n.setConfirmada(true);
        notificacaoRepository.atualizar(n);
        NotificationManagerCompat.from(this).cancel(n.getId());
        mostrarMensagem("Exercício confirmado!");
        carregarHistorico();
    }

    /** Painel de resumo: pendentes, confirmadas e percentual de adesão. */
    private void atualizarResumo(List<Notificacao> lista) {
        int confirmadas = 0;
        for (Notificacao n : lista) {
            if (n.isConfirmada()) confirmadas++;
        }
        int total = lista.size();
        int pendentes = total - confirmadas;
        int adesao = total == 0 ? 0 : Math.round(100f * confirmadas / total);

        txtPendentes.setText(String.valueOf(pendentes));
        txtConfirmadas.setText(String.valueOf(confirmadas));
        txtAdesao.setText(String.format(Locale.getDefault(), "%d%%", adesao));
    }

    /** Equivalente ao NotificacaoService.gerarNotificacao() do projeto original, agora dentro do Android. */
    private void dispararNotificacaoDeExemplo() {
        List<Idoso> idosos = idosoRepository.listarTodos();
        List<Exercicio> exercicios = exercicioRepository.listarTodos();

        if (idosos.isEmpty() || exercicios.isEmpty()) {
            mostrarMensagem("Cadastre pelo menos 1 idoso e 1 exercício primeiro.");
            return;
        }

        Idoso idoso = null;
        for (Idoso i : idosos) {
            if (i.isAtivo()) { idoso = i; break; }
        }
        if (idoso == null) {
            mostrarMensagem("Nenhum idoso ativo cadastrado.");
            return;
        }
        Set<String> restricoes = CatalogoSaude.restricoesEfetivas(idoso);
        Exercicio exercicio = null;
        for (Exercicio e : exercicios) {
            if (CatalogoSaude.exercicioCompativel(e, restricoes)) { exercicio = e; break; }
        }
        if (exercicio == null) {
            mostrarMensagem("Nenhum exercício é compatível com as restrições de " + idoso.getNome() + ".");
            return;
        }

        String agora = new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(new Date());

        Notificacao notificacao = new Notificacao();
        notificacao.setIdosoId(idoso.getId());
        notificacao.setIdosoNome(idoso.getNome());
        notificacao.setExercicioId(exercicio.getId());
        notificacao.setExercicioNome(exercicio.getNome());
        notificacao.setDataHora(agora);
        notificacao.setConfirmada(false);
        int idGerado = notificacaoRepository.inserir(notificacao);

        String mensagem = "Exercício: " + exercicio.getNome() + " (" + exercicio.getDuracaoMinutos() + " min)";
        NotificationHelper.enviar(this, idGerado, "Hora do exercício, " + idoso.getNome() + "!", mensagem, idoso.getFotoPath());

        mostrarMensagem("Notificação enviada para " + idoso.getNome() + ".");
        carregarHistorico();
    }
}
