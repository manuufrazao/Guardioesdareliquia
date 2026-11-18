package dominio;
/** Inimigo do tipo Goblin. */
public class Goblin extends Inimigo {
    public Goblin() { super("Goblin", 55, 9); }
    @Override public void decidirAcao(Personagem jogador) {
        if (jogador == null || !jogador.estaVivo()) return;
        /* TODO: Ataque rápido. */
    }
}
