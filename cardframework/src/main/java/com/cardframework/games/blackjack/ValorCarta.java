package com.cardframework.games.blackjack;

/**
 * Valores possíveis de uma carta no Blackjack, com o rótulo de
 * exibição e o valor numérico base usado no cálculo de pontuação.
 *
 * <p>O Ás ({@code AS}) possui valor base 11; a lógica de reduzi-lo
 * para 1 quando necessário para evitar estouro (mais de 21 pontos)
 * fica a cargo de {@link RegrasBlackjack#calcularPontuacao}, já que é
 * uma regra de negócio do jogo, não um atributo estático da carta.
 */
public enum ValorCarta {
    AS("A", 11),
    DOIS("2", 2),
    TRES("3", 3),
    QUATRO("4", 4),
    CINCO("5", 5),
    SEIS("6", 6),
    SETE("7", 7),
    OITO("8", 8),
    NOVE("9", 9),
    DEZ("10", 10),
    VALETE("J", 10),
    DAMA("Q", 10),
    REI("K", 10);

    private final String rotulo;
    private final int valorBase;

    ValorCarta(String rotulo, int valorBase) {
        this.rotulo = rotulo;
        this.valorBase = valorBase;
    }

    public String getRotulo() {
        return rotulo;
    }

    public int getValorBase() {
        return valorBase;
    }
}
