package exercicios.dezembro;

import java.util.Scanner;

/**
 * Menu da Calculadora.
 */
public class Atividade09 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero1 = sc.nextDouble();
        System.out.print("Digite outro número: ");
        double numero2 = sc.nextDouble();

        System.out.print("""
                1 -> Somar
                2 -> Subtrair
                3 -> Multiplicar
                4 -> Dividir
                0 -> Sair 
                """ + "Digite uma opção: ");
        int opcao = sc.nextInt();

        double soma;
        double subtracao;
        double multiplicacao;
        double divisao;

        switch (opcao) {
            case 0 -> {
                sc.close();
                return;
            }
            case 1 -> {
                soma = numero1 + numero2;
                System.out.println("Soma: " + soma);
            }
            case 2 -> {
                subtracao = numero1 - numero2;
                System.out.println("Subtração: " + subtracao);
            }
            case 3 -> {
                multiplicacao = numero1 * numero2;
                System.out.println("Multiplicação: " + multiplicacao);
            }
            case 4 -> {
                divisao = numero1 / numero2;
                System.out.println("Multiplicação: " + divisao);
            }
            default -> {
                System.out.println("Inválido!");
                sc.close();
                return;
            }
        }

        sc.close();
    }
}
