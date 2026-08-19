package com.cardframework.core;

/**
 * Representa a decisão tomada por um {@link Jogador} em seu turno.
 *
 * <p>Diferentes jogos possuem naturezas de decisão distintas: em jogos
 * como Uno, Truco ou Poker o jogador escolhe uma carta específica de
 * sua mão para jogar ({@link JogarCarta}); em jogos como Blackjack, o
 * jogador decide entre pedir mais uma carta do baralho
 * ({@link ComprarCarta}) ou encerrar sua jogada ({@link Passar}).</p>
 *
 * <p>Modelar {@code Decisao} como uma {@code sealed interface} (Java
 * 17+) permite que o compilador garanta, via {@code switch} exaustivo,
 * que todo código que trata uma decisão cubra todas as variantes
 * possíveis, ao mesmo tempo em que mantém o núcleo do framework
 * agnóstico à semântica de cada jogo. Este tipo é usado tanto por
 * {@link EstrategiaDecisao} (jogadores automatizados) quanto por
 * {@link EntradaJogador} (jogadores humanos).</p>
 */
public sealed interface Decisao {

    /**
     * O jogador escolhe uma carta específica de sua mão para jogar.
     *
     * @param carta a carta escolhida
     */
    record JogarCarta(Carta carta) implements Decisao {
    }

    /**
     * O jogador opta por comprar (puxar) mais uma carta do baralho,
     * em vez de jogar uma carta da própria mão.
     */
    record ComprarCarta() implements Decisao {
    }

    /**
     * O jogador opta por não jogar/comprar nada neste turno,
     * encerrando sua participação na rodada atual (ex.: "parar" no
     * Blackjack, "passar a vez" em outros jogos).
     */
    record Passar() implements Decisao {
    }
}
