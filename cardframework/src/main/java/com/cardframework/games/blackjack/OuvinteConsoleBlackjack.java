package com.cardframework.games.blackjack;

import com.cardframework.core.Carta;
import com.cardframework.core.Jogador;
import com.cardframework.core.eventos.OuvintePartida;

import java.util.List;

/**
 * Implementação de {@link OuvintePartida} que exibe os eventos da
 * partida no console. Exemplifica a aplicação do padrão
 * <b>Observer</b>: a camada de apresentação não precisa ser conhecida
 * pelo núcleo do framework nem pela lógica de {@link PartidaBlackjack}.
 */
public class OuvinteConsoleBlackjack implements OuvintePartida {

    @Override
    public void aoIniciarPartida(List<Jogador> jogadores) {
        System.out.println("=== Início da partida de Blackjack ===");
        for (Jogador jogador : jogadores) {
            System.out.println(jogador.getNome() + " recebeu: " + jogador.getMao().getCartas());
        }
        System.out.println();
    }

    @Override
    public void aoJogarCarta(Jogador jogador, Carta carta) {
        System.out.println(jogador.getNome() + " comprou: " + carta);
    }

    @Override
    public void aoJogadaInvalida(Jogador jogador, String motivo) {
        System.out.println("Jogada inválida de " + jogador.getNome() + ": " + motivo);
    }

    @Override
    public void aoFinalizarPartida(Jogador vencedor) {
        System.out.println();
        if (vencedor == null) {
            System.out.println("=== Fim da partida: empate! ===");
        } else {
            System.out.println("=== Fim da partida: " + vencedor.getNome() + " venceu! ===");
        }
    }
}
