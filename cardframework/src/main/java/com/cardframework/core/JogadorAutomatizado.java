package com.cardframework.core;

/**
 * Jogador controlado automaticamente pelo sistema, cuja jogada é
 * decidida por uma {@link EstrategiaDecisao} injetada (padrão
 * Strategy). Permite compor diferentes níveis de "inteligência" sem
 * criar uma subclasse de jogador para cada comportamento.
 */
public class JogadorAutomatizado extends Jogador {

    private final EstrategiaDecisao estrategia;

    public JogadorAutomatizado(String nome, EstrategiaDecisao estrategia) {
        super(nome);
        this.estrategia = estrategia;
    }

    @Override
    public Decisao decidir(ContextoPartida contexto) {
        return estrategia.escolherJogada(getMao(), contexto);
    }
}
