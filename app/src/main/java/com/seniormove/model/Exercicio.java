package com.seniormove.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "exercicio")
public class Exercicio {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nome;
    private String descricao;
    private int duracaoMinutos;
    private String categoria;

    private String restricoesIncompativeis;

    public Exercicio() {
        this.restricoesIncompativeis = "";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getRestricoesIncompativeis() { return restricoesIncompativeis; }
    public void setRestricoesIncompativeis(String r) { this.restricoesIncompativeis = r; }

    @Override
    public String toString() { return nome + " (" + categoria + " - " + duracaoMinutos + " min)"; }
}
