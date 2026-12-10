package exercicios.dezembro;

import java.util.Scanner;

/**
 * Fibonacci.
 */
public class Atividade10 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        sc.close();

        int[] figobacci = new int[numero];

        if (numero >= 1) {
            figobacci[0] = 0;
        }
        if (numero >= 2) {
            figobacci[1] = 1;
        }

        for (int i = 2; i < numero; i++) {
            figobacci[i] = figobacci[i - 1] + figobacci[i - 2];
        }

        System.out.println("N: " + numero);

        for (int i = 0; i <= numero - 1; i++) {
            System.out.print(figobacci[i] + " ");
        }
    }
}
