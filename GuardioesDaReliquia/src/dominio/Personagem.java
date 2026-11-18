package dominio;

import java.io.Serializable;

/** Classe base dos tres personagens jogaveis. */
public abstract class Personagem implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nome;
    private int vida;
    private final int vidaMaxima;
    private final int ataqueBase;
    private int recurso;
    private final int recursoMaximo;
    private boolean defendendo;

    public Personagem(String nome, int vidaMaxima, int ataqueBase, int recursoMaximo) {
        if (nome == null || nome.isBlank() || vidaMaxima <= 0 || ataqueBase <= 0 || recursoMaximo < 0)
            throw new IllegalArgumentException("Dados do personagem invalidos.");
        this.nome = nome;
        this.vida = vidaMaxima;
        this.vidaMaxima = vidaMaxima;
        this.ataqueBase = ataqueBase;
        this.recurso = recursoMaximo;
        this.recursoMaximo = recursoMaximo;
    }

    public abstract int calcularDano();
    public abstract int usarHabilidadeEspecial();

    public void receberDano(int dano) {
        if (dano < 0) throw new IllegalArgumentException("Dano nao pode ser negativo.");
        int danoFinal = defendendo ? (dano + 1) / 2 : dano;
        defendendo = false;
        vida = Math.max(0, vida - danoFinal);
    }

    public void curar(int quantidade) {
        if (quantidade < 0) throw new IllegalArgumentException("Cura invalida.");
        if (estaVivo()) vida = Math.min(vidaMaxima, vida + quantidade);
    }

    public void defender() {
        if (!estaVivo()) throw new IllegalStateException("Personagem derrotado nao pode agir.");
        defendendo = true;
    }

    protected void gastarRecurso(int quantidade) {
        if (quantidade < 0) throw new IllegalArgumentException("Quantidade invalida.");
        if (recurso < quantidade) throw new RecursoInsuficienteException("Recurso insuficiente.");
        recurso -= quantidade;
    }

    protected void recuperarRecurso(int quantidade) {
        recurso = Math.min(recursoMaximo, recurso + Math.max(0, quantidade));
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getAtaqueBase() { return ataqueBase; }
    public int getRecurso() { return recurso; }
    public int getRecursoMaximo() { return recursoMaximo; }
    public boolean isDefendendo() { return defendendo; }
    public boolean estaVivo() { return vida > 0; }
    public String getClasse() { return getClass().getSimpleName(); }
}