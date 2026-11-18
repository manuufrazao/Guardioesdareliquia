package dominio;
/** Classe abstrata dos inimigos. */
public abstract class Inimigo {
    private final String nome; private int vida; private final int ataque;
    public Inimigo(String nome, int vida, int ataque) {
        if (nome == null || nome.isBlank() || vida <= 0 || ataque < 0)
            throw new IllegalArgumentException("Inimigo inválido.");
        this.nome=nome; this.vida=vida; this.ataque=ataque;
    }
    public abstract void decidirAcao(Personagem jogador);
    public void receberDano(int dano) { /* TODO: reduzir vida sem ficar negativa. */ }
    public String getNome(){return nome;} public int getVida(){return vida;}
    public int getAtaque(){return ataque;} public boolean estaVivo(){return vida>0;}
}
