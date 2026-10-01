package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.IdosoDao;
import com.seniormove.model.Idoso;

import java.util.List;
public class IdosoRepository {

    private final IdosoDao dao;

    public IdosoRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).idosoDao();
    }

    public List<Idoso> listarTodos() {
        return dao.listarTodos();
    }

    public Idoso buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public void salvar(Idoso idoso) {
        if (idoso.getId() == 0) {
            long novoId = dao.inserir(idoso);
            idoso.setId((int) novoId);
        } else {
            dao.atualizar(idoso);
        }
        tentarSincronizarRemoto(idoso);
    }

    public void excluir(Idoso idoso) {
        dao.excluir(idoso);
    }

    public void atualizarAtivo(int id, boolean ativo) {
        dao.atualizarAtivo(id, ativo);
    }

    private void tentarSincronizarRemoto(Idoso idoso) {
    }
}
