package com.seniormove.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notificacao")
public class Notificacao {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int idosoId;
    private String idosoNome;
    private int exercicioId;
    private String exercicioNome;
    private String dataHora;
    private boolean confirmada;

    public Notificacao() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdosoId() { return idosoId; }
    public void setIdosoId(int idosoId) { this.idosoId = idosoId; }
    public String getIdosoNome() { return idosoNome; }
    public void setIdosoNome(String idosoNome) { this.idosoNome = idosoNome; }
    public int getExercicioId() { return exercicioId; }
    public void setExercicioId(int exercicioId) { this.exercicioId = exercicioId; }
    public String getExercicioNome() { return exercicioNome; }
    public void setExercicioNome(String exercicioNome) { this.exercicioNome = exercicioNome; }
    public String getDataHora() { return dataHora; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }
    public boolean isConfirmada() { return confirmada; }
    public void setConfirmada(boolean confirmada) { this.confirmada = confirmada; }

    public String formatarMensagem() {
        return "Hora do exercício, " + idosoNome + "!\n"
            + "Exercício: " + exercicioNome + "\n"
            + "Enviado em: " + dataHora;
    }
}
