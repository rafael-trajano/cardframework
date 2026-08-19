package com.cardframework.core;

import com.cardframework.core.excecoes.BaralhoVazioException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa um baralho (monte) de cartas.
 *
 * <p>Encapsula uma coleção interna de {@link Carta}, expondo apenas
 * operações controladas ({@link #embaralhar()}, {@link #puxarCarta()},
 * {@link #adicionarCarta(Carta)}, {@link #estaVazio()}). A lista interna
 * nunca é exposta diretamente, atendendo ao princípio de encapsulamento
 * de coleções internas.</p>
 *
 * <p>Esta classe é reutilizável por qualquer jogo: a forma como as cartas
 * são criadas e inseridas no baralho fica a cargo de cada jogo concreto
 * (tipicamente através de uma fábrica de baralhos), mas a manipulação do
 * monte (embaralhar, puxar, verificar se está vazio) é comum a todos.</p>
 */
public class Baralho {

    private final List<Carta> cartas;

    /**
     * Cria um baralho vazio. Cartas devem ser adicionadas posteriormente
     * via {@link #adicionarCarta(Carta)}.
     */
    public Baralho() {
        this.cartas = new ArrayList<>();
    }

    /**
     * Cria um baralho a partir de uma coleção inicial de cartas.
     *
     * @param cartasIniciais lista de cartas que compõem o baralho
     */
    public Baralho(List<Carta> cartasIniciais) {
        this.cartas = new ArrayList<>(cartasIniciais);
    }

    /**
     * Adiciona uma carta ao topo do baralho.
     *
     * @param carta a carta a ser adicionada
     */
    public void adicionarCarta(Carta carta) {
        cartas.add(carta);
    }

    /**
     * Embaralha aleatoriamente a ordem das cartas do baralho.
     */
    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    /**
     * Remove e retorna a carta do topo do baralho.
     *
     * @return a carta retirada do topo
     * @throws BaralhoVazioException se não houver cartas restantes
     */
    public Carta puxarCarta() throws BaralhoVazioException {
        if (estaVazio()) {
            throw new BaralhoVazioException("Não é possível puxar carta: o baralho está vazio.");
        }
        return cartas.remove(cartas.size() - 1);
    }

    /**
     * Verifica se o baralho não possui mais cartas.
     *
     * @return {@code true} se o baralho estiver vazio
     */
    public boolean estaVazio() {
        return cartas.isEmpty();
    }

    /**
     * Retorna a quantidade de cartas restantes no baralho.
     *
     * @return número de cartas
     */
    public int quantidadeCartas() {
        return cartas.size();
    }
}
