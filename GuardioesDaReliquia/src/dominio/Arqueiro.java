package dominio;
/** Classe jogável: Arqueiro. */
public class Arqueiro extends Personagem {
    public Arqueiro(String nome) { super(nome, 90, 18, 20); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public void usarHabilidadeEspecial() { /* TODO: Implementar habilidade de disparo preciso. */ }
}
