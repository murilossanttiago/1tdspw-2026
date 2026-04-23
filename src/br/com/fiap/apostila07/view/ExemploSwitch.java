package br.com.fiap.apostila07.view;

import javax.swing.*;

public class ExemploSwitch {

    public static void main(String[] args) {

        // Solicitar o primeiro número
        String num1Input = JOptionPane.showInputDialog("Digite o primeiro número: ");
        double num1 = Double.parseDouble(num1Input);  // Converte a entrada para double

        // Solicitar o segundo número
        String num2Input = JOptionPane.showInputDialog("Digite o segundo número: ");
        double num2 = Double.parseDouble(num2Input);  // Converte a entrada para double

        // Solicitar a operação
        String operacao = JOptionPane.showInputDialog("Escolha a operação (+, -, *, /): ");

        // Variável para armazenar o resultado
        double resultado = 0;

        // Condicional para realizar a operação escolhida
        switch (operacao) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    JOptionPane.showMessageDialog(null, "Erro: Divisão por zero não permitida!");
                    return;
                }
                break;
            default:
                JOptionPane.showMessageDialog(null, "Operação inválida! Escolha entre +, -, * ou /.");
                return;
        }

        // Exibir o resultado da operação
        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
    }
}


