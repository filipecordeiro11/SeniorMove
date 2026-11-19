package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.ExercicioDao;
import com.seniormove.data.remote.FirestoreSyncService;
import com.seniormove.data.remote.RemoteSyncService;
import com.seniormove.model.Exercicio;

import java.util.List;

public class ExercicioRepository {

    private final ExercicioDao dao;
    private final RemoteSyncService nuvem;

    public ExercicioRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).exercicioDao();
        this.nuvem = new FirestoreSyncService(context);
    }

    public List<Exercicio> listarTodos() {
        return dao.listarTodos();
    }

    /** Salva no banco local e depois envia uma cópia para a nuvem. */
    public void salvar(Exercicio exercicio) {
        if (exercicio.getId() == 0) {
            long novoId = dao.inserir(exercicio);
            exercicio.setId((int) novoId);
        } else {
            dao.atualizar(exercicio);
        }
        nuvem.syncExercicio(exercicio);
    }

    public void excluir(Exercicio exercicio) {
        dao.excluir(exercicio);
        nuvem.removerExercicio(exercicio.getId());
    }
}
