package dominio;

/** Mago: lanca uma magia que causa dano triplo. */
public class Mago extends Personagem {
    private static final long serialVersionUID = 1L;
    public Mago(String nome) { super(nome, 80, 12, 60); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public int usarHabilidadeEspecial() {
        gastarRecurso(15);
        return getAtaqueBase() * 3;
    }
}