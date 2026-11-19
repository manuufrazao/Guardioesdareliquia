
package dominio;

import java.util.Random;

/** Orc desfere golpes pesados, mas também pode assumir postura defensiva. */
public class Orc extends Inimigo {

    private static final long serialVersionUID = 1L;

    // Objeto responsável por gerar números aleatórios.
    private final Random random = new Random();

    public Orc() {
        // Define o nome, a vida máxima e o ataque base do Orc.
        super("Orc", 75, 13);
    }

    @Override
    public void decidirAcao(Personagem jogador) {

        // nextInt(100) sorteia um número inteiro de 0 até 99.
        int chance = random.nextInt(100);

        // Números de 0 até 69 representam 70% de chance.
        if (chance < 70) {

            // O Orc realiza um ataque pesado.
            atacar(jogador, 2);

        } else {

            // Números de 70 até 99 representam 30% de chance.
            // O Orc assume uma postura defensiva.
            defender();
        }
    }
}
