package com.seniormove.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Testes unitários (JUnit 4) da regra de idade do cadastro de idosos. */
public class IdadeValidadorTest {

    // ---------- caminho feliz ----------

    @Test
    public void idadeDe75Anos_deveSerValida() {
        assertTrue(IdadeValidador.idadeValida(75));
        assertNull(IdadeValidador.validar(75));
    }

    // ---------- casos de borda: limites e valores inválidos ----------

    @Test
    public void idadeExatamente60_deveSerValida() {
        assertTrue(IdadeValidador.idadeValida(60));
    }

    @Test
    public void idade59_naoDeveSerValida() {
        assertFalse(IdadeValidador.idadeValida(59));
    }

    @Test
    public void idadeDe20Anos_deveMostrarMensagemParaInformarIdadeDeIdoso() {
        assertEquals("O SeniorMove é para idosos: informe uma idade a partir de 60 anos.",
                IdadeValidador.validar(20));
    }

    @Test
    public void idadeExatamente130_deveSerValida() {
        assertTrue(IdadeValidador.idadeValida(130));
    }

    @Test
    public void idade131_deveMostrarMensagemDeIdadeInvalida() {
        assertFalse(IdadeValidador.idadeValida(131));
        assertEquals("Idade inválida: informe no máximo 130 anos.", IdadeValidador.validar(131));
    }

    @Test
    public void idadeZeroOuNegativa_naoDeveSerValida() {
        assertFalse(IdadeValidador.idadeValida(0));
        assertFalse(IdadeValidador.idadeValida(-5));
    }
}
