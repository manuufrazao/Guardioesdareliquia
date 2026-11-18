package dominio;

/** Guerreiro: resistente e causa dano dobrado com a furia. */
public class Guerreiro extends Personagem {
    private static final long serialVersionUID = 1L;
    public Guerreiro(String nome) { super(nome, 120, 15, 30); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public int usarHabilidadeEspecial() {
        gastarRecurso(10);
        return getAtaqueBase() * 2;
    }
}