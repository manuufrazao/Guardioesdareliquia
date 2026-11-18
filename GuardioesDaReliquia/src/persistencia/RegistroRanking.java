package persistencia;
public class RegistroRanking {
    private final String nome, classe, resultado; private final int pontuacao;
    public RegistroRanking(String nome,String classe,int pontuacao,String resultado) {
        this.nome=nome; this.classe=classe; this.pontuacao=pontuacao; this.resultado=resultado;
    }
    public String getNome(){return nome;} public String getClasse(){return classe;}
    public int getPontuacao(){return pontuacao;} public String getResultado(){return resultado;}
}
