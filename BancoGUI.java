import javax.swing.*;
import java.awt.*;

public class BancoGUI extends JFrame {
    private FilaBanco fila = new FilaBanco(5);
    private JTextArea areaFila = new JTextArea(10, 30);
    private int senhaAtual = 1;

    public BancoGUI() {
        super("Sistema de Atendimento Bancário");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);

        // Fontes e cores
        Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 14);
        areaFila.setFont(fontePadrao);
        areaFila.setEditable(false);
        areaFila.setBorder(BorderFactory.createTitledBorder("Clientes na Fila"));

        // Campos
        JTextField campoNome = new JTextField(15);
        JTextField campoGuiche = new JTextField(5);
        JTextField campoAtendente = new JTextField(10);

        JButton btnEntrar = new JButton("Entrar na fila");
        JButton btnAtender = new JButton("Atender próximo");

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        painelEntrada.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1;
        painelEntrada.add(campoNome, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        painelEntrada.add(new JLabel("Guichê:"), gbc);
        gbc.gridx = 1;
        painelEntrada.add(campoGuiche, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        painelEntrada.add(new JLabel("Atendente:"), gbc);
        gbc.gridx = 1;
        painelEntrada.add(campoAtendente, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        painelEntrada.add(btnEntrar, gbc);
        gbc.gridx = 1;
        painelEntrada.add(btnAtender, gbc);

        // Painel principal
        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelPrincipal.add(painelEntrada, BorderLayout.NORTH);
        painelPrincipal.add(new JScrollPane(areaFila), BorderLayout.CENTER);

        add(painelPrincipal);

        // Ações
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

                String guicheStr = campoGuiche.getText().trim();
                String nomeAtendente = campoAtendente.getText().trim();

                if (!guicheStr.isEmpty() && !nomeAtendente.isEmpty()) {
                    int guiche = Integer.parseInt(guicheStr);
                    atendido.setGuiche(guiche);
                    atendido.setAtendente(nomeAtendente);
                }

                String mensagem = String.format(
                    "Cliente: %s\nSenha: %d\nVá ao guichê %d ao atendente: %s",
                    atendido.getNome(),
                    atendido.getSenha(),
                    atendido.getGuiche(),
                    atendido.getAtendente()
                );

                JOptionPane.showMessageDialog(this, mensagem);
                atualizarFila();
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, "Fila vazia");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Guichê inválido");
            }
        });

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
