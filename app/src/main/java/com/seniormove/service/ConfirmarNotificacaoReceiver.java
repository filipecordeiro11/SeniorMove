package com.seniormove.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationManagerCompat;

import com.seniormove.model.Notificacao;
import com.seniormove.repository.NotificacaoRepository;

public class ConfirmarNotificacaoReceiver extends BroadcastReceiver {

    public static final String ACAO_CONFIRMAR = "com.seniormove.ACAO_CONFIRMAR_EXERCICIO";
    public static final String ACAO_ATUALIZAR = "com.seniormove.ACAO_NOTIFICACOES_ATUALIZADAS";
    public static final String EXTRA_NOTIFICACAO_ID = "notificacao_id";

    @Override
    public void onReceive(Context context, Intent intent) {
        // Validação da ação recebida para processamento da notificação
        if (!ACAO_CONFIRMAR.equals(intent.getAction())) return;

        int id = intent.getIntExtra(EXTRA_NOTIFICACAO_ID, 0);
        if (id == 0) return;

        NotificacaoRepository repository = new NotificacaoRepository(context);
        Notificacao notificacao = repository.buscarPorId(id);
        if (notificacao != null && !notificacao.isConfirmada()) {
            notificacao.setConfirmada(true);
            repository.atualizar(notificacao);
        }

        NotificationManagerCompat.from(context).cancel(id);
        context.sendBroadcast(new Intent(ACAO_ATUALIZAR).setPackage(context.getPackageName()));
    }
}
