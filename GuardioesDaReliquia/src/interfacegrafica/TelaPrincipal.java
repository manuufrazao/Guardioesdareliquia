package interfacegrafica;
import javax.swing.*;
import java.awt.*;
/** Janela principal do jogo. */
public class TelaPrincipal extends JFrame {
    private final JTextArea historico = new JTextArea();
    private final JLabel jogador = new JLabel("Jogador: -");
    private final JLabel vida = new JLabel("Vida: -");
    private final JLabel inimigo = new JLabel("Inimigo: -");
    private final JLabel encontroTurno = new JLabel("Encontro: 1 | Turno: 0");

    public TelaPrincipal() {
        super("Guardiões da Relíquia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850,600); setLocationRelativeTo(null);
        montarTela();
    }
    private void montarTela() {
        setLayout(new BorderLayout(8,8));
        JPanel topo = new JPanel(new GridLayout(2,2));
        topo.add(jogador); topo.add(vida); topo.add(inimigo); topo.add(encontroTurno);
        historico.setEditable(false);
        add(topo,BorderLayout.NORTH);
        add(new JScrollPane(historico),BorderLayout.CENTER);
        JPanel botoes = new JPanel();
        for(String nome : new String[]{"Atacar","Defender","Habilidade","Usar poção","Salvar","Carregar","Ranking"})
            botoes.add(new JButton(nome)); // TODO: conectar eventos e regras da partida.
        add(botoes,BorderLayout.SOUTH);
    }
}
