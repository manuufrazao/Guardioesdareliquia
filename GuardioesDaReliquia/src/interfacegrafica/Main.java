package interfacegrafica;
import javax.swing.SwingUtilities;

/** Ponto de entrada do jogo. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}