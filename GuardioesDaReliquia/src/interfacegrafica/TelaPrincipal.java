package interfacegrafica;

import dominio.*;
import persistencia.*;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.io.IOException;
import java.util.List;

/** Interface Swing e ligacao dos botoes com as regras da partida. */
public class TelaPrincipal extends JFrame {
    private Partida partida;
    private final JLabel jogador = new JLabel("Jogador: -");
    private final JLabel vida = new JLabel("Vida: -");
    private final JLabel recurso = new JLabel("Recurso: -");
    private final JLabel inimigo = new JLabel("Inimigo: -");
    private final JLabel encontroTurno = new JLabel("Encontro: - | Turno: -");
    private final JLabel pocoes = new JLabel("Pocoes: -");
    private final JTextArea historico = new JTextArea();
    private final JButton atacar = new JButton("Atacar");
    private final JButton defender = new JButton("Defender");
    private final JButton habilidade = new JButton("Habilidade");
    private final JButton pocao = new JButton("Usar pocao");
    private final Path pasta = Paths.get(System.getProperty("user.home"), "GuardioesDaReliquia");
    private final Path arquivoPartida = pasta.resolve("partida.gr");
    private final Path arquivoRanking = pasta.resolve("ranking.gr");
    private final RepositorioPartidaArquivo repositorio = new RepositorioPartidaArquivo();
    private final RepositorioRanking ranking = new RepositorioRanking();

    public TelaPrincipal() {
        super("Guardioes da Reliquia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        montarTela();
        novaPartida();
    }

    private void montarTela() {
        setLayout(new BorderLayout(8, 8));
        JPanel topo = new JPanel(new GridLayout(2, 3, 8, 8));
        topo.add(jogador); topo.add(vida); topo.add(recurso);
        topo.add(inimigo); topo.add(encontroTurno); topo.add(pocoes);
        historico.setEditable(false);
        historico.setLineWrap(true);
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(historico), BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout());
        botoes.add(atacar); botoes.add(defender); botoes.add(habilidade); botoes.add(pocao);
        JButton novo = new JButton("Nova partida");
        JButton salvar = new JButton("Salvar");
        JButton carregar = new JButton("Carregar");
        JButton rankingBotao = new JButton("Ranking");
        JButton avancar = new JButton("Proximo encontro");
        botoes.add(avancar); botoes.add(novo); botoes.add(salvar); botoes.add(carregar); botoes.add(rankingBotao);
        add(botoes, BorderLayout.SOUTH);

        atacar.addActionListener(e -> executar(() -> partida.atacar(), "Voce atacou."));
        defender.addActionListener(e -> executar(() -> partida.defender(), "Voce se defendeu."));
        habilidade.addActionListener(e -> executar(() -> partida.usarHabilidade(), "Habilidade utilizada."));
        pocao.addActionListener(e -> executar(() -> partida.usarPocao(0), "Pocao utilizada."));
        novo.addActionListener(e -> novaPartida());
        salvar.addActionListener(e -> salvar());
        carregar.addActionListener(e -> carregar());
        rankingBotao.addActionListener(e -> mostrarRanking());
        avancar.addActionListener(e -> {
            try { partida.avancarEncontro(); registrar("Novo encontro iniciado."); atualizar(); }
            catch (RuntimeException ex) { mensagem(ex.getMessage()); }
        });
    }

    private void novaPartida() {
        TelaNovaPartida painel = new TelaNovaPartida();
        int opcao = JOptionPane.showConfirmDialog(this, painel, "Nova partida", JOptionPane.OK_CANCEL_OPTION);
        if (opcao != JOptionPane.OK_OPTION) {
            if (partida == null) System.exit(0);
            return;
        }
        if (painel.getNome().isBlank()) { mensagem("Informe seu nome."); novaPartida(); return; }
        Personagem personagem;
        switch (painel.getClasse()) {
            case "Arqueiro": personagem = new Arqueiro(painel.getNome()); break;
            case "Mago": personagem = new Mago(painel.getNome()); break;
            default: personagem = new Guerreiro(painel.getNome());
        }
        partida = new Partida(personagem);
        historico.setText("");
        registrar("Partida iniciada. Derrote os tres inimigos para recuperar a reliquia.");
        atualizar();
    }

