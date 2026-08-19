package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.excecoes.BaralhoVazioException;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricaBaralhoBlackjackTest {

    @Test
    void criarBaralhoGera52CartasUnicas() throws BaralhoVazioException {
        Baralho baralho = new FabricaBaralhoBlackjack().criarBaralho();
        assertEquals(52, baralho.quantidadeCartas());

        Set<String> descricoesUnicas = new HashSet<>();
        while (!baralho.estaVazio()) {
            descricoesUnicas.add(baralho.puxarCarta().getDescricao());
        }
        assertEquals(52, descricoesUnicas.size());
    }
}
