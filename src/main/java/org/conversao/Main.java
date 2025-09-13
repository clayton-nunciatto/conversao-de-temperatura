package org.conversao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double result;

        System.out.println("Digite a temperatura a ser convertida: ");
        int temp = scanner.nextInt();

        System.out.println("Digite 0 para converter para Celsius ou 1 para converter para Fahrenheit: ");
        int operacao = scanner.nextInt();

        if(operacao == 1){
            result = (temp * 1.8) + 32;
            System.out.println("A conversão para Fahrenheit é: " + result);
        } else {
            result = (temp -32) / 1.8;
            System.out.println("A conversão para Celsius é: " + result);
        }

    }
}