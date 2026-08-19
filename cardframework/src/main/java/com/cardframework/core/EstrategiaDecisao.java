package com.cardframework.core;

/**
 * Define o algoritmo de tomada de decisão de um jogador automatizado.
 *
 * <p>Esta interface é a aplicação do padrão de projeto <b>Strategy</b>:
 * ao invés de um {@code JogadorAutomatizado} conter a lógica de decisão
 * fixa em código, ele delega essa responsabilidade a uma implementação
 * de {@code EstrategiaDecisao}, que pode ser trocada em tempo de
 * execução ou substituída por uma nova estratégia (ex.: aleatória,
 * gulosa, baseada em probabilidade) sem alterar a classe do jogador.
 * Este é um dos <b>pontos de extensão</b> do framework.</p>
 */
public interface EstrategiaDecisao {

    /**
     * Decide a próxima ação do jogador, dada sua mão atual e o
     * contexto da partida.
     *
     * @param mao mão de cartas do jogador que está decidindo
     * @param contexto contexto atual da partida
     * @return a decisão tomada
     */
    Decisao escolherJogada(MaoDeCartas mao, ContextoPartida contexto);
}
