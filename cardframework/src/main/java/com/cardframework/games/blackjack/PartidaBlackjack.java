package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.Carta;
import com.cardframework.core.Decisao;
import com.cardframework.core.Jogador;
import com.cardframework.core.Partida;
import com.cardframework.core.excecoes.BaralhoVazioException;

import java.util.List;

/**
 * Especialização de {@link Partida} (Template Method) para o
 * Blackjack: em cada turno, o jogador que ainda não parou decide
 * entre comprar mais uma carta ou parar.
 */
public class PartidaBlackjack extends Partida {

    private final RegrasBlackjack regrasBlackjack;

    public PartidaBlackjack(List<Jogador> jogadores, Baralho baralho, RegrasBlackjack regras) {
        super(jogadores, baralho, regras);
        this.regrasBlackjack = regras;
    }

    @Override
    protected void executarTurno(Jogador jogador) {
        if (regrasBlackjack.jogadorParou(jogador)) {
            return;
        }

        ContextoPartidaBlackjack contexto = new ContextoPartidaBlackjack(
                baralho.quantidadeCartas(), regrasBlackjack.calcularPontuacao(jogador));

        Decisao decisao = jogador.decidir(contexto);

        switch (decisao) {
            case Decisao.ComprarCarta comprarCarta -> comprarCarta(jogador);
            case Decisao.Passar passar -> regrasBlackjack.marcarComoParado(jogador);
            case Decisao.JogarCarta jogarCarta ->
                    notificarJogadaInvalida(jogador, "No Blackjack não é possível jogar carta da mão.");
        }
    }

    private void comprarCarta(Jogador jogador) {
        try {
            Carta carta = baralho.puxarCarta();
            jogador.getMao().adicionarCarta(carta);
            notificarJogada(jogador, carta);
        } catch (BaralhoVazioException e) {
            // Baralho esgotado: jogador é forçado a parar.
            regrasBlackjack.marcarComoParado(jogador);
        }
    }
}
