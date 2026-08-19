package com.cardframework.games.blackjack;

import com.cardframework.core.Baralho;
import com.cardframework.core.Carta;
import com.cardframework.core.Decisao;
import com.cardframework.core.Jogador;
import com.cardframework.core.JogadorAutomatizado;
import com.cardframework.core.eventos.OuvintePartida;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de integração de {@link PartidaBlackjack}. Utiliza um baralho
 * de teste com ordem de cartas controlada (sem embaralhamento
 * aleatório) para tornar o cenário completamente determinístico e
 * verificável.
 */
class PartidaBlackjackTest {

    @Test
    void partidaCompletaComCartasControladasDeterminaVencedorCorreto() {
        // Ordem em que as cartas devem ser puxadas do baralho, na sequência exata:
        // 1) Jogador1 (inicial), 2) Jogador2 (inicial), 3) Jogador1 (inicial),
        // 4) Jogador2 (inicial), 5) Jogador1 (compra extra 1), 6) Jogador1 (compra extra 2).
        List<Carta> ordemDeCompra = List.of(
                new CartaBlackjack(Naipe.COPAS, ValorCarta.DOIS),   // Jogador1 - carta inicial 1
                new CartaBlackjack(Naipe.OUROS, ValorCarta.DEZ),    // Jogador2 - carta inicial 1
                new CartaBlackjack(Naipe.ESPADAS, ValorCarta.TRES), // Jogador1 - carta inicial 2
                new CartaBlackjack(Naipe.PAUS, ValorCarta.NOVE),    // Jogador2 - carta inicial 2
                new CartaBlackjack(Naipe.COPAS, ValorCarta.QUATRO), // Jogador1 - compra extra 1
                new CartaBlackjack(Naipe.OUROS, ValorCarta.CINCO)   // Jogador1 - compra extra 2
        );
        Baralho baralho = criarBaralhoDeterministico(ordemDeCompra);

        Jogador jogador1 = new JogadorAutomatizado("Jogador 1", new EstrategiaComprarNVezes(2));
        Jogador jogador2 = new JogadorAutomatizado("Jogador 2", (mao, contexto) -> new Decisao.Passar());
        List<Jogador> jogadores = new ArrayList<>(List.of(jogador1, jogador2));

        RegrasBlackjack regras = new RegrasBlackjack();
        PartidaBlackjack partida = new PartidaBlackjack(jogadores, baralho, regras);

        ContadorDeEventos contador = new ContadorDeEventos();
        partida.adicionarOuvinte(contador);

        partida.jogar();

        // Jogador1: 2 + 3 + 4 + 5 = 14 pontos, 4 cartas na mão
        assertEquals(4, jogador1.getMao().quantidadeCartas());
        assertEquals(14, regras.calcularPontuacao(jogador1));

        // Jogador2: 10 + 9 = 19 pontos, 2 cartas na mão (parou imediatamente)
        assertEquals(2, jogador2.getMao().quantidadeCartas());
        assertEquals(19, regras.calcularPontuacao(jogador2));

        // Jogador2 venceu por ter maior pontuação sem estourar
        Optional<Jogador> vencedor = regras.determinarVencedor(jogadores);
        assertEquals(jogador2, vencedor.orElseThrow());

        assertTrue(regras.jogadorParou(jogador1));
        assertTrue(regras.jogadorParou(jogador2));
        assertTrue(contador.partidaIniciada);
        assertTrue(contador.partidaFinalizada);
        assertEquals(2, contador.quantidadeCartasJogadas); // as 2 compras extras do Jogador1
    }

    private static Baralho criarBaralhoDeterministico(List<Carta> ordemDeCompra) {
        List<Carta> cartasInvertidas = new ArrayList<>(ordemDeCompra);
        Collections.reverse(cartasInvertidas); // puxarCarta() remove do final da lista
        return new BaralhoSemEmbaralhar(cartasInvertidas);
    }

    /** Baralho de teste cujo embaralhamento é desativado, garantindo ordem previsível de compra. */
    private static class BaralhoSemEmbaralhar extends Baralho {
        BaralhoSemEmbaralhar(List<Carta> cartasIniciais) {
            super(cartasIniciais);
        }

        @Override
        public void embaralhar() {
            // Intencionalmente não faz nada, para manter o teste determinístico.
        }
    }

    /** Estratégia de teste que compra carta N vezes e depois sempre passa. */
    private static class EstrategiaComprarNVezes implements com.cardframework.core.EstrategiaDecisao {
        private int vezesRestantes;

        EstrategiaComprarNVezes(int vezes) {
            this.vezesRestantes = vezes;
        }

        @Override
        public Decisao escolherJogada(com.cardframework.core.MaoDeCartas mao, com.cardframework.core.ContextoPartida contexto) {
            if (vezesRestantes > 0) {
                vezesRestantes--;
                return new Decisao.ComprarCarta();
            }
            return new Decisao.Passar();
        }
    }

    private static class ContadorDeEventos implements OuvintePartida {
        boolean partidaIniciada = false;
        boolean partidaFinalizada = false;
        int quantidadeCartasJogadas = 0;

        @Override
        public void aoIniciarPartida(List<Jogador> jogadores) {
            partidaIniciada = true;
        }

        @Override
        public void aoJogarCarta(Jogador jogador, Carta carta) {
            quantidadeCartasJogadas++;
        }

        @Override
        public void aoJogadaInvalida(Jogador jogador, String motivo) {
            // não esperado neste teste
        }

        @Override
        public void aoFinalizarPartida(Jogador vencedor) {
            partidaFinalizada = true;
        }
    }
}