    private void executar(Runnable acao, String descricao) {
        if (partida == null) return;
        try {
            int vidaAntes = partida.getJogador().getVida();
            int inimigoAntes = partida.getInimigoAtual().getVida();
            acao.run();
            registrar(descricao + " Dano recebido: " + (vidaAntes - partida.getJogador().getVida())
                    + ". Dano causado: " + (inimigoAntes - partida.getInimigoAtual().getVida()) + ".");
            if (partida.getResultado() != ResultadoPartida.EM_ANDAMENTO) {
                registrar("FIM: " + partida.getResultado() + ". Pontuacao: " + partida.getPontuacao());
                registrarRanking();
            }
            atualizar();
        } catch (RuntimeException ex) { mensagem(ex.getMessage()); }
    }

    private void atualizar() {
        if (partida == null) return;
        Personagem p = partida.getJogador();
        jogador.setText("Jogador: " + p.getNome() + " (" + p.getClasse() + ")");
        vida.setText("Vida: " + p.getVida() + "/" + p.getVidaMaxima());
        recurso.setText("Recurso: " + p.getRecurso() + "/" + p.getRecursoMaximo());
        inimigo.setText("Inimigo: " + partida.getInimigoAtual().getNome() + " - " + partida.getInimigoAtual().getVida() + " HP");
        encontroTurno.setText("Encontro: " + partida.getEncontro() + " | Turno: " + partida.getTurno());
        pocoes.setText("Pocoes: " + partida.getInventario().getQuantidadePocoes());
        boolean ativo = partida.getResultado() == ResultadoPartida.EM_ANDAMENTO;
        atacar.setEnabled(ativo); defender.setEnabled(ativo); habilidade.setEnabled(ativo);
        pocao.setEnabled(ativo && partida.getInventario().getQuantidadePocoes() > 0);
    }

    private void registrar(String texto) { historico.append(texto + "\n"); }
    private void mensagem(String texto) { JOptionPane.showMessageDialog(this, texto, "Aviso", JOptionPane.INFORMATION_MESSAGE); }

    private void salvar() {
        JFileChooser seletor = new JFileChooser(pasta.toFile());
        seletor.setSelectedFile(arquivoPartida.toFile());
        if (seletor.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        Path destino = seletor.getSelectedFile().toPath();
        try {
            repositorio.salvar(partida, destino);
            mensagem("Partida salva em: " + destino);
        } catch (ArquivoPartidaException ex) { mensagem(ex.getMessage()); }
    }
    private void carregar() {
        JFileChooser seletor = new JFileChooser(pasta.toFile());
        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            // So substitui a partida atual depois que o arquivo inteiro foi validado.
            Partida carregada = repositorio.carregar(seletor.getSelectedFile().toPath());
            partida = carregada;
            registrar("Partida carregada.");
            atualizar();
        } catch (ArquivoPartidaException ex) { mensagem(ex.getMessage()); }
    }
    private void registrarRanking() {
        try {
            Personagem p = partida.getJogador();
            ranking.adicionar(new RegistroRanking(p.getNome(), p.getClasse(), partida.getPontuacao(),
                    partida.getResultado().toString()), arquivoRanking);
        } catch (IOException ex) { mensagem("Nao foi possivel atualizar o ranking: " + ex.getMessage()); }
    }
    private void mostrarRanking() {
        try {
            List<RegistroRanking> lista = ranking.listar(arquivoRanking);
            StringBuilder texto = new StringBuilder("RANKING\n\n");
            int posicao = 1;
            for (RegistroRanking r : lista) {
                texto.append(posicao++).append(". ").append(r.getNome()).append(" - ")
                    .append(r.getClasse()).append(" - ").append(r.getPontuacao())
                    .append(" pontos - ").append(r.getResultado()).append("\n");
            }
            if (lista.isEmpty()) texto.append("Ainda nao ha resultados.");
            JOptionPane.showMessageDialog(this, texto.toString());
        } catch (IOException ex) { mensagem("Erro ao ler ranking: " + ex.getMessage()); }
    }
}