package com.seniormove.model;
public class Disponibilidade {
    private int id;
    private String diaSemana;
    private String horarioInicio;
    private String horarioFim;

    public Disponibilidade() {}

    public Disponibilidade(int id, String diaSemana, String horarioInicio, String horarioFim) {
        this.id = id;
        this.diaSemana = diaSemana;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
    }

    public boolean contemHorario(String horario) {
        return horario.compareTo(horarioInicio) >= 0 && horario.compareTo(horarioFim) <= 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String diaSemana) { this.diaSemana = diaSemana; }
    public String getHorarioInicio() { return horarioInicio; }
    public void setHorarioInicio(String horarioInicio) { this.horarioInicio = horarioInicio; }
    public String getHorarioFim() { return horarioFim; }
    public void setHorarioFim(String horarioFim) { this.horarioFim = horarioFim; }

    @Override
    public String toString() { return diaSemana + ": " + horarioInicio + " - " + horarioFim; }
}
