package interfacegrafica;

import javax.swing.*;
import java.awt.*;

/** Painel simples para informar nome e classe. */
public class TelaNovaPartida extends JPanel {
    private final JTextField campoNome = new JTextField(16);
    private final JComboBox<String> classe = new JComboBox<>(new String[]{"Guerreiro", "Arqueiro", "Mago"});

    public TelaNovaPartida() {
        setLayout(new GridLayout(2, 2, 8, 8));
        add(new JLabel("Nome do guardiao:"));
        add(campoNome);
        add(new JLabel("Classe:"));
        add(classe);
    }
    public String getNome() { return campoNome.getText().trim(); }
    public String getClasse() { return (String) classe.getSelectedItem(); }
}