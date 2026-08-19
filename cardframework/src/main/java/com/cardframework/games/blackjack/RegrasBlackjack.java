package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.Carta;
import com.cardframework.core.ContextoPartida;
import com.cardframework.core.Decisao;
import com.cardframework.core.Jogador;
import com.cardframework.core.RegrasDoJogo;
import com.cardframework.core.excecoes.BaralhoVazioException;
import com.cardframework.core.excecoes.JogadaInvalidaException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Implementação concreta de {@link RegrasDoJogo} para o Blackjack
 * (versão simplificada, sem apostas e sem carta oculta de dealer):
 * cada jogador recebe duas cartas iniciais e, em seu turno, decide
 * entre comprar mais cartas ou parar; vence quem tiver a maior
 * pontuação sem ultrapassar 21.
 *
 * <p>Esta classe também mantém o estado de "quem já parou de jogar",
 * já que essa informação é específica das regras do Blackjack e não
 * faz parte do núcleo genérico do framework.</p>
 */
public class RegrasBlackjack implements RegrasDoJogo {

    private static final int QUANTIDADE_CARTAS_INICIAIS = 2;
    private static final int LIMITE_PONTUACAO = 21;
    private static final int VALOR_REDUCAO_AS = 10; // diferença entre Ás=11 e Ás=1

    private final Map<Jogador, Boolean> jogadoresQuePararam = new HashMap<>();

    @Override
    public void distribuirCartasIniciais(List<Jogador> jogadores, Baralho baralho) {
        for (int i = 0; i < QUANTIDADE_CARTAS_INICIAIS; i++) {
            for (Jogador jogador : jogadores) {
                try {
                    jogador.getMao().adicionarCarta(baralho.puxarCarta());
                } catch (BaralhoVazioException e) {
                    throw new IllegalStateException(
                            "Baralho não possui cartas suficientes para a distribuição inicial.", e);
                }
            }
        }
    }

    @Override
    public void validarJogada(Decisao decisao, ContextoPartida contexto) throws JogadaInvalidaException {
        if (decisao instanceof Decisao.JogarCarta) {
            throw new JogadaInvalidaException(
                    "No Blackjack não se joga uma carta da mão: escolha comprar carta ou parar.");
        }
    }

    @Override
    public boolean partidaTerminou(List<Jogador> jogadores, ContextoPartida contexto) {
        return jogadores.stream().allMatch(this::jogadorParou);
    }

    @Override
    public Optional<Jogador> determinarVencedor(List<Jogador> jogadores) {
        Jogador melhorJogador = null;
        int melhorPontuacao = -1;
        boolean empate = false;

        for (Jogador jogador : jogadores) {
            int pontuacao = calcularPontuacao(jogador);
            if (pontuacao > LIMITE_PONTUACAO) {
                continue; // jogador estourou, está fora da disputa
            }
            if (pontuacao > melhorPontuacao) {
                melhorJogador = jogador;
                melhorPontuacao = pontuacao;
                empate = false;
            } else if (pontuacao == melhorPontuacao) {
                empate = true;
            }
        }

        return empate ? Optional.empty() : Optional.ofNullable(melhorJogador);
    }

    /**
     * Calcula a pontuação atual da mão de um jogador, tratando o Ás
     * como 11 pontos por padrão e reduzindo-o para 1 ponto (um Ás por
     * vez) enquanto a pontuação total ultrapassar {@value #LIMITE_PONTUACAO}.
     *
     * @param jogador jogador cuja pontuação será calculada
     * @return a pontuação atual da mão do jogador
     */
    public int calcularPontuacao(Jogador jogador) {
        int total = 0;
        int quantidadeAses = 0;

        for (Carta carta : jogador.getMao().getCartas()) {
            CartaBlackjack cartaBlackjack = (CartaBlackjack) carta;
            total += cartaBlackjack.getValor().getValorBase();
            if (cartaBlackjack.getValor() == ValorCarta.AS) {
                quantidadeAses++;
            }
        }

        while (total > LIMITE_PONTUACAO && quantidadeAses > 0) {
            total -= VALOR_REDUCAO_AS;
            quantidadeAses--;
        }

        return total;
    }

    /**
     * Verifica se um jogador já encerrou sua participação na rodada
     * (por ter optado por parar ou por ter estourado 21 pontos).
     *
     * @param jogador jogador a verificar
     * @return {@code true} se o jogador não pode mais comprar cartas
     */
    public boolean jogadorParou(Jogador jogador) {
        return jogadoresQuePararam.getOrDefault(jogador, false)
                || calcularPontuacao(jogador) > LIMITE_PONTUACAO;
    }

    /**
     * Marca que um jogador optou por parar de comprar cartas na
     * rodada atual.
     *
     * @param jogador jogador que decidiu parar
     */
    public void marcarComoParado(Jogador jogador) {
        jogadoresQuePararam.put(jogador, true);
    }
}
