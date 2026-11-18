package dominio;
/** Classe jogável: Guerreiro. */
public class Guerreiro extends Personagem {
    public Guerreiro(String nome) { super(nome, 120, 15, 30); }
    @Override public int calcularDano() { return getAtaqueBase(); }
    @Override public void usarHabilidadeEspecial() { /* TODO: Implementar habilidade de fúria. */ }
}
