package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.FabricaBaralho;

/**
 * Implementação concreta de {@link FabricaBaralho} para o Blackjack:
 * cria um baralho padrão de 52 cartas (4 naipes x 13 valores).
 *
 * <p>Esta é a aplicação, no Blackjack, do padrão de projeto
 * <b>Factory Method</b> definido no núcleo do framework.</p>
 */
public class FabricaBaralhoBlackjack implements FabricaBaralho {

    @Override
    public Baralho criarBaralho() {
        Baralho baralho = new Baralho();
        for (Naipe naipe : Naipe.values()) {
            for (ValorCarta valor : ValorCarta.values()) {
                baralho.adicionarCarta(new CartaBlackjack(naipe, valor));
            }
        }
        return baralho;
    }
}
