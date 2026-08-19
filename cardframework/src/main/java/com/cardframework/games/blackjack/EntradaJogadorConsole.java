package com.cardframework.games.blackjack;

import com.cardframework.core.ContextoPartida;
import com.cardframework.core.Decisao;
import com.cardframework.core.EntradaJogador;
import com.cardframework.core.MaoDeCartas;

import java.util.Scanner;

/**
 * Implementação de {@link EntradaJogador} que lê a decisão do jogador
 * humano a partir do console (entrada padrão).
 */
public class EntradaJogadorConsole implements EntradaJogador {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public Decisao lerDecisao(MaoDeCartas mao, ContextoPartida contexto) {
        int pontuacaoAtual = (contexto instanceof ContextoPartidaBlackjack cpb) ? cpb.getPontuacaoAtual() : 0;

        System.out.println("Sua mão: " + mao.getCartas() + " (pontuação: " + pontuacaoAtual + ")");
        System.out.print("Comprar carta (c) ou parar (p)? ");

        String resposta = scanner.nextLine().trim().toLowerCase();
        while (!resposta.equals("c") && !resposta.equals("p")) {
            System.out.print("Opção inválida. Digite 'c' para comprar ou 'p' para parar: ");
            resposta = scanner.nextLine().trim().toLowerCase();
        }

        return resposta.equals("c") ? new Decisao.ComprarCarta() : new Decisao.Passar();
    }
}
