package com.seniormove.model;

public class Restricao {
    private int id;
    private String descricao;
    private String nivel;

    public Restricao() {}

    public Restricao(int id, String descricao, String nivel) {
        this.id = id;
        this.descricao = descricao;
        this.nivel = nivel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    @Override
    public String toString() { return "[" + nivel + "] " + descricao; }
}
