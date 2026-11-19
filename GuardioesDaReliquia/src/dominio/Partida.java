
package dominio;

import java.io.Serializable;

/** Regras e estado da partida, sem depender da interface grafica. */
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;

    // Personagem controlado pelo jogador.
    private final Personagem jogador;

    // Inventario que armazena as pocoes da partida.
    private final Inventario inventario;

    // Inimigo que esta sendo enfrentado no momento.
    private Inimigo inimigoAtual;

    // Numero do encontro atual.
    private int encontro = 1;

    // Contador de turnos da partida.
    private int turno = 0;

    // Pontuacao acumulada durante a partida.
    private int pontuacao = 0;

    // Resultado atual da partida.
    private ResultadoPartida resultado = ResultadoPartida.EM_ANDAMENTO;

    public Partida(Personagem jogador) {
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador obrigatorio.");
        }

        this.jogador = jogador;

        // Cria um inventario com capacidade para 10 itens.
        inventario = new Inventario(10);

        // Adiciona duas pocoes de cura ao inventario inicial.
        inventario.adicionarPocao(new Pocao("Pocao de cura", 30));
        inventario.adicionarPocao(new Pocao("Pocao de cura", 30));

        // Inicia a partida com o primeiro inimigo.
        inimigoAtual = criarInimigo(1);
    }

    // Cria o inimigo correspondente ao numero do encontro.
    private Inimigo criarInimigo(int numero) {
        if (numero == 1) {
            return new Goblin();
        }

        if (numero == 2) {
            return new Orc();
        }

        return new Chefe();
    }

    // Verifica se a partida permite a realizacao de uma acao.
    private void validarPartida() {
        if (resultado != ResultadoPartida.EM_ANDAMENTO) {
            throw new AcaoInvalidaException("A partida ja terminou.");
        }

        if (!jogador.estaVivo()) {
            throw new AcaoInvalidaException("O jogador foi derrotado.");
        }
    }

    // Controla o encerramento do turno e a resposta do inimigo.
    private void resolverTurno() {
        turno++;

        // Verifica se o inimigo foi derrotado.
        if (!inimigoAtual.estaVivo()) {
            pontuacao += 100 * encontro;

            // A vitoria e confirmada ao derrotar o chefe.
            if (encontro == 3) {
                finalizar(ResultadoPartida.VITORIA);
            }

            return;
        }

        // O inimigo executa sua acao depois do jogador.
        inimigoAtual.decidirAcao(jogador);

        // Verifica se o jogador foi derrotado.
        if (!jogador.estaVivo()) {
            finalizar(ResultadoPartida.DERROTA);
        }
    }

    // Executa o ataque normal do jogador.
    public void atacar() {
        validarPartida();

        // Calcula o dano normal do personagem.
        int dano = jogador.calcularDano();

        // Aplica o dano ao inimigo uma unica vez.
        inimigoAtual.receberDano(dano);

        // Resolve a resposta do inimigo.
        resolverTurno();
    }

    // Coloca o jogador em postura defensiva.
    public void defender() {
        validarPartida();

        jogador.defender();

        resolverTurno();
    }

    // Executa a habilidade especial do personagem.
    public void usarHabilidade() {
        validarPartida();

        // O polimorfismo executa a habilidade da classe real do personagem.
        int dano = jogador.usarHabilidadeEspecial();

        // Aplica o dano causado pela habilidade especial.
        inimigoAtual.receberDano(dano);

        resolverTurno();
    }

    // Utiliza uma pocao do inventario.
    public void usarPocao(int indice) {
        validarPartida();

        inventario.usarPocao(indice, jogador);

        resolverTurno();
    }

    // Avanca para o proximo encontro depois de derrotar o inimigo atual.
    public void avancarEncontro() {
        if (resultado != ResultadoPartida.EM_ANDAMENTO || inimigoAtual.estaVivo()) {
            throw new AcaoInvalidaException("Ainda nao e possivel avancar.");
        }

        if (encontro >= 3) {
            throw new AcaoInvalidaException("A partida ja chegou ao ultimo encontro.");
        }

        encontro++;

        // Cria o proximo inimigo.
        inimigoAtual = criarInimigo(encontro);
    }

    // Finaliza a partida e calcula a pontuacao final.
    public void finalizar(ResultadoPartida novoResultado) {
        if (novoResultado == null || novoResultado == ResultadoPartida.EM_ANDAMENTO) {
            throw new IllegalArgumentException("Resultado final invalido.");
        }

        resultado = novoResultado;

        // Adiciona bonus de pontuacao em caso de vitoria.
        if (novoResultado == ResultadoPartida.VITORIA) {
            pontuacao += 500;
        }

        // Adiciona a vida restante do jogador a pontuacao.
        pontuacao = Math.max(0, pontuacao + jogador.getVida());
    }

    // Metodos de acesso ao estado da partida.
    public Personagem getJogador() {
        return jogador;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Inimigo getInimigoAtual() {
        return inimigoAtual;
    }

    public int getEncontro() {
        return encontro;
    }

    public int getTurno() {
        return turno;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public ResultadoPartida getResultado() {
        return resultado;
    }
}
