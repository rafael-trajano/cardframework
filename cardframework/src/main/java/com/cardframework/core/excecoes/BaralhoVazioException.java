package com.cardframework.core.excecoes;

/**
 * Exceção lançada quando se tenta puxar uma carta de um {@code Baralho}
 * que não possui mais cartas disponíveis.
 *
 * <p>É uma exceção verificada (checked exception), pois representa uma
 * condição esperada do domínio (baralho pode esgotar) que o código
 * cliente deve tratar explicitamente — por exemplo, reembaralhando o
 * monte de descarte ou encerrando a rodada.</p>
 */
public class BaralhoVazioException extends Exception {

    public BaralhoVazioException(String mensagem) {
        super(mensagem);
    }
}
