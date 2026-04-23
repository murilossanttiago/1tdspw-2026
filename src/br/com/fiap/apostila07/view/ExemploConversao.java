package br.com.fiap.apostila07.view;

import javax.swing.JOptionPane;

public class ExemploConversao {

    public static void main(String[] args) {
        // Solicitar a base do retângulo
        String baseInput = JOptionPane.showInputDialog("Digite a base do retângulo: ");
        double base = Double.parseDouble(baseInput);  // Converte a entrada para double

        // Solicitar a altura do retângulo
        String alturaInput = JOptionPane.showInputDialog("Digite a altura do retângulo: ");
        double altura = Double.parseDouble(alturaInput);  // Converte a entrada para double

        // Solicitar a largura do retângulo
        String larguraInput = JOptionPane.showInputDialog("Digite a largura do retângulo: ");
        double largura = Double.parseDouble(larguraInput);  // Converte a entrada para double

        // Exibir os valores inseridos
        JOptionPane.showMessageDialog(null, "A base do retângulo é: " + base);
        JOptionPane.showMessageDialog(null, "A altura do retângulo é: " + altura);
        JOptionPane.showMessageDialog(null, "A largura do retângulo é: " + largura);
    }
}