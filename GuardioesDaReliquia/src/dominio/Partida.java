package dominio;

import java.io.Serializable;

/** Regras e estado da partida, sem depender da interface grafica. */
public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Personagem jogador;
    private final Inventario inventario;
    private Inimigo inimigoAtual;
    private int encontro = 1;
    private int turno = 0;
    private int pontuacao = 0;
    private ResultadoPartida resultado = ResultadoPartida.EM_ANDAMENTO;

    public Partida(Personagem jogador) {
        if (jogador == null) throw new IllegalArgumentException("Jogador obrigatorio.");
        this.jogador = jogador;
        inventario = new Inventario(10);
        inventario.adicionarPocao(new Pocao("Pocao de cura", 30));
        inventario.adicionarPocao(new Pocao("Pocao de cura", 30));
        inimigoAtual = criarInimigo(1);
    }

    private Inimigo criarInimigo(int numero) {
        if (numero == 1) return new Goblin();
        if (numero == 2) return new Orc();
        return new Chefe();
    }

    private void validarPartida() {
        if (resultado != ResultadoPartida.EM_ANDAMENTO)
            throw new AcaoInvalidaException("A partida ja terminou.");
        if (!jogador.estaVivo()) throw new AcaoInvalidaException("O jogador foi derrotado.");
    }

    private void resolverTurno() {
        turno++;
        if (!inimigoAtual.estaVivo()) {
            pontuacao += 100 * encontro;
            if (encontro == 3) finalizar(ResultadoPartida.VITORIA);
            return;
        }
        inimigoAtual.decidirAcao(jogador);
        if (!jogador.estaVivo()) finalizar(ResultadoPartida.DERROTA);
    }

    public void atacar() {
        validarPartida();
        int dano = jogador.calcularDano();
        if (jogador instanceof Guerreiro) dano += ((Guerreiro) jogador).consumirBonus();
        inimigoAtual.receberDano(dano);
        resolverTurno();
    }

    public void defender() {
        validarPartida();
        jogador.defender();
        resolverTurno();
    }

    public void usarHabilidade() {
        validarPartida();
        // O Java escolhe a habilidade da classe real do personagem (polimorfismo).
        int dano = jogador.usarHabilidadeEspecial();
        inimigoAtual.receberDano(dano);
        resolverTurno();
    }

    public void usarPocao(int indice) {
        validarPartida();
        inventario.usarPocao(indice, jogador);
        resolverTurno();
    }

    public void avancarEncontro() {
        if (resultado != ResultadoPartida.EM_ANDAMENTO || inimigoAtual.estaVivo())
            throw new AcaoInvalidaException("Ainda nao e possivel avancar.");
        if (encontro >= 3) throw new AcaoInvalidaException("A partida ja chegou ao ultimo encontro.");
        encontro++;
        inimigoAtual = criarInimigo(encontro);
    }

    public void finalizar(ResultadoPartida novoResultado) {
        if (novoResultado == null || novoResultado == ResultadoPartida.EM_ANDAMENTO)
            throw new IllegalArgumentException("Resultado final invalido.");
        resultado = novoResultado;
        if (novoResultado == ResultadoPartida.VITORIA) pontuacao += 500;
        pontuacao = Math.max(0, pontuacao + jogador.getVida());
    }

    public Personagem getJogador() { return jogador; }
    public Inventario getInventario() { return inventario; }
    public Inimigo getInimigoAtual() { return inimigoAtual; }
    public int getEncontro() { return encontro; }
    public int getTurno() { return turno; }
    public int getPontuacao() { return pontuacao; }
    public ResultadoPartida getResultado() { return resultado; }
}