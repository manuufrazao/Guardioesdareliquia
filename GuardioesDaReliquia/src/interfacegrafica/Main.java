package interfacegrafica;
import javax.swing.SwingUtilities;
/** Inicializa o jogo. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
