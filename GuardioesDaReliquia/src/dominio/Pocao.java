package dominio;
/** Item que recupera vida. */
public class Pocao {
    private final String nome; private final int cura;
    public Pocao(String nome, int cura) {
        if(nome==null || nome.isBlank() || cura<=0) throw new IllegalArgumentException("Poção inválida.");
        this.nome=nome; this.cura=cura;
    }
    public void usar(Personagem jogador) { /* TODO: aplicar cura. */ }
    public String getNome(){return nome;} public int getCura(){return cura;}
}
