package com.seniormove.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "idoso")
public class Idoso {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nome;
    private int idade;
    private String telefone;
    private boolean ativo;

    private String doencas;
    private String restricoes;

    public Idoso() {
        this.ativo = true;
        this.doencas = "";
        this.restricoes = "";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    public String getDoencas() { return doencas; }
    public void setDoencas(String doencas) { this.doencas = doencas; }
    public String getRestricoes() { return restricoes; }
    public void setRestricoes(String restricoes) { this.restricoes = restricoes; }

    @Override
    public String toString() { return "Idoso{id=" + id + ", nome='" + nome + "', idade=" + idade + "}"; }
}
