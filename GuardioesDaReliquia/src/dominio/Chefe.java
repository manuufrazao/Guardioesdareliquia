package dominio;

/** Chefe causa dano forte no ultimo encontro. */
public class Chefe extends Inimigo {
    private static final long serialVersionUID = 1L;
    public Chefe() { super("Guardiao Chefe", 110, 17); }
    @Override public void decidirAcao(Personagem jogador) { atacar(jogador, 2); }
}