package com.seniormove.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** Usuário que faz login no app (perfil: CUIDADOR ou ADMINISTRADOR). */
@Entity(tableName = "usuario")
public class Usuario {

    public static final String PERFIL_CUIDADOR = "CUIDADOR";
    public static final String PERFIL_ADMIN = "ADMINISTRADOR";

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String login;
    private String senhaHash;
    private String perfil;
    private String perguntaSeguranca;
    private String respostaHash;

    public Usuario() { }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
    public String getPerguntaSeguranca() { return perguntaSeguranca; }
    public void setPerguntaSeguranca(String perguntaSeguranca) { this.perguntaSeguranca = perguntaSeguranca; }
    public String getRespostaHash() { return respostaHash; }
    public void setRespostaHash(String respostaHash) { this.respostaHash = respostaHash; }
}
