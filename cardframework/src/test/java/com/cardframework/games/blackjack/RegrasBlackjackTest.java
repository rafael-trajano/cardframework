package com.cardframework.games.blackjack;

import com.cardframework.core.Jogador;
import com.cardframework.core.JogadorAutomatizado;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegrasBlackjackTest {

    private Jogador criarJogador(String nome) {
        return new JogadorAutomatizado(nome, (mao, contexto) -> new com.cardframework.core.Decisao.Passar());
    }

    @Test
    void calcularPontuacaoSomaValoresSimples() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador = criarJogador("Jogador");
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.SETE));

        assertEquals(17, regras.calcularPontuacao(jogador));
    }

    @Test
    void calcularPontuacaoReduzAsDe11Para1QuandoEstouraria() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador = criarJogador("Jogador");
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.AS));
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.REI));
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.PAUS, ValorCarta.CINCO));

        // A(11) + K(10) + 5 = 26 -> reduz Ás para 1 -> 16
        assertEquals(16, regras.calcularPontuacao(jogador));
    }

    @Test
    void calcularPontuacaoComDoisAsesReduzApenasUmSeNecessario() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador = criarJogador("Jogador");
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.AS));
        jogador.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.AS));

        // A(11) + A(11) = 22 -> reduz um Ás -> 12
        assertEquals(12, regras.calcularPontuacao(jogador));
    }

    @Test
    void jogadorParouRetornaTrueSeMarcadoOuEstourado() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogadorQueParou = criarJogador("Parou");
        Jogador jogadorQueEstourou = criarJogador("Estourou");
        jogadorQueEstourou.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.REI));
        jogadorQueEstourou.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.DAMA));
        jogadorQueEstourou.getMao().adicionarCarta(new CartaBlackjack(Naipe.PAUS, ValorCarta.DOIS));

        regras.marcarComoParado(jogadorQueParou);

        assertTrue(regras.jogadorParou(jogadorQueParou));
        assertTrue(regras.jogadorParou(jogadorQueEstourou));
    }

    @Test
    void partidaTerminouApenasQuandoTodosPararam() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador1 = criarJogador("Jogador 1");
        Jogador jogador2 = criarJogador("Jogador 2");
        List<Jogador> jogadores = List.of(jogador1, jogador2);

        assertFalse(regras.partidaTerminou(jogadores, null));

        regras.marcarComoParado(jogador1);
        assertFalse(regras.partidaTerminou(jogadores, null));

        regras.marcarComoParado(jogador2);
        assertTrue(regras.partidaTerminou(jogadores, null));
    }

    @Test
    void determinarVencedorEscolheMaiorPontuacaoSemEstourar() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador1 = criarJogador("Jogador 1"); // 18
        jogador1.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogador1.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.OITO));

        Jogador jogador2 = criarJogador("Jogador 2"); // 20
        jogador2.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogador2.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.DEZ));

        Optional<Jogador> vencedor = regras.determinarVencedor(List.of(jogador1, jogador2));

        assertEquals(jogador2, vencedor.orElseThrow());
    }

    @Test
    void determinarVencedorIgnoraJogadoresQueEstouraram() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogadorEstourado = criarJogador("Estourado"); // 30
        jogadorEstourado.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogadorEstourado.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.DEZ));
        jogadorEstourado.getMao().adicionarCarta(new CartaBlackjack(Naipe.PAUS, ValorCarta.DEZ));

        Jogador jogadorValido = criarJogador("Válido"); // 15
        jogadorValido.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogadorValido.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.CINCO));

        Optional<Jogador> vencedor = regras.determinarVencedor(List.of(jogadorEstourado, jogadorValido));

        assertEquals(jogadorValido, vencedor.orElseThrow());
    }

    @Test
    void determinarVencedorRetornaVazioEmCasoDeEmpate() {
        RegrasBlackjack regras = new RegrasBlackjack();
        Jogador jogador1 = criarJogador("Jogador 1"); // 20
        jogador1.getMao().adicionarCarta(new CartaBlackjack(Naipe.COPAS, ValorCarta.DEZ));
        jogador1.getMao().adicionarCarta(new CartaBlackjack(Naipe.ESPADAS, ValorCarta.DEZ));

        Jogador jogador2 = criarJogador("Jogador 2"); // 20
        jogador2.getMao().adicionarCarta(new CartaBlackjack(Naipe.PAUS, ValorCarta.REI));
        jogador2.getMao().adicionarCarta(new CartaBlackjack(Naipe.OUROS, ValorCarta.DAMA));

        Optional<Jogador> vencedor = regras.determinarVencedor(List.of(jogador1, jogador2));

        assertTrue(vencedor.isEmpty());
    }
}
