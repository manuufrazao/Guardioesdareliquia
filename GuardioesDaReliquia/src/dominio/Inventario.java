package dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Inventario pertencente a uma partida. */
public class Inventario implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int capacidade;
    private final List<Pocao> pocoes = new ArrayList<>();

    public Inventario(int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("Capacidade invalida.");
        this.capacidade = capacidade;
    }
    public void adicionarPocao(Pocao pocao) {
        if (pocao == null) throw new IllegalArgumentException("Pocao obrigatoria.");
        if (pocoes.size() >= capacidade) throw new IllegalStateException("Inventario cheio.");
        pocoes.add(pocao);
    }
    public void usarPocao(int indice, Personagem jogador) {
        if (indice < 0 || indice >= pocoes.size()) throw new IllegalStateException("Nao ha pocao nesse indice.");
        Pocao pocao = pocoes.get(indice);
        pocao.usar(jogador);
        pocoes.remove(indice);
    }
    public List<Pocao> getPocoes() { return Collections.unmodifiableList(pocoes); }
    public int getQuantidadePocoes() { return pocoes.size(); }
}