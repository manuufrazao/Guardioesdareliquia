
package dominio;

import java.util.Random;

/** Chefe causa dano forte no ultimo encontro e adapta sua estratégia conforme sua vida. */
public class Chefe extends Inimigo {

    private static final long serialVersionUID = 1L;

    // Cria um gerador de números aleatórios para decidir as ações.
    private final Random random = new Random();

    public Chefe() {
        // Define o nome, a vida máxima e o ataque base do chefe.
        super("Guardiao Chefe", 110, 17);
    }

    @Override
    public void decidirAcao(Personagem jogador) {

        // Calcula a porcentagem de vida atual do chefe.
        double porcentagemVida = (double) getVida() / getVidaMaxima();

        // Sorteia um número inteiro entre 0 e 99.
        int chance = random.nextInt(100);

        // Verifica se o chefe está com 30% ou menos de vida.
        if (porcentagemVida <= 0.30) {

            // Com pouca vida, o chefe tem 60% de chance de defender.
            if (chance < 60) {
                defender();

            // Nos outros 40% dos casos, realiza um ataque pesado.
            } else {
                atacar(jogador, 2);
            }

        } else {

            // Com mais de 30% de vida, tem 70% de chance de atacar.
            if (chance < 70) {
                atacar(jogador, 2);

            // Nos outros 30% dos casos, assume postura defensiva.
            } else {
                defender();
            }
        }
    }
}
