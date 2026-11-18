
package dominio;

/**
 * Controla o estado e as regras de uma partida.
 * Responsável pelos turnos, combates, encontros,
 * inventário, vitória, derrota e pontuação.
 *
 * Não depende de componentes da interface Swing.
 */
public class Partida {

    private final Personagem jogador;
    private final Inventario inventario;
    private Inimigo inimigoAtual;

    private int encontro = 1;
    private int turno = 0;
    private int pontuacao = 0;

    private ResultadoPartida resultado = ResultadoPartida.EM_ANDAMENTO;

    /**
     * Cria uma nova partida e inicializa o primeiro inimigo.
     *
     * @param jogador personagem escolhido pelo jogador
     * @throws IllegalArgumentException se o jogador for nulo
     */
    public Partida(Personagem jogador) {

        if (jogador == null) {
            throw new IllegalArgumentException("Jogador obrigatório.");
        }

        this.jogador = jogador;
        this.inventario = new Inventario(10);

        // O jogador começa com duas poções.
        inventario.adicionarPocao(new Pocao("Poção de cura", 30));
        inventario.adicionarPocao(new Pocao("Poção de cura", 30));

        // Primeiro encontro começa com o Goblin.
        this.inimigoAtual = new Goblin();
    }

    /**
     * Verifica se a partida ainda está em andamento.
     */
    private void verificarPartidaAtiva() {

        if (resultado != ResultadoPartida.EM_ANDAMENTO) {
            throw new IllegalStateException(
                "A partida já foi encerrada."
            );
        }

        if (!jogador.estaVivo()) {
            finalizar(ResultadoPartida.DERROTA);
            throw new IllegalStateException(
                "O personagem está derrotado."
            );
        }

        if (inimigoAtual == null || !inimigoAtual.estaVivo()) {
            throw new IllegalStateException(
                "Não existe inimigo disponível. Avance o encontro."
            );
        }
    }

    /**
     * Executa um ataque do jogador.
     *
     * @throws IllegalStateException se a ação não puder ser realizada
     */
    public void atacar() {

        verificarPartidaAtiva();

        // Calcula o dano do personagem.
        int dano = Math.max(0, jogador.calcularDano());

        // Aplica o dano no inimigo.
        inimigoAtual.receberDano(dano);

        // Resolve o restante do turno.
        concluirAcao();
    }

    /**
     * Ativa a defesa e permite a resposta do inimigo.
     *
     * @throws IllegalStateException se a partida estiver encerrada
     */
    public void defender() {

        verificarPartidaAtiva();

        // Ativa a defesa do personagem.
        jogador.defender();

        // O inimigo realiza sua ação.
        concluirAcao();
    }

    /**
     * Executa a habilidade especial do personagem.
     * O comportamento é definido pela subclasse concreta.
     *
     * @throws IllegalStateException se a partida estiver encerrada
     */
    public void usarHabilidade() {

        verificarPartidaAtiva();

        /*
         * Polimorfismo:
         * Guerreiro, Arqueiro e Mago executam
         * suas próprias implementações.
         *
         * A subclasse deve validar o recurso antes de gastá-lo.
         */
        jogador.usarHabilidadeEspecial();

        /*
         * A habilidade é seguida pela aplicação do dano
         * calculado pelo personagem.
         */
        int dano = Math.max(0, jogador.calcularDano());

        inimigoAtual.receberDano(dano);

        concluirAcao();
    }

    /**
     * Consome uma poção do inventário.
     *
     * @param indice posição da poção na lista
     * @throws IllegalArgumentException se o índice for inválido
     * @throws IllegalStateException se a partida estiver encerrada
     */
    public void usarPocao(int indice) {

        verificarPartidaAtiva();

        if (indice < 0 || indice >= inventario.getPocoes().size()) {
            throw new IllegalArgumentException(
                "Poção não encontrada no inventário."
            );
        }

        // Consome a poção e recupera a vida.
        inventario.usarPocao(indice, jogador);

        // O inimigo responde ao uso da poção.
        concluirAcao();
    }

    /**
     * Executa a resposta automática do inimigo e
     * contabiliza o turno completo.
     */
    private void concluirAcao() {

        // O inimigo só ataca se continuar vivo.
        if (inimigoAtual.estaVivo() && jogador.estaVivo()) {
            inimigoAtual.decidirAcao(jogador);
        }

        // Conta a ação válida do jogador.
        turno++;

        // Verifica se o jogador foi derrotado.
        if (!jogador.estaVivo()) {
            finalizar(ResultadoPartida.DERROTA);
            return;
        }

        // Verifica se o terceiro encontro foi vencido.
        if (encontro == 3 && !inimigoAtual.estaVivo()) {
            finalizar(ResultadoPartida.VITORIA);
        }
    }

    /**
     * Avança para o próximo encontro.
     * Mantém a vida, energia e inventário do jogador.
     *
     * @throws IllegalStateException se não for possível avançar
     */
    public void avancarEncontro() {

        verificarPartidaAtiva();

        if (inimigoAtual.estaVivo()) {
            throw new IllegalStateException(
                "Derrote o inimigo antes de avançar."
            );
        }

        if (encontro >= 3) {
            throw new IllegalStateException(
                "Todos os encontros já foram concluídos."
            );
        }

        encontro++;

        // Cria o inimigo correspondente ao encontro.
        switch (encontro) {

            case 2:
                inimigoAtual = new Orc();
                break;

            case 3:
                inimigoAtual = new Chefe();
                break;

            default:
                throw new IllegalStateException(
                    "Encontro inválido."
                );
        }
    }

    /**
     * Encerra a partida e calcula a pontuação.
     *
     * Fórmula:
     * Vitória = 1000 + (vida restante * 2) - (turnos * 10).
     * Derrota = 0 pontos.
     *
     * A pontuação nunca será negativa.
     *
     * @param resultado resultado final da partida
     * @throws IllegalArgumentException se o resultado for inválido
     * @throws IllegalStateException se a partida já estiver encerrada
     */
    public void finalizar(ResultadoPartida resultado) {

        if (this.resultado != ResultadoPartida.EM_ANDAMENTO) {
            throw new IllegalStateException(
                "A partida já foi finalizada."
            );
        }

        if (resultado == null ||
            resultado == ResultadoPartida.EM_ANDAMENTO) {

            throw new IllegalArgumentException(
                "Resultado final inválido."
            );
        }

        if (resultado == ResultadoPartida.DERROTA &&
            jogador.estaVivo()) {

            throw new IllegalStateException(
                "O jogador ainda está vivo."
            );
        }

        if (resultado == ResultadoPartida.VITORIA &&
            (encontro != 3 || inimigoAtual == null ||
             inimigoAtual.estaVivo())) {

            throw new IllegalStateException(
                "O terceiro encontro ainda não foi vencido."
            );
        }

        this.resultado = resultado;

        if (resultado == ResultadoPartida.VITORIA) {

            pontuacao = 1000
                    + (jogador.getVida() * 2)
                    - (turno * 10);

        } else {

            pontuacao = 0;
        }

        // Garante que a pontuação nunca seja negativa.
        pontuacao = Math.max(0, pontuacao);
    }

    // GETTERS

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
