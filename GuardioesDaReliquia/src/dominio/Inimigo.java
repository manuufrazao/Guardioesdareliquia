package dominio;

import java.io.Serializable;

/** Classe base dos inimigos. */
public abstract class Inimigo implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nome;
    private int vida;
    private final int ataque;

    public Inimigo(String nome, int vida, int ataque) {
        if (nome == null || nome.isBlank() || vida <= 0 || ataque <= 0)
            throw new IllegalArgumentException("Inimigo invalido.");
        this.nome = nome; this.vida = vida; this.ataque = ataque;
    }

    public abstract void decidirAcao(Personagem jogador);

    public void receberDano(int dano) {
        if (dano < 0) throw new IllegalArgumentException("Dano invalido.");
        vida = Math.max(0, vida - dano);
    }

    public void atacar(Personagem jogador, int multiplicador) {
        if (estaVivo() && jogador != null && jogador.estaVivo())
            jogador.receberDano(ataque * multiplicador);
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public boolean estaVivo() { return vida > 0; }
}