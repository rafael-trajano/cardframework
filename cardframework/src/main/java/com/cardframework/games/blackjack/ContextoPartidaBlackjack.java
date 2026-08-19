package com.cardframework.games.blackjack;

import com.cardframework.core.ContextoPartida;

/**
 * Extensão de {@link ContextoPartida} específica do Blackjack,
 * incluindo a pontuação atual do jogador da vez — informação
 * necessária tanto para a estratégia automática quanto para a leitura
 * de decisão do jogador humano.
 *
 * <p>Esta classe exemplifica, na prática, o ponto de extensão indicado
 * no Javadoc de {@link ContextoPartida}.</p>
 */
public class ContextoPartidaBlackjack extends ContextoPartida {

    private final int pontuacaoAtual;

    public ContextoPartidaBlackjack(int cartasRestantesNoBaralho, int pontuacaoAtual) {
        super(cartasRestantesNoBaralho);
        this.pontuacaoAtual = pontuacaoAtual;
    }

    public int getPontuacaoAtual() {
        return pontuacaoAtual;
    }
}
