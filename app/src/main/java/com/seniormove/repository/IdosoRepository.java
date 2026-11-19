package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.IdosoDao;
import com.seniormove.data.remote.FirestoreSyncService;
import com.seniormove.data.remote.RemoteSyncService;
import com.seniormove.model.Idoso;

import java.util.List;

public class IdosoRepository {

    private final IdosoDao dao;
    private final RemoteSyncService nuvem;

    public IdosoRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).idosoDao();
        this.nuvem = new FirestoreSyncService(context);
    }

    public List<Idoso> listarTodos() {
        return dao.listarTodos();
    }

    public Idoso buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    /** Salva no banco local e depois envia uma cópia para a nuvem. */
    public void salvar(Idoso idoso) {
        if (idoso.getId() == 0) {
            long novoId = dao.inserir(idoso);
            idoso.setId((int) novoId);
        } else {
            dao.atualizar(idoso);
        }
        nuvem.syncIdoso(idoso);
    }

    public void excluir(Idoso idoso) {
        dao.excluir(idoso);
        nuvem.removerIdoso(idoso.getId());
    }

    public void atualizarAtivo(int id, boolean ativo) {
        dao.atualizarAtivo(id, ativo);
        Idoso idoso = dao.buscarPorId(id);
        if (idoso != null) {
            nuvem.syncIdoso(idoso);
        }
    }
}
