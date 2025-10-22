// Importação de bibliotecas para interface gráfica
import javax.swing.*;
import java.awt.*;

// Classe principal da interface gráfica
public class BancoGUI extends JFrame { // ← CLASSE BancoGUI
    private FilaBanco fila = new FilaBanco(5); // ← OBJETO fila da CLASSE FilaBanco
    private JTextArea areaFila = new JTextArea(10, 30); // ← OBJETO áreaFila da CLASSE JTextArea
    private int senhaAtual = 1; // ← VARIÁVEL para controle de senhas

    // MÉTODO CONSTRUTOR da interface
    public BancoGUI() {
        super("Sistema de Atendimento Bancário"); // ← CHAMADA ao CONSTRUTOR da superclasse JFrame
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);

        // Fontes e aparência
        Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 14); // ← OBJETO fontePadrao da CLASSE Font
        areaFila.setFont(fontePadrao);
        areaFila.setEditable(false);
        areaFila.setBorder(BorderFactory.createTitledBorder("Clientes na Fila"));

        // OBJETOS de entrada de dados
        JTextField campoNome = new JTextField(15); // ← OBJETO campoNome da CLASSE JTextField
        JTextField campoGuiche = new JTextField(5);
        JTextField campoAtendente = new JTextField(10);

        JButton btnEntrar = new JButton("Entrar na fila"); // ← OBJETO btnEntrar da CLASSE JButton
        JButton btnAtender = new JButton("Atender próximo");

        // Painel com layout para organizar os componentes
        JPanel painelEntrada = new JPanel(new GridBagLayout()); // ← OBJETO painelEntrada da CLASSE JPanel
        GridBagConstraints gbc = new GridBagConstraints(); // ← OBJETO gbc da CLASSE GridBagConstraints

        // Adição de componentes ao painel
        gbc.gridx = 0; gbc.gridy = 0;
        painelEntrada.add(new JLabel("Nome:"), gbc); // ← OBJETO JLabel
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

        // Painel principal da janela
        JPanel painelPrincipal = new JPanel(new BorderLayout()); // ← OBJETO painelPrincipal da CLASSE JPanel
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelPrincipal.add(painelEntrada, BorderLayout.NORTH);
        painelPrincipal.add(new JScrollPane(areaFila), BorderLayout.CENTER);

        add(painelPrincipal); // ← MÉTODO add adiciona o painel à janela

        // MÉTODO para adicionar cliente à fila
        btnEntrar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            if (!nome.isEmpty()) {
                try {
                    fila.entrarNaFila(new Cliente(nome, senhaAtual++)); // ← MÉTODO entrarNaFila e OBJETO Cliente
                    atualizarFila(); // ← MÉTODO atualizarFila
                    campoNome.setText("");
                } catch (IllegalStateException ex) {
                    JOptionPane.showMessageDialog(this, "Fila cheia");
                }
            }
        });

        // MÉTODO para atender cliente
        btnAtender.addActionListener(e -> {
            try {
                Cliente atendido = fila.atenderCliente(); // ← MÉTODO atenderCliente

                String guicheStr = campoGuiche.getText().trim();
                String nomeAtendente = campoAtendente.getText().trim();

                if (!guicheStr.isEmpty() && !nomeAtendente.isEmpty()) {
                    int guiche = Integer.parseInt(guicheStr);
                    atendido.setGuiche(guiche); // ← MÉTODO setGuiche
                    atendido.setAtendente(nomeAtendente); // ← MÉTODO setAtendente
                }

                String mensagem = String.format(
                    "Cliente: %s\nSenha: %d\nVá ao guichê %d ao atendente: %s",
                    atendido.getNome(), // ← MÉTODO getNome
                    atendido.getSenha(), // ← MÉTODO getSenha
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

    // MÉTODO para atualizar a área de texto com os clientes na fila
    private void atualizarFila() {
        areaFila.setText("");
        for (Cliente c : fila.listarFila()) { // ← MÉTODO listarFila
            areaFila.append(c + "\n");
        }
    }

    // MÉTODO principal
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BancoGUI::new);
    }
}
