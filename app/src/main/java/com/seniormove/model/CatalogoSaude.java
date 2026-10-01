package com.seniormove.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CatalogoSaude {

    public static final String[] RESTRICOES = {"Joelho", "Coluna", "Ombro", "Coração", "Equilíbrio", "Impacto"};

    private static final Map<String, List<String>> DOENCAS_E_RESTRICOES = new LinkedHashMap<>();

    static {
        DOENCAS_E_RESTRICOES.put("Artrite", Arrays.asList("Joelho", "Ombro"));
        DOENCAS_E_RESTRICOES.put("Artrose", Arrays.asList("Joelho", "Coluna"));
        DOENCAS_E_RESTRICOES.put("Osteoporose", Arrays.asList("Coluna", "Impacto"));
        DOENCAS_E_RESTRICOES.put("Hipertensão", Arrays.asList("Coração"));
        DOENCAS_E_RESTRICOES.put("Problema cardíaco", Arrays.asList("Coração", "Impacto"));
        DOENCAS_E_RESTRICOES.put("Labirintite", Arrays.asList("Equilíbrio"));
    }

    private CatalogoSaude() { }

    public static List<String> doencas() {
        return new ArrayList<>(DOENCAS_E_RESTRICOES.keySet());
    }

    public static List<String> restricoesDaDoenca(String doenca) {
        List<String> restricoes = DOENCAS_E_RESTRICOES.get(doenca);
        return restricoes == null ? new ArrayList<String>() : restricoes;
    }

    public static List<String> paraLista(String texto) {
        List<String> lista = new ArrayList<>();
        if (texto == null) return lista;
        for (String parte : texto.split(",")) {
            String item = parte.trim();
            if (!item.isEmpty()) lista.add(item);
        }
        return lista;
    }

    public static String paraTexto(Collection<String> itens) {
        StringBuilder sb = new StringBuilder();
        for (String item : itens) {
            if (sb.length() > 0) sb.append(",");
            sb.append(item);
        }
        return sb.toString();
    }
    public static Set<String> restricoesEfetivas(Idoso idoso) {
        Set<String> todas = new LinkedHashSet<>(paraLista(idoso.getRestricoes()));
        for (String doenca : paraLista(idoso.getDoencas())) {
            todas.addAll(restricoesDaDoenca(doenca));
        }
        return todas;
    }
    public static boolean exercicioCompativel(Exercicio exercicio, Set<String> restricoesDoIdoso) {
        for (String restricao : paraLista(exercicio.getRestricoesIncompativeis())) {
            if (restricoesDoIdoso.contains(restricao)) return false;
        }
        return true;
    }
}
