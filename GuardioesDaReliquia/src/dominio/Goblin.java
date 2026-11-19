
package dominio;

/** Goblin ataca rapidamente, mas causa pouco dano. */
public class Goblin extends Inimigo {

    // Identificador utilizado na serialização do objeto.
    private static final long serialVersionUID = 1L;

    public Goblin() {
        // Define o nome, a vida máxima (55) e o ataque base (9).
        super("Goblin", 55, 9);
    }

    @Override
    public void decidirAcao(Personagem jogador) {

        // O Goblin sempre realiza um ataque simples.
        // O multiplicador 1 representa o dano normal do inimigo.
        atacar(jogador, 1);
    }
}
