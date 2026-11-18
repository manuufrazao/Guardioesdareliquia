package dominio;
/** Classe abstrata base dos personagens do jogador. */
public abstract class Personagem {
    private final String nome;
    private int vida;
    private final int vidaMaxima;
    private final int ataqueBase;
    private int recurso;
    private final int recursoMaximo;
    private boolean defendendo;

    public Personagem(String nome, int vidaMaxima, int ataqueBase, int recursoMaximo) {
        if (nome == null || nome.isBlank() || vidaMaxima <= 0 || ataqueBase < 0 || recursoMaximo < 0)
            throw new IllegalArgumentException("Dados inválidos.");
        this.nome = nome; this.vida = vidaMaxima; this.vidaMaxima = vidaMaxima;
        this.ataqueBase = ataqueBase; this.recurso = recursoMaximo; this.recursoMaximo = recursoMaximo;
    }
    public abstract int calcularDano();
    public abstract void usarHabilidadeEspecial();
    public void receberDano(int dano) { /* TODO: aplicar defesa e limitar vida a zero. */ }
    public void curar(int quantidade) { /* TODO: não ultrapassar vida máxima. */ }
    public void defender() { defendendo = true; }
    protected void gastarRecurso(int quantidade) { /* TODO: validar e descontar recurso. */ }
    public String getNome(){return nome;} public int getVida(){return vida;}
    public int getVidaMaxima(){return vidaMaxima;} public int getAtaqueBase(){return ataqueBase;}
    public int getRecurso(){return recurso;} public int getRecursoMaximo(){return recursoMaximo;}
    public boolean isDefendendo(){return defendendo;} public boolean estaVivo(){return vida > 0;}
}
