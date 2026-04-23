package br.com.fiap.apostila07.view;

import javax.swing.*;

public class ExemploConversao2 {

    public static void main(String[] args) {

        // Solicitar o valor de x
        String xInput = JOptionPane.showInputDialog("Digite o valor de x: ");
        int x = Integer.parseInt(xInput);  // Converte a entrada para int

        // Solicitar o valor de y
        String yInput = JOptionPane.showInputDialog("Digite o valor de y: ");
        int y = Integer.parseInt(yInput);  // Converte a entrada para int

        // Exibir os valores de x e y
        JOptionPane.showMessageDialog(null, "Valor de x: " + x);
        JOptionPane.showMessageDialog(null, "Valor de y: " + y);
    }
}



