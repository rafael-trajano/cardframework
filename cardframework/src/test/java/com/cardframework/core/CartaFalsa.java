package com.cardframework.core;

/**
 * Implementação mínima de {@link Carta} usada exclusivamente nos
 * testes do núcleo do framework, para não acoplar os testes de
 * {@code Baralho}/{@code MaoDeCartas} a nenhum jogo específico.
 */
class CartaFalsa extends Carta {

    private final String descricao;

    CartaFalsa(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }
}
