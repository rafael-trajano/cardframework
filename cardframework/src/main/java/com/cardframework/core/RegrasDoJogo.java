package com.cardframework.core;

import com.cardframework.core.excecoes.JogadaInvalidaException;

import java.util.List;
import java.util.Optional;

/**
 * Define o conjunto de regras específicas de um jogo de cartas
 * concreto (Blackjack, Uno, Truco, etc.).
 *
 * <p>Esta interface é a aplicação do padrão de projeto <b>Strategy</b>
 * em nível de jogo inteiro: a classe {@link Partida} conduz o fluxo
 * genérico de uma partida (ver seu Javadoc), mas delega toda decisão
 * que é específica de regras — como distribuir cartas, validar uma
 * jogada e determinar o vencedor — à implementação de
 * {@code RegrasDoJogo} fornecida. Isso é o que torna o framework
 * reutilizável entre jogos completamente diferentes.</p>
 */
public interface RegrasDoJogo {

    /**
     * Realiza a distribuição inicial de cartas aos jogadores no início
     * da partida (ex.: duas cartas por jogador no Blackjack, sete
     * cartas por jogador no Uno).
     *
     * @param jogadores lista de jogadores participantes
     * @param baralho baralho de onde as cartas serão retiradas
     */
    void distribuirCartasIniciais(List<Jogador> jogadores, Baralho baralho);

    /**
     * Verifica se uma decisão tomada por um jogador é válida segundo
     * as regras do jogo (ex.: no Blackjack, apenas comprar carta ou
     * parar são decisões válidas; em jogos de mão, apenas jogar uma
     * carta compatível com a regra vigente é válido).
     *
     * @param decisao decisão que o jogador deseja tomar
     * @param contexto contexto atual da partida
     * @throws JogadaInvalidaException se a decisão não for permitida,
     *         contendo uma mensagem explicando o motivo
     */
    void validarJogada(Decisao decisao, ContextoPartida contexto) throws JogadaInvalidaException;

    /**
     * Verifica se a partida atingiu uma condição de término (vitória,
     * empate ou esgotamento do baralho, por exemplo).
     *
     * @param jogadores lista de jogadores participantes
     * @param contexto contexto atual da partida
     * @return {@code true} se a partida deve ser encerrada
     */
    boolean partidaTerminou(List<Jogador> jogadores, ContextoPartida contexto);

    /**
     * Determina o vencedor da partida, quando esta já tiver terminado.
     *
     * @param jogadores lista de jogadores participantes
     * @return o jogador vencedor, ou {@link Optional#empty()} em caso
     *         de empate
     */
    Optional<Jogador> determinarVencedor(List<Jogador> jogadores);
}
