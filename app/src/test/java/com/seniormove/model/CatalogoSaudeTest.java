package com.seniormove.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Testes unitários (JUnit 4) da regra de negócio de saúde do SeniorMove:
 * decidir se um exercício é compatível com as doenças e restrições de um idoso.
 * Rodam na JVM, sem emulador, e não dependem de Activity nem de banco de dados.
 */
public class CatalogoSaudeTest {

    // ---------- métodos auxiliares para montar os objetos dos testes ----------

    private Idoso idosoComDoencasERestricoes(String doencas, String restricoes) {
        Idoso idoso = new Idoso();
        idoso.setDoencas(doencas);
        idoso.setRestricoes(restricoes);
        return idoso;
    }

    private Exercicio exercicioIncompativelCom(String restricoes) {
        Exercicio exercicio = new Exercicio();
        exercicio.setRestricoesIncompativeis(restricoes);
        return exercicio;
    }

    // ---------- caminho feliz: entradas válidas e comportamento esperado ----------

    @Test
    public void doencaArtrite_deveTrazerRestricoesJoelhoEOmbro() {
        List<String> restricoes = CatalogoSaude.restricoesDaDoenca("Artrite");

        assertEquals(Arrays.asList("Joelho", "Ombro"), restricoes);
    }

    @Test
    public void idosoComArtriteEExercicioIncompativelComJoelho_naoDeveSerCompativel() {
        Idoso idoso = idosoComDoencasERestricoes("Artrite", null);
        Exercicio agachamento = exercicioIncompativelCom("Joelho");

        Set<String> restricoesDoIdoso = CatalogoSaude.restricoesEfetivas(idoso);

        assertFalse(CatalogoSaude.exercicioCompativel(agachamento, restricoesDoIdoso));
    }

    @Test
    public void exercicioSemRestricoesIncompativeis_deveSerCompativel() {
        Idoso idoso = idosoComDoencasERestricoes("Artrite", "Coluna");
        Exercicio caminhadaLeve = exercicioIncompativelCom("");

        Set<String> restricoesDoIdoso = CatalogoSaude.restricoesEfetivas(idoso);

        assertTrue(CatalogoSaude.exercicioCompativel(caminhadaLeve, restricoesDoIdoso));
    }

    @Test
    public void restricaoMarcadaDiretamenteEIgualAUmaDaDoenca_naoDeveDuplicar() {
        Idoso idoso = idosoComDoencasERestricoes("Artrite", "Joelho");

        Set<String> restricoes = CatalogoSaude.restricoesEfetivas(idoso);

        assertEquals(2, restricoes.size());
        assertTrue(restricoes.contains("Joelho"));
        assertTrue(restricoes.contains("Ombro"));
    }

    // ---------- casos de borda: nulos, vazios, desconhecidos e limites ----------

    @Test
    public void textoNulo_paraListaDeveRetornarListaVazia() {
        assertEquals(Collections.emptyList(), CatalogoSaude.paraLista(null));
    }

    @Test
    public void textoComVirgulasEEspacosSoltos_paraListaDeveIgnorarItensVazios() {
        List<String> lista = CatalogoSaude.paraLista("Joelho, ,Ombro,,");

        assertEquals(Arrays.asList("Joelho", "Ombro"), lista);
    }

    @Test
    public void doencaDesconhecida_naoDeveTrazerRestricoes() {
        assertTrue(CatalogoSaude.restricoesDaDoenca("Gripe").isEmpty());
    }

    @Test
    public void doencaNula_naoDeveTrazerRestricoes() {
        assertTrue(CatalogoSaude.restricoesDaDoenca(null).isEmpty());
    }

    @Test
    public void idosoSemDoencasNemRestricoes_naoDeveTerRestricoes() {
        Idoso idosoSemDados = new Idoso();

        assertTrue(CatalogoSaude.restricoesEfetivas(idosoSemDados).isEmpty());
    }

    @Test
    public void exercicioIncompativelComRestricaoQueOIdosoNaoTem_deveSerCompativel() {
        Idoso idoso = idosoComDoencasERestricoes("Hipertensão", null); // traz só "Coração"
        Exercicio agachamento = exercicioIncompativelCom("Joelho");

        Set<String> restricoesDoIdoso = CatalogoSaude.restricoesEfetivas(idoso);

        assertTrue(CatalogoSaude.exercicioCompativel(agachamento, restricoesDoIdoso));
    }

    @Test
    public void exercicioComRestricoesIncompativeisNulas_deveSerCompativel() {
        Idoso idoso = idosoComDoencasERestricoes("Osteoporose", null);
        Exercicio semDados = exercicioIncompativelCom(null);

        Set<String> restricoesDoIdoso = CatalogoSaude.restricoesEfetivas(idoso);

        assertTrue(CatalogoSaude.exercicioCompativel(semDados, restricoesDoIdoso));
    }

    @Test
    public void listaVazia_paraTextoDeveRetornarTextoVazio() {
        assertEquals("", CatalogoSaude.paraTexto(Collections.<String>emptyList()));
    }
}
