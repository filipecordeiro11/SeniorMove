package com.seniormove.model;

/**
 * Regra de negócio: o SeniorMove só cadastra idosos (60 anos ou mais, como no Estatuto da Pessoa Idosa)
 * e com uma idade possível (até 130 anos).
 */
public final class IdadeValidador {

    public static final int IDADE_MINIMA = 60;
    public static final int IDADE_MAXIMA = 130;

    private IdadeValidador() { }

    public static boolean idadeValida(int idade) {
        return idade >= IDADE_MINIMA && idade <= IDADE_MAXIMA;
    }

    /** Devolve null se a idade é válida; senão, a mensagem para mostrar ao usuário. */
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
