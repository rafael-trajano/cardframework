package com.cardframework.core.excecoes;

/**
 * Exceção lançada quando um jogador tenta realizar uma jogada que viola
 * as regras do jogo em andamento (ex.: jogar uma carta incompatível,
 * jogar fora de sua vez, exceder um valor limite).
 *
 * <p>Cada implementação de {@code RegrasDoJogo} pode lançar esta exceção
 * com uma mensagem específica, permitindo que a camada de apresentação
 * (console) informe o jogador sobre o motivo da invalidade.</p>
 */
public class JogadaInvalidaException extends Exception {

    public JogadaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
