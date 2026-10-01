package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.NotificacaoDao;
import com.seniormove.model.Notificacao;

import java.util.List;

public class NotificacaoRepository {

    private final NotificacaoDao dao;

    public NotificacaoRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).notificacaoDao();
    }

    public List<Notificacao> listarTodas() {
        return dao.listarTodas();
    }
    public int inserir(Notificacao notificacao) {
        int novoId = (int) dao.inserir(notificacao);
        notificacao.setId(novoId);
        return novoId;
    }

    public Notificacao buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public void atualizar(Notificacao notificacao) {
        dao.atualizar(notificacao);
    }
}
