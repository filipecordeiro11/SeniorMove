package com.seniormove.model;

import java.util.ArrayList;
public class Doenca {
    private int id;
    private String nome;
    private String descricao;
    private ArrayList<Restricao> restricoes;

    public Doenca() { this.restricoes = new ArrayList<>(); }

    public Doenca(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.restricoes = new ArrayList<>();
    }

    public void adicionarRestricao(Restricao r) {
        if (r != null) restricoes.add(r);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public ArrayList<Restricao> getRestricoes() { return restricoes; }
    public void setRestricoes(ArrayList<Restricao> restricoes) { this.restricoes = restricoes; }

    @Override
    public String toString() { return "Doenca{id=" + id + ", nome='" + nome + "'}"; }
}
