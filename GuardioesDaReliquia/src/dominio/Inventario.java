package dominio;
import java.util.*;
/** Inventário que pertence à partida. */
public class Inventario {
    private final int capacidade; private final List<Pocao> pocoes = new ArrayList<>();
    public Inventario(int capacidade) {
        if(capacidade<=0) throw new IllegalArgumentException("Capacidade inválida.");
        this.capacidade=capacidade;
    }
    public void adicionarPocao(Pocao pocao) { /* TODO: validar capacidade. */ }
    public void usarPocao(int indice, Personagem jogador) { /* TODO: validar estoque e consumir. */ }
    public List<Pocao> getPocoes(){return Collections.unmodifiableList(pocoes);}
}
