package com.cardframework.games.blackjack;

import com.cardframework.core.Carta;

/**
 * Carta concreta do jogo de Blackjack, composta por um {@link Naipe} e
 * um {@link ValorCarta}.
 *
 * <p>Esta classe é a implementação, no Blackjack, do ponto de extensão
 * definido por {@link Carta} no núcleo do framework.</p>
 */
public class CartaBlackjack extends Carta {

    private final Naipe naipe;
    private final ValorCarta valor;

    public CartaBlackjack(Naipe naipe, ValorCarta valor) {
        this.naipe = naipe;
        this.valor = valor;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public ValorCarta getValor() {
        return valor;
    }

    @Override
    public String getDescricao() {
        return valor.getRotulo() + " de " + capitalizar(naipe.name());
    }

    private static String capitalizar(String texto) {
        return texto.charAt(0) + texto.substring(1).toLowerCase();
    }
}
