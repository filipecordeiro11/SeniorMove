package com.seniormove.data.local;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.seniormove.model.Idoso;

import java.util.List;
@Dao
public interface IdosoDao {

    @Insert
    long inserir(Idoso idoso);

    @Update
    void atualizar(Idoso idoso);

    @Delete
    void excluir(Idoso idoso);

    @Query("SELECT * FROM idoso ORDER BY nome")
    List<Idoso> listarTodos();

    @Query("SELECT * FROM idoso WHERE id = :id")
    Idoso buscarPorId(int id);

    @Query("UPDATE idoso SET ativo = :ativo WHERE id = :id")
    void atualizarAtivo(int id, boolean ativo);
}
