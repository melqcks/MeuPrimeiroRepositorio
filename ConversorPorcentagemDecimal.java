import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConversorPorcentagemDecimal extends JFrame {

    private JTextField campoValor;
    private JLabel labelResultado;

    public ConversorPorcentagemDecimal() {
        setTitle("Conversor de % e Decimal"); //("Conversor de Porcentagem e Decimal")
        setSize(300, 200);  //(400, 200)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a janela

        campoValor = new JTextField(10);
        labelResultado = new JLabel("Resultado: ");
        JButton btnParaDecimal = new JButton("% → Decimal");
        JButton btnParaPorcentagem = new JButton("Decimal → %");

        // Eventos dos botões
        btnParaDecimal.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double valor = Double.parseDouble(campoValor.getText());
                    double resultado = valor / 100;
                    labelResultado.setText("Decimal: " + resultado);
                } catch (NumberFormatException ex) {
                    labelResultado.setText("Insira um número válido.");
                }
            }
        });

        btnParaPorcentagem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double valor = Double.parseDouble(campoValor.getText());
                    double resultado = valor * 100;
                    labelResultado.setText("Porcentagem: " + String.format("%.2f", resultado) + "%");
                } catch (NumberFormatException ex) {
                    labelResultado.setText("Insira um número válido.");
                }
            }
        });

        // Layout
        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(4, 1, 10, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painel.add(new JLabel("Digite o valor:"));
        painel.add(campoValor);

        JPanel botoes = new JPanel();
        botoes.add(btnParaDecimal);
        botoes.add(btnParaPorcentagem);

        painel.add(botoes);
        painel.add(labelResultado);

        add(painel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ConversorPorcentagemDecimal().setVisible(true);
        });
    }
}

