package com.seniormove.repository;

import android.content.Context;

import com.seniormove.data.local.AppDatabase;
import com.seniormove.data.local.UsuarioDao;
import com.seniormove.model.Usuario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;

public class UsuarioRepository {

    private static final String PERGUNTA_TESTE = "Qual é o nome do aplicativo?";
    private static final String RESPOSTA_TESTE = "seniormove";

    private final UsuarioDao dao;

    public UsuarioRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).usuarioDao();
    }

    /** Cria a conta. Devolve false se o nome de usuário já existe. */
    public boolean criarConta(String login, String senha, String perfil, String pergunta, String resposta) {
        login = normalizar(login);
        if (dao.buscarPorLogin(login) != null) {
            return false;
        }
        Usuario usuario = new Usuario();
        usuario.setLogin(login);
        usuario.setSenhaHash(hash(login, senha));
        usuario.setPerfil(perfil);
        usuario.setPerguntaSeguranca(pergunta);
        usuario.setRespostaHash(hashResposta(login, resposta));
        dao.inserir(usuario);
        return true;
    }

    /** Contas de demonstração: cria só se ainda não existir (e completa a pergunta se faltar). */
    public void criarSeNaoExistir(String login, String senha, String perfil) {
        if (!criarConta(login, senha, perfil, PERGUNTA_TESTE, RESPOSTA_TESTE)) {
            Usuario existente = dao.buscarPorLogin(normalizar(login));
            if (existente != null && existente.getPerguntaSeguranca() == null) {
                existente.setPerguntaSeguranca(PERGUNTA_TESTE);
                existente.setRespostaHash(hashResposta(existente.getLogin(), RESPOSTA_TESTE));
                dao.atualizar(existente);
            }
        }
    }

    /** Devolve o usuário se login e senha conferem; senão, null. */
    public Usuario autenticar(String login, String senha) {
        Usuario usuario = dao.buscarPorLogin(normalizar(login));
        if (usuario != null && hash(usuario.getLogin(), senha).equals(usuario.getSenhaHash())) {
            return usuario;
        }
        return null;
    }

    public Usuario buscarPorLogin(String login) {
        return dao.buscarPorLogin(normalizar(login));
    }

    public List<Usuario> listarTodos() {
        return dao.listarTodos();
    }

    /** Confere a resposta da pergunta de segurança (sem diferenciar maiúsculas). */
    public boolean respostaCorreta(Usuario usuario, String resposta) {
        return usuario.getRespostaHash() != null
                && hashResposta(usuario.getLogin(), resposta).equals(usuario.getRespostaHash());
    }

    public void redefinirSenha(Usuario usuario, String novaSenha) {
        usuario.setSenhaHash(hash(usuario.getLogin(), novaSenha));
        dao.atualizar(usuario);
    }

    /** Troca o perfil. Devolve false se isso deixaria o sistema sem nenhum Administrador. */
    public boolean alterarPerfil(Usuario usuario, String novoPerfil) {
        boolean deixaDeSerAdmin = Usuario.PERFIL_ADMIN.equals(usuario.getPerfil())
                && !Usuario.PERFIL_ADMIN.equals(novoPerfil);
        if (deixaDeSerAdmin && dao.contarPorPerfil(Usuario.PERFIL_ADMIN) <= 1) {
            return false;
        }
        usuario.setPerfil(novoPerfil);
        dao.atualizar(usuario);
        return true;
    }

    /** O login vale sem diferenciar maiúsculas e sem espaços nas pontas. */
    private static String normalizar(String login) {
        return login.trim().toLowerCase(Locale.ROOT);
    }

    private static String hashResposta(String login, String resposta) {
        return hash(login, "resposta:" + resposta.trim().toLowerCase(Locale.ROOT));
    }

    /** A senha nunca é guardada pura: salva-se o SHA-256 de "login:senha". */
    private static String hash(String login, String senha) {
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            byte[] bytes = sha.digest((login + ":" + senha).getBytes(StandardCharsets.UTF_8));
            StringBuilder texto = new StringBuilder();
            for (byte b : bytes) {
                texto.append(String.format("%02x", b));
            }
            return texto.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
