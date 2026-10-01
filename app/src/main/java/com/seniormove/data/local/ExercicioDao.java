package com.seniormove.data.local;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.seniormove.model.Exercicio;

import java.util.List;
@Dao
public interface ExercicioDao {

    @Insert
    long inserir(Exercicio exercicio);

    @Update
    void atualizar(Exercicio exercicio);

    @Delete
    void excluir(Exercicio exercicio);

    @Query("SELECT * FROM exercicio ORDER BY nome")
    List<Exercicio> listarTodos();

    @Query("SELECT * FROM exercicio WHERE id = :id")
    Exercicio buscarPorId(int id);
}
