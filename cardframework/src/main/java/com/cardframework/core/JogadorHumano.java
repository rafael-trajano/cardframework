package com.cardframework.core;

/**
 * Jogador controlado por uma pessoa. A leitura da jogada é delegada a
 * uma implementação de {@link EntradaJogador}, o que desacopla esta
 * classe do mecanismo concreto de entrada (console, testes, etc.).
 */
public class JogadorHumano extends Jogador {

    private final EntradaJogador entrada;

    public JogadorHumano(String nome, EntradaJogador entrada) {
        super(nome);
        this.entrada = entrada;
    }

    @Override
    public Decisao decidir(ContextoPartida contexto) {
        return entrada.lerDecisao(getMao(), contexto);
    }
}
