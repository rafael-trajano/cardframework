package com.cardframework.core;

/**
 * Representa uma carta genérica de um jogo de cartas.
 *
 * <p>Esta classe é abstrata pois cada jogo concreto (Blackjack, Uno, Truco...)
 * possui atributos e regras de comparação próprias para suas cartas
 * (por exemplo, naipe/valor numérico no Blackjack, cor/símbolo no Uno).
 * Cada jogo deve criar sua própria subclasse de {@code Carta}, definindo
 * seus atributos específicos.</p>
 *
 * <p>Este é um dos <b>pontos de extensão</b> do framework: novos tipos de
 * carta podem ser criados sem modificar nenhuma classe do núcleo.</p>
 */
public abstract class Carta {

    /**
     * Retorna uma representação textual da carta, usada para exibição
     * em console (ex.: "Rei de Copas", "Uno Vermelho 7").
     *
     * @return descrição textual da carta
     */
    public abstract String getDescricao();

    @Override
    public String toString() {
        return getDescricao();
    }
}
