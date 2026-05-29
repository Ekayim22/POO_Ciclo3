import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraIMC extends JFrame {

    private JTextField txtPeso, txtAltura;
    private JButton btnCalcular;
    private JLabel lblResultado;

    public CalculadoraIMC() {

        setTitle("Calculadora de IMC");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Label Peso
        JLabel lblPeso = new JLabel("Peso (Kg):");
        lblPeso.setBounds(30, 30, 100, 25);
        add(lblPeso);

        // Campo Peso
        txtPeso = new JTextField();
        txtPeso.setBounds(130, 30, 150, 25);
        add(txtPeso);

        // Label Altura
        JLabel lblAltura = new JLabel("Altura (cm):");
        lblAltura.setBounds(30, 70, 100, 25);
        add(lblAltura);

        // Campo Altura
        txtAltura = new JTextField();
        txtAltura.setBounds(130, 70, 150, 25);
        add(txtAltura);

        // Botão calcular
        btnCalcular = new JButton("Calcular IMC");
        btnCalcular.setBounds(110, 110, 150, 30);
        add(btnCalcular);

        // Resultado
        lblResultado = new JLabel("");
        lblResultado.setBounds(30, 150, 330, 50);
        add(lblResultado);

        // Evento do botão
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    double peso = Double.parseDouble(txtPeso.getText());
                    double alturaCm = Double.parseDouble(txtAltura.getText());

                    // Converter cm para metros
                    double alturaM = alturaCm / 100;

                    // Calcular IMC
                    double imc = peso / (alturaM * alturaM);

                    // Classificação
                    String classificacao;

                    if (imc < 18.5) {
                        classificacao = "Abaixo do peso";
                    } else if (imc < 25) {
                        classificacao = "Peso normal";
                    } else if (imc < 30) {
                        classificacao = "Sobrepeso";
                    } else if (imc < 35) {
                        classificacao = "Obesidade Grau I";
                    } else if (imc < 40) {
                        classificacao = "Obesidade Grau II";
                    } else {
                        classificacao = "Obesidade Grau III";
                    }

                    lblResultado.setText(String.format(
                            "IMC: %.2f - Classificação: %s",
                            imc, classificacao));

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Digite valores válidos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraIMC().setVisible(true);
        });
    }
}
