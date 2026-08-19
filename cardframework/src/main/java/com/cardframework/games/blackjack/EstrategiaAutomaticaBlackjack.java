package com.cardframework.games.blackjack;

import com.cardframework.core.ContextoPartida;
import com.cardframework.core.Decisao;
import com.cardframework.core.EstrategiaDecisao;
import com.cardframework.core.MaoDeCartas;

/**
 * Estratégia automática simples para o Blackjack: compra carta
 * enquanto a pontuação atual for menor que {@value #LIMITE_PARA_PARAR},
 * caso contrário para. Esta é a regra clássica usada por "dealers" em
 * variações simplificadas do jogo.
 */
public class EstrategiaAutomaticaBlackjack implements EstrategiaDecisao {

    private static final int LIMITE_PARA_PARAR = 17;

    @Override
    public Decisao escolherJogada(MaoDeCartas mao, ContextoPartida contexto) {
        if (contexto instanceof ContextoPartidaBlackjack contextoBlackjack
                && contextoBlackjack.getPontuacaoAtual() < LIMITE_PARA_PARAR) {
            return new Decisao.ComprarCarta();
        }
        return new Decisao.Passar();
    }
}
