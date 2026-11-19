package com.seniormove.model;
public final class IdadeValidador {

    public static final int IDADE_MINIMA = 60;
    public static final int IDADE_MAXIMA = 130;

    private IdadeValidador() { }

    public static boolean idadeValida(int idade) {
        return idade >= IDADE_MINIMA && idade <= IDADE_MAXIMA;
    }
    public static String validar(int idade) {
        if (idade < IDADE_MINIMA) {
            return "O SeniorMove é para idosos: informe uma idade a partir de " + IDADE_MINIMA + " anos.";
        }
        if (idade > IDADE_MAXIMA) {
            return "Idade inválida: informe no máximo " + IDADE_MAXIMA + " anos.";
        }
        return null;
    }
}
