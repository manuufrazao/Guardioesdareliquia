package dominio;
/** Classe jogável: Mago. */
public class Mago extends Personagem {
    public Mago(String nome) { super(nome, 80, 12, 60); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public void usarHabilidadeEspecial() { /* TODO: Implementar habilidade mágica e gasto de mana. */ }
}
