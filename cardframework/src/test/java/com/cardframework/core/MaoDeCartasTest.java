package com.cardframework.core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MaoDeCartasTest {

    @Test
    void maoNovaComecaVazia() {
        MaoDeCartas mao = new MaoDeCartas();
        assertTrue(mao.estaVazia());
        assertEquals(0, mao.quantidadeCartas());
    }

    @Test
    void adicionarCartaAumentaQuantidade() {
        MaoDeCartas mao = new MaoDeCartas();
        mao.adicionarCarta(new CartaFalsa("Carta 1"));

        assertEquals(1, mao.quantidadeCartas());
        assertFalse(mao.estaVazia());
    }

    @Test
    void removerCartaExistenteRetornaTrueEDiminuiQuantidade() {
        Carta carta = new CartaFalsa("Carta 1");
        MaoDeCartas mao = new MaoDeCartas();
        mao.adicionarCarta(carta);

        boolean removida = mao.removerCarta(carta);

        assertTrue(removida);
        assertTrue(mao.estaVazia());
    }

    @Test
    void removerCartaInexistenteRetornaFalse() {
        MaoDeCartas mao = new MaoDeCartas();
        boolean removida = mao.removerCarta(new CartaFalsa("Carta fantasma"));

        assertFalse(removida);
    }

    @Test
    void getCartasRetornaListaImutavel() {
        MaoDeCartas mao = new MaoDeCartas();
        mao.adicionarCarta(new CartaFalsa("Carta 1"));

        List<Carta> cartas = mao.getCartas();

        assertThrows(UnsupportedOperationException.class,
                () -> cartas.add(new CartaFalsa("Carta intrusa")));
    }
}
