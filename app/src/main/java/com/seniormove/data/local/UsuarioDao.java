package com.seniormove.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.seniormove.model.Usuario;

import java.util.List;

@Dao
public interface UsuarioDao {

    @Insert
    long inserir(Usuario usuario);

    @Update
    void atualizar(Usuario usuario);

    @Query("SELECT * FROM usuario WHERE login = :login LIMIT 1")
    Usuario buscarPorLogin(String login);

    @Query("SELECT * FROM usuario ORDER BY login")
    List<Usuario> listarTodos();

    @Query("SELECT COUNT(*) FROM usuario WHERE perfil = :perfil")
    int contarPorPerfil(String perfil);
}
