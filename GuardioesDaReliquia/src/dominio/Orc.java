package dominio;
/** Inimigo do tipo Orc. */
public class Orc extends Inimigo {
    public Orc() { super("Orc", 75, 13); }
    @Override public void decidirAcao(Personagem jogador) {
        if (jogador == null || !jogador.estaVivo()) return;
        /* TODO: Ataque pesado. */
    }
}
