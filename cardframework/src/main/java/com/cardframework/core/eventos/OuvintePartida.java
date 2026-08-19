package com.cardframework.core.eventos;

import com.cardframework.core.Carta;
import com.cardframework.core.Jogador;

/**
 * Interface a ser implementada por qualquer componente interessado em
 * ser notificado sobre eventos que ocorrem durante uma partida.
 *
 * <p>Esta interface é a aplicação do padrão de projeto <b>Observer</b>:
 * a classe {@code Partida} (sujeito/observável) notifica todos os
 * ouvintes registrados sempre que um evento relevante acontece, sem
 * precisar conhecer os detalhes de como esse evento será exibido ou
 * tratado. Isso desacopla a lógica da partida da camada de
 * apresentação — por exemplo, uma implementação
 * {@code OuvinteConsole} apenas imprime mensagens no terminal, mas
 * outra implementação poderia gravar um log ou atualizar uma interface
 * gráfica, sem qualquer alteração na classe {@code Partida}. Este é
 * também um <b>ponto de extensão</b> do framework.</p>
 */
public interface OuvintePartida {

    /**
     * Chamado quando a partida é iniciada.
     *
     * @param jogadores jogadores participantes da partida
     */
    void aoIniciarPartida(java.util.List<Jogador> jogadores);

    /**
     * Chamado quando um jogador realiza uma jogada válida.
     *
     * @param jogador jogador que realizou a jogada
     * @param carta carta jogada
     */
    void aoJogarCarta(Jogador jogador, Carta carta);

    /**
     * Chamado quando um jogador tenta uma jogada inválida.
     *
     * @param jogador jogador que tentou a jogada
     * @param motivo mensagem explicando por que a jogada foi rejeitada
     */
    void aoJogadaInvalida(Jogador jogador, String motivo);

    /**
     * Chamado quando a partida é encerrada.
     *
     * @param vencedor jogador vencedor, ou {@code null} em caso de empate
     */
    void aoFinalizarPartida(Jogador vencedor);
}
