package dominio;

import java.io.Serializable;

/** Pocao que recupera vida. */
public class Pocao implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nome;
    private final int cura;
    public Pocao(String nome, int cura) {
        if (nome == null || nome.isBlank() || cura <= 0) throw new IllegalArgumentException("Pocao invalida.");
        this.nome = nome; this.cura = cura;
    }
    public void usar(Personagem jogador) {
        if (jogador == null || !jogador.estaVivo()) throw new IllegalStateException("Nao e possivel usar a pocao.");
        jogador.curar(cura);
    }
    public String getNome() { return nome; }
    public int getCura() { return cura; }
}