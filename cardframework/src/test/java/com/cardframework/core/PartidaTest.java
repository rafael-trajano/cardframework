package com.cardframework.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testa o fluxo genérico definido por {@link Partida} (Template
 * Method) usando um jogo fictício mínimo: cada jogador simplesmente
 * "passa" em seu único turno, o que deve encerrar a partida.
 * Isto isola o teste do núcleo de qualquer jogo concreto como o
 * Blackjack.
 */
class PartidaTest {

    @Test
    void partidaGenericaExecutaFluxoCompletoENotificaOuvintes() {
        Jogador jogador1 = new JogadorAutomatizado("Jogador 1", (mao, contexto) -> new Decisao.Passar());
        Jogador jogador2 = new JogadorAutomatizado("Jogador 2", (mao, contexto) -> new Decisao.Passar());
        List<Jogador> jogadores = new ArrayList<>(List.of(jogador1, jogador2));

        Baralho baralho = new Baralho();
        RegrasDeTesteQueTerminamAposUmaRodada regras = new RegrasDeTesteQueTerminamAposUmaRodada();
        Partida partida = new PartidaDeTeste(jogadores, baralho, regras);

        RegistradorDeEventos registrador = new RegistradorDeEventos();
        partida.adicionarOuvinte(registrador);

        partida.jogar();

        assertTrue(registrador.iniciada);
        assertTrue(registrador.finalizada);
        assertEquals(jogador1, registrador.vencedor);
    }

    /** Regras mínimas: a partida termina assim que todos já tiverem jogado uma vez. */
    private static class RegrasDeTesteQueTerminamAposUmaRodada implements RegrasDoJogo {
        private int turnosExecutados = 0;

        @Override
        public void distribuirCartasIniciais(List<Jogador> jogadores, Baralho baralho) {
            // Jogo de teste não distribui cartas.
        }

        @Override
        public void validarJogada(Decisao decisao, ContextoPartida contexto) {
            // Todas as decisões são válidas neste jogo de teste.
        }

        @Override
        public boolean partidaTerminou(List<Jogador> jogadores, ContextoPartida contexto) {
            return turnosExecutados >= jogadores.size();
        }

        @Override
        public Optional<Jogador> determinarVencedor(List<Jogador> jogadores) {
            return jogadores.isEmpty() ? Optional.empty() : Optional.of(jogadores.get(0));
        }

        void registrarTurno() {
            turnosExecutados++;
        }
    }

    /** Especialização mínima de Partida: cada turno apenas conta como executado. */
    private static class PartidaDeTeste extends Partida {
        private final RegrasDeTesteQueTerminamAposUmaRodada regrasDeTeste;

        PartidaDeTeste(List<Jogador> jogadores, Baralho baralho, RegrasDeTesteQueTerminamAposUmaRodada regras) {
            super(jogadores, baralho, regras);
            this.regrasDeTeste = regras;
        }

        @Override
        protected void executarTurno(Jogador jogador) {
            jogador.decidir(criarContexto());
            regrasDeTeste.registrarTurno();
        }
    }

    private static class RegistradorDeEventos implements com.cardframework.core.eventos.OuvintePartida {
        boolean iniciada = false;
        boolean finalizada = false;
        Jogador vencedor = null;

        @Override
        public void aoIniciarPartida(List<Jogador> jogadores) {
            iniciada = true;
        }

        @Override
        public void aoJogarCarta(Jogador jogador, Carta carta) {
            // não usado neste teste
        }

        @Override
        public void aoJogadaInvalida(Jogador jogador, String motivo) {
            // não usado neste teste
        }

        @Override
        public void aoFinalizarPartida(Jogador vencedor) {
            finalizada = true;
            this.vencedor = vencedor;
        }
    }
}
