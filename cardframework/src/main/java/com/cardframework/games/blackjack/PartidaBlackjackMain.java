package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.Jogador;
import com.cardframework.core.JogadorAutomatizado;
import com.cardframework.core.JogadorHumano;
import com.cardframework.core.Partida;

import java.util.ArrayList;
import java.util.List;

/**
 * Ponto de entrada para executar uma partida de Blackjack em console,
 * demonstrando a composição das classes do framework com as classes
 * específicas do jogo.
 */
public final class PartidaBlackjackMain {

    private PartidaBlackjackMain() {
    }

    public static void main(String[] args) {
        FabricaBaralhoBlackjack fabricaBaralho = new FabricaBaralhoBlackjack();
        Baralho baralho = fabricaBaralho.criarBaralho();
        RegrasBlackjack regras = new RegrasBlackjack();

        Jogador jogadorHumano = new JogadorHumano("Você", new EntradaJogadorConsole());
        Jogador jogadorAutomatizado = new JogadorAutomatizado("Computador", new EstrategiaAutomaticaBlackjack());

        List<Jogador> jogadores = new ArrayList<>(List.of(jogadorHumano, jogadorAutomatizado));

        Partida partida = new PartidaBlackjack(jogadores, baralho, regras);
        partida.adicionarOuvinte(new OuvinteConsoleBlackjack());

        partida.jogar();
    }
}
