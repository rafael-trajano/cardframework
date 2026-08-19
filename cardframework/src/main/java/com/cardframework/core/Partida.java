package com.cardframework.core;

import com.cardframework.core.eventos.OuvintePartida;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Conduz o fluxo geral de uma partida entre jogadores, aplicando o
 * padrão de projeto <b>Template Method</b>.
 *
 * <p>O método {@link #jogar()} é {@code final} e define o "esqueleto"
 * do algoritmo comum a qualquer jogo de cartas: distribuir cartas
 * iniciais, notificar o início da partida, conduzir turnos até que a
 * condição de término seja satisfeita e, por fim, determinar e
 * notificar o vencedor. Toda a lógica que varia entre jogos é
 * delegada a:</p>
 * <ul>
 *   <li>{@link RegrasDoJogo} — regras de distribuição, validação de
 *       jogada e condição de vitória (Strategy);</li>
 *   <li>{@link #executarTurno(Jogador)} — método abstrato (hook) que
 *       cada jogo concreto implementa para definir o que acontece no
 *       turno de um jogador. Este é um dos principais <b>pontos de
 *       extensão</b> do framework, pois turnos podem ter dinâmicas
 *       muito diferentes (uma única jogada no Uno, múltiplas decisões
 *       de "pedir carta" no Blackjack, etc.).</li>
 * </ul>
 *
 * <p>Eventos relevantes da partida são notificados a todos os
 * {@link OuvintePartida} registrados (padrão Observer), desacoplando
 * a lógica da partida de sua exibição em console.</p>
 */
public abstract class Partida {

    protected final List<Jogador> jogadores;
    protected final Baralho baralho;
    protected final RegrasDoJogo regras;
    private final List<OuvintePartida> ouvintes;

    protected Partida(List<Jogador> jogadores, Baralho baralho, RegrasDoJogo regras) {
        this.jogadores = jogadores;
        this.baralho = baralho;
        this.regras = regras;
        this.ouvintes = new ArrayList<>();
    }

    /**
     * Registra um ouvinte para ser notificado sobre eventos desta
     * partida.
     *
     * @param ouvinte o ouvinte a ser registrado
     */
    public void adicionarOuvinte(OuvintePartida ouvinte) {
        ouvintes.add(ouvinte);
    }

    /**
     * Executa o fluxo completo da partida, do início ao fim. Este
     * método não deve ser sobrescrito: a variação de comportamento
     * entre jogos deve ocorrer através de {@link RegrasDoJogo} e de
     * {@link #executarTurno(Jogador)}.
     */
    public final void jogar() {
        baralho.embaralhar();
        regras.distribuirCartasIniciais(jogadores, baralho);
        notificarInicio();

        while (!regras.partidaTerminou(jogadores, criarContexto())) {
            for (Jogador jogador : jogadores) {
                if (regras.partidaTerminou(jogadores, criarContexto())) {
                    break;
                }
                executarTurno(jogador);
            }
        }

        Optional<Jogador> vencedor = regras.determinarVencedor(jogadores);
        notificarFim(vencedor.orElse(null));
    }

    /**
     * Define o que acontece no turno de um jogador. Implementações
     * concretas tipicamente: obtêm a jogada do jogador via
     * {@link Jogador#decidir(ContextoPartida)}, validam através
     * de {@link RegrasDoJogo#validarJogada}, aplicam o efeito da
     * jogada no estado do jogo e notificam os ouvintes através de
     * {@link #notificarJogada(Jogador, Carta)} ou
     * {@link #notificarJogadaInvalida(Jogador, String)}.
     *
     * @param jogador o jogador da vez
     */
    protected abstract void executarTurno(Jogador jogador);

    /**
     * Cria o contexto atual da partida, repassado aos jogadores e às
     * regras para tomada de decisão. Implementações podem sobrescrever
     * este método para incluir informações específicas do jogo.
     *
     * @return o contexto atual da partida
     */
    protected ContextoPartida criarContexto() {
        return new ContextoPartida(baralho.quantidadeCartas());
    }

    /**
     * Notifica os ouvintes de que uma jogada válida foi realizada.
     * Deve ser chamado pelas subclasses dentro de
     * {@link #executarTurno(Jogador)}.
     *
     * @param jogador jogador que jogou
     * @param carta carta jogada
     */
    protected void notificarJogada(Jogador jogador, Carta carta) {
        for (OuvintePartida ouvinte : ouvintes) {
            ouvinte.aoJogarCarta(jogador, carta);
        }
    }

    /**
     * Notifica os ouvintes de que uma jogada inválida foi tentada.
     *
     * @param jogador jogador que tentou a jogada
     * @param motivo motivo da invalidade
     */
    protected void notificarJogadaInvalida(Jogador jogador, String motivo) {
        for (OuvintePartida ouvinte : ouvintes) {
            ouvinte.aoJogadaInvalida(jogador, motivo);
        }
    }

    private void notificarInicio() {
        for (OuvintePartida ouvinte : ouvintes) {
            ouvinte.aoIniciarPartida(jogadores);
        }
    }

    private void notificarFim(Jogador vencedor) {
        for (OuvintePartida ouvinte : ouvintes) {
            ouvinte.aoFinalizarPartida(vencedor);
        }
    }
}
