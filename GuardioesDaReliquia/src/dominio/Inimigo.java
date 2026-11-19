
package dominio;

import java.io.Serializable;

/** Classe base dos inimigos. */
public abstract class Inimigo implements Serializable {

    private static final long serialVersionUID = 1L;

    // Nome que identifica o inimigo.
    private final String nome;

    // Vida atual do inimigo.
    private int vida;

    // Armazena a vida máxima para calcular sua porcentagem de vida.
    private final int vidaMaxima;

    // Valor base de ataque do inimigo.
    private final int ataque;

    // Indica se o inimigo está protegido por uma postura defensiva.
    private boolean defendendo;

    public Inimigo(String nome, int vida, int ataque) {

        // Verifica se os dados recebidos no construtor são válidos.
        if (nome == null || nome.isBlank() || vida <= 0 || ataque <= 0) {
            throw new IllegalArgumentException("Inimigo invalido.");
        }

        this.nome = nome;
        this.vida = vida;

        // Guarda a vida inicial como vida máxima.
        this.vidaMaxima = vida;

        this.ataque = ataque;

        // Inicialmente, o inimigo não está defendendo.
        this.defendendo = false;
    }

    // Cada inimigo implementa sua própria estratégia de combate.
    public abstract void decidirAcao(Personagem jogador);

    public void receberDano(int dano) {

        // Impede que um valor negativo seja considerado dano.
        if (dano < 0) {
            throw new IllegalArgumentException("Dano invalido.");
        }

        // Verifica se o inimigo está em postura defensiva.
        if (defendendo) {

            // A defesa reduz o dano recebido pela metade.
            dano = dano / 2;

            // A defesa termina depois de receber esse dano.
            defendendo = false;
        }

        // Subtrai o dano sem permitir que a vida fique negativa.
        vida = Math.max(0, vida - dano);
    }

    public void atacar(Personagem jogador, int multiplicador) {

        // Só permite atacar se o inimigo e o jogador estiverem vivos.
        if (estaVivo() && jogador != null && jogador.estaVivo()) {

            // Calcula o dano multiplicando o ataque base pelo multiplicador.
            jogador.receberDano(ataque * multiplicador);
        }
    }

    protected void defender() {

        // Ativa a postura defensiva do inimigo.
        // Ela permanecerá ativa até o próximo dano recebido.
        defendendo = true;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}
