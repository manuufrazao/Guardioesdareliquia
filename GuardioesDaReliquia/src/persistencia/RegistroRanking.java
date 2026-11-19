
package persistencia;

import java.io.Serializable;

/** Representa o resultado de uma partida no ranking. */
public class RegistroRanking implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nome;
    private final String classe;
    private final String resultado;
    private final int pontuacao;

    public RegistroRanking(String nome, String classe, int pontuacao, String resultado) {

        // Verifica se os dados recebidos são válidos.
        if (nome == null || nome.isBlank()
                || classe == null || classe.isBlank()
                || resultado == null || resultado.isBlank()
                || pontuacao < 0) {

            throw new IllegalArgumentException("Registro invalido.");
        }

        this.nome = nome;
        this.classe = classe;
        this.pontuacao = pontuacao;
        this.resultado = resultado;
    }

    public String getNome() {
        return nome;
    }

    public String getClasse() {
        return classe;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public String getResultado() {
        return resultado;
    }
}
