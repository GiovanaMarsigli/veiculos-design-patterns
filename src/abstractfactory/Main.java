package abstractfactory;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;

/**
 * Classe Cliente do padrão Abstract Factory.
 *
 * Interface gráfica em Swing que permite escolher a montadora
 * (Fiat ou Volkswagen) e exibe os três produtos da família
 * (Sedan, Hatch e SUV) criados por aquela fábrica, sem que o cliente
 * precise conhecer as classes concretas (FiatCronos, VolksPolo, etc.).
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::criarInterface);
    }

    private static void criarInterface() {
        JFrame frame = new JFrame("Abstract Factory - Fábrica de Montadoras");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 340);
        frame.setLayout(new BorderLayout(10, 10));

        JTextArea saida = new JTextArea();
        saida.setEditable(false);
        saida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        redirecionarSaidaParaTextArea(saida);

        JPanel botoes = new JPanel(new FlowLayout());
        JButton btnFiat = new JButton("Montadora FIAT");
        JButton btnVolks = new JButton("Montadora VOLKSWAGEN");

        btnFiat.addActionListener(e -> produzirFamilia(new FiatFactory(), "FIAT"));
        btnVolks.addActionListener(e -> produzirFamilia(new VolksFactory(), "VOLKSWAGEN"));

        botoes.add(btnFiat);
        botoes.add(btnVolks);

        frame.add(botoes, BorderLayout.NORTH);
        frame.add(new JScrollPane(saida), BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Recebe qualquer implementação de MontadoraFactory e produz a
     * família completa (Sedan, Hatch, SUV) sem precisar saber se é
     * Fiat, Volkswagen ou qualquer montadora futura.
     */
    private static void produzirFamilia(MontadoraFactory fabrica, String nomeMontadora) {
        System.out.println("--- Linha de produção " + nomeMontadora + " ---");
        Sedan sedan = fabrica.criarSedan();
        Hatch hatch = fabrica.criarHatch();
        SUV suv = fabrica.criarSUV();

        sedan.exibirPortaMalas();
        hatch.exibirConsumo();
        suv.exibirAltura();
        System.out.println();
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
