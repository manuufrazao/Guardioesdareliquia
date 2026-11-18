package interfacegrafica;
import javax.swing.*;
/** Componentes para nome e escolha da classe. */
public class TelaNovaPartida extends JPanel {
    private final JTextField campoNome = new JTextField(16);
    private final JComboBox<String> classe = new JComboBox<>(new String[]{"Guerreiro","Arqueiro","Mago"});
    public String getNome(){return campoNome.getText().trim();}
    public String getClasse(){return (String)classe.getSelectedItem();}
    // TODO: montar o layout e validar os campos.
}
