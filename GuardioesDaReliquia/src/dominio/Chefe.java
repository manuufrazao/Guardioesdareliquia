package dominio;
/** Inimigo do tipo Chefe. */
public class Chefe extends Inimigo {
    public Chefe() { super("Chefe", 110, 17); }
    @Override public void decidirAcao(Personagem jogador) {
        if (jogador == null || !jogador.estaVivo()) return;
        /* TODO: Ação especial conforme a fase. */
    }
}
