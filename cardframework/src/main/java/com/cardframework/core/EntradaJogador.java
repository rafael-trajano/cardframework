package com.cardframework.core;

/**
 * Abstrai a origem da entrada de um {@code JogadorHumano} ao decidir
 * sua jogada.
 *
 * <p>Em vez de o jogador humano depender diretamente de
 * {@code System.in} (o que dificultaria testes automatizados e
 * violaria o princípio de inversão de dependência do SOLID), ele
 * depende desta interface. A implementação padrão lê do console, mas
 * em testes automatizados pode-se injetar uma implementação que
 * retorna valores pré-definidos.</p>
 */
public interface EntradaJogador {

    /**
     * Solicita ao jogador que informe sua decisão, dada sua mão atual
     * e o contexto da partida.
     *
     * @param mao mão de cartas do jogador
     * @param contexto contexto atual da partida
     * @return a decisão informada
     */
    Decisao lerDecisao(MaoDeCartas mao, ContextoPartida contexto);
}
