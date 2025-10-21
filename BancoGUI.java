import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BancoGUI extends JFrame {
    //objeto da classe FilaBanco
    private FilaBanco fila = new FilaBanco(5);
    //objeto da classe JTextArea
    private JTextArea areaFila = new JTextArea(10, 30);
    private int senhaAtual = 1;

    public BancoGUI() {
        super("Fila do Banco");
        setLayout(new FlowLayout());
        //Objeto de interface grafica
        JTextField campoNome = new JTextField(15);
        JButton btnEntrar = new JButton("Entrar na fila");
        JButton btnAtender = new JButton("Atender próximo");

        add(new JLabel("Nome:"));
        add(campoNome);
        add(btnEntrar);
        add(btnAtender);
        add(new JScrollPane(areaFila));

        btnEntrar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            if (!nome.isEmpty()) {
                try {
                    fila.entrarNaFila(new Cliente(nome, senhaAtual++));
                    atualizarFila();
                    campoNome.setText("");
                } catch (IllegalStateException ex) {
                    JOptionPane.showMessageDialog(this, "Fila cheia");
                }
            }
        });

        btnAtender.addActionListener(e -> {
            try {
                Cliente atendido = fila.atenderCliente();
                JOptionPane.showMessageDialog(this, "Atendendo: " + atendido);
                atualizarFila();
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, "Fila vazia");
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    private void atualizarFila() {
        areaFila.setText("");
        for (Cliente c : fila.listarFila()) {
            areaFila.append(c + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BancoGUI::new);
    }
}