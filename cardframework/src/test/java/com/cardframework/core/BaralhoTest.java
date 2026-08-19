package com.cardframework.core;

import com.cardframework.core.excecoes.BaralhoVazioException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BaralhoTest {

    @Test
    void baralhoNovoComecaVazio() {
        Baralho baralho = new Baralho();
        assertTrue(baralho.estaVazio());
        assertEquals(0, baralho.quantidadeCartas());
    }

    @Test
    void adicionarCartaAumentaQuantidade() {
        Baralho baralho = new Baralho();
        baralho.adicionarCarta(new CartaFalsa("Carta 1"));
        baralho.adicionarCarta(new CartaFalsa("Carta 2"));

        assertEquals(2, baralho.quantidadeCartas());
        assertFalse(baralho.estaVazio());
    }

    @Test
    void puxarCartaRemoveDoTopoEDiminuiQuantidade() throws BaralhoVazioException {
        Carta carta1 = new CartaFalsa("Carta 1");
        Carta carta2 = new CartaFalsa("Carta 2");
        Baralho baralho = new Baralho();
        baralho.adicionarCarta(carta1);
        baralho.adicionarCarta(carta2);

        Carta puxada = baralho.puxarCarta();

        assertEquals(carta2, puxada);
        assertEquals(1, baralho.quantidadeCartas());
    }

    @Test
    void puxarCartaDeBaralhoVazioLancaExcecao() {
        Baralho baralho = new Baralho();

        assertThrows(BaralhoVazioException.class, baralho::puxarCarta);
    }

    @Test
    void embaralharNaoAlteraQuantidadeDeCartas() {
        Baralho baralho = new Baralho();
        for (int i = 0; i < 10; i++) {
            baralho.adicionarCarta(new CartaFalsa("Carta " + i));
        }

        baralho.embaralhar();

        assertEquals(10, baralho.quantidadeCartas());
    }
}
