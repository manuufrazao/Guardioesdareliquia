package dominio;

/** Arqueiro: dispara uma flecha precisa que causa dano dobrado. */
public class Arqueiro extends Personagem {
    private static final long serialVersionUID = 1L;
    public Arqueiro(String nome) { super(nome, 90, 18, 20); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public int usarHabilidadeEspecial() {
        gastarRecurso(8);
        return getAtaqueBase() * 2;
    }
}