package com.cardframework.core;

/**
 * Representa um jogador participante de uma {@link Partida}.
 *
 * <p>É uma classe abstrata pois a forma como um jogador decide sua
 * jogada varia conforme o tipo de jogador: um {@code JogadorHumano} lê
 * a decisão do console, enquanto um {@code JogadorAutomatizado} delega
 * a decisão a uma {@link EstrategiaDecisao} (padrão Strategy). Isso
 * também caracteriza um dos <b>pontos de extensão</b> do framework:
 * novos tipos de jogador (ex.: um jogador controlado por rede) podem
 * ser adicionados sem alterar o núcleo.</p>
 */
public abstract class Jogador {

    private final String nome;
    private final MaoDeCartas mao;

    protected Jogador(String nome) {
        this.nome = nome;
        this.mao = new MaoDeCartas();
    }

    /**
     * Retorna o nome de exibição do jogador.
     *
     * @return nome do jogador
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a mão de cartas do jogador.
     *
     * @return a mão de cartas
     */
    public MaoDeCartas getMao() {
        return mao;
    }

    /**
     * Solicita ao jogador que decida sua próxima ação, dado o
     * contexto atual da partida. A forma como essa decisão é obtida
     * (entrada de console, algoritmo automatizado, etc.) é definida
     * pelas subclasses; a natureza da decisão em si (jogar uma carta,
     * comprar carta ou passar) é definida por {@link Decisao}.
     *
     * @param contexto informações relevantes da partida no momento da jogada
     * @return a decisão tomada pelo jogador
     */
    public abstract Decisao decidir(ContextoPartida contexto);
}
