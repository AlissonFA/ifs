package exercicios.dezembro;

import java.util.Scanner;

/**
 * Triângulo de asteriscos
 */
public class Atividade11 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        sc.close();

        System.out.println("N: " + numero);

        for (int i = 1; i <= numero; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
