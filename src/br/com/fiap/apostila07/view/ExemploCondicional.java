package br.com.fiap.apostila07.view;

import javax.swing.*;
import java.util.Scanner;

public class ExemploCondicional {

    public static void main(String[] args) {

        // Solicitar a média final do aluno
        String mediaInput = JOptionPane.showInputDialog("Digite a média final do aluno: ");
        double media = Double.parseDouble(mediaInput);  // Converte a entrada para double

        // Condicional para verificar a situação do aluno
        String resultado;
        if (media >= 6) {
            JOptionPane.showInputDialog(null,  "Aluno aprovado!");
        } else if (media >= 4) {
            JOptionPane.showInputDialog(null,  "Aluno Exame!");
        } else {
            JOptionPane.showInputDialog(null,  "Aluno Retido!");
        }

    }
}



