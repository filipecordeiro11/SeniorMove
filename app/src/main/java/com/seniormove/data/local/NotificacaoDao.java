package com.seniormove.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.seniormove.model.Notificacao;

import java.util.List;

@Dao
public interface NotificacaoDao {

    @Insert
    long inserir(Notificacao notificacao);

    @Update
    void atualizar(Notificacao notificacao);

    @Query("SELECT * FROM notificacao ORDER BY dataHora DESC")
    List<Notificacao> listarTodas();

    @Query("SELECT * FROM notificacao WHERE id = :id LIMIT 1")
    Notificacao buscarPorId(int id);

    @Query("SELECT * FROM notificacao WHERE idosoId = :idosoId ORDER BY dataHora DESC")
    List<Notificacao> listarPorIdoso(int idosoId);
}
