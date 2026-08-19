package com.cardframework.core;

/**
 * Responsável por criar um {@link Baralho} já populado com as cartas
 * específicas de um jogo concreto.
 *
 * <p>Esta interface aplica o padrão de projeto <b>Factory Method</b>:
 * o núcleo do framework sabe manipular um {@code Baralho} (embaralhar,
 * puxar cartas), mas não sabe como construir as cartas de um jogo
 * específico, já que cada jogo possui suas próprias subclasses de
 * {@link Carta} (ver Javadoc de {@code Carta}). Cada jogo concreto
 * implementa esta interface para encapsular a lógica de criação de seu
 * baralho completo (ex.: 52 cartas de baralho padrão para o Blackjack,
 * cartas coloridas numeradas e especiais para o Uno). Este é mais um
 * <b>ponto de extensão</b> do framework.</p>
 */
public interface FabricaBaralho {

    /**
     * Cria e retorna um baralho completo, já populado com todas as
     * cartas do jogo, pronto para ser embaralhado.
     *
     * @return o baralho criado
     */
    Baralho criarBaralho();
}
