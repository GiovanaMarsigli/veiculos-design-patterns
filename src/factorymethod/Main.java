package factorymethod;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;

/**
 * Classe Cliente do padrão Factory Method.
 *
 * Interface gráfica em Swing que permite ao usuário escolher o tipo
 * de veículo (Carro ou Moto) e delega a criação para VeiculoFactory.
 * Repare que em nenhum momento esta classe usa "new Carro()" ou "new Moto()":
 * quem decide qual classe instanciar é a fábrica.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::criarInterface);
    }

    private static void criarInterface() {
        VeiculoFactory factory = new VeiculoFactory();

        JFrame frame = new JFrame("Factory Method - Fábrica de Veículos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 320);
        frame.setLayout(new BorderLayout(10, 10));

        JTextArea saida = new JTextArea();
        saida.setEditable(false);
        saida.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // Redireciona o System.out para a área de texto, assim os prints
        // de exibirDetalhes() aparecem também na interface gráfica.
        redirecionarSaidaParaTextArea(saida);

        JPanel botoes = new JPanel(new FlowLayout());
        JButton btnCarro = new JButton("Criar CARRO");
        JButton btnMoto = new JButton("Criar MOTO");
        JButton btnAmbos = new JButton("Criar os dois (teste do enunciado)");

        btnCarro.addActionListener(e -> {
            Veiculo veiculo = factory.criarVeiculo("CARRO");
            veiculo.exibirDetalhes();
        });

        btnMoto.addActionListener(e -> {
            Veiculo veiculo = factory.criarVeiculo("MOTO");
            veiculo.exibirDetalhes();
        });

        btnAmbos.addActionListener(e -> {
            // Teste conforme pedido no enunciado: usa a fábrica para
            // instanciar os dois veículos, sem usar "new" nas classes concretas.
            Veiculo carro = factory.criarVeiculo("CARRO");
            Veiculo moto = factory.criarVeiculo("MOTO");
            carro.exibirDetalhes();
            moto.exibirDetalhes();
        });

        botoes.add(btnCarro);
        botoes.add(btnMoto);
        botoes.add(btnAmbos);

        frame.add(botoes, BorderLayout.NORTH);
        frame.add(new JScrollPane(saida), BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void redirecionarSaidaParaTextArea(JTextArea saida) {
        PrintStream printStream = new PrintStream(new java.io.OutputStream() {
            @Override
            public void write(int b) {
                saida.append(String.valueOf((char) b));
                saida.setCaretPosition(saida.getDocument().getLength());
            }
        });
        System.setOut(printStream);
    }
}
