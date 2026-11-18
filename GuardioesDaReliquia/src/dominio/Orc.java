package dominio;

/** Orc desfere um golpe pesado. */
public class Orc extends Inimigo {
    private static final long serialVersionUID = 1L;
    public Orc() { super("Orc", 75, 13); }
    @Override public void decidirAcao(Personagem jogador) { atacar(jogador, 2); }
}