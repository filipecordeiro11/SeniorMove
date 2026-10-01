package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.ExercicioDao;
import com.seniormove.model.Exercicio;

import java.util.List;

public class ExercicioRepository {

    private final ExercicioDao dao;

    public ExercicioRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).exercicioDao();
    }

    public List<Exercicio> listarTodos() {
        return dao.listarTodos();
    }

    public void salvar(Exercicio exercicio) {
        if (exercicio.getId() == 0) {
            long novoId = dao.inserir(exercicio);
            exercicio.setId((int) novoId);
        } else {
            dao.atualizar(exercicio);
        }
    }

    public void excluir(Exercicio exercicio) {
        dao.excluir(exercicio);
    }
}
