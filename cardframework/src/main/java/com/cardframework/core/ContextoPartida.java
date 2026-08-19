package com.cardframework.core;

/**
 * Encapsula as informações da partida que são relevantes no momento em
 * que um {@link Jogador} precisa decidir sua jogada (ex.: cartas na
 * mesa, pontuação atual, cartas restantes no baralho).
 *
 * <p>Esta classe é propositalmente simples no núcleo do framework: cada
 * jogo concreto pode estendê-la para incluir informações específicas
 * (ex.: valor da mão no Blackjack, cor da pilha de descarte no Uno),
 * caracterizando mais um <b>ponto de extensão</b> da solução.</p>
 */
public class ContextoPartida {

    private final int cartasRestantesNoBaralho;

    public ContextoPartida(int cartasRestantesNoBaralho) {
        this.cartasRestantesNoBaralho = cartasRestantesNoBaralho;
    }

    /**
     * Retorna quantas cartas ainda restam no baralho da partida.
     *
     * @return quantidade de cartas restantes
     */
    public int getCartasRestantesNoBaralho() {
        return cartasRestantesNoBaralho;
    }
}
