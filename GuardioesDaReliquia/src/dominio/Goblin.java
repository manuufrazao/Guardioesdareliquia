package dominio;

/** Goblin ataca rapidamente, mas causa pouco dano. */
public class Goblin extends Inimigo {
    private static final long serialVersionUID = 1L;
    public Goblin() { super("Goblin", 55, 9); }
    @Override public void decidirAcao(Personagem jogador) { atacar(jogador, 1); }
}