package com.cardframework.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa a mão de cartas de um {@link Jogador}: o conjunto de cartas
 * que ele possui em um dado momento da partida.
 *
 * <p>Assim como {@link Baralho}, encapsula a coleção interna e expõe
 * apenas operações controladas. O método {@link #getCartas()} retorna
 * uma cópia imutável, de forma que código externo não possa alterar a
 * mão diretamente, preservando a integridade do estado do jogador
 * (informação especialista / GRASP).</p>
 */
public class MaoDeCartas {

    private final List<Carta> cartas;

    public MaoDeCartas() {
        this.cartas = new ArrayList<>();
    }

    /**
     * Adiciona uma carta à mão.
     *
     * @param carta carta a ser adicionada
     */
    public void adicionarCarta(Carta carta) {
        cartas.add(carta);
    }

    /**
     * Remove uma carta específica da mão.
     *
     * @param carta carta a ser removida
     * @return {@code true} se a carta estava na mão e foi removida
     */
    public boolean removerCarta(Carta carta) {
        return cartas.remove(carta);
    }

    /**
     * Retorna uma visão somente-leitura das cartas atualmente na mão.
     *
     * @return lista imutável de cartas
     */
    public List<Carta> getCartas() {
        return Collections.unmodifiableList(cartas);
    }

    /**
     * Verifica se a mão está vazia.
     *
     * @return {@code true} se não houver cartas na mão
     */
    public boolean estaVazia() {
        return cartas.isEmpty();
    }

    /**
     * Retorna a quantidade de cartas na mão.
     *
     * @return número de cartas
     */
    public int quantidadeCartas() {
        return cartas.size();
    }
}
