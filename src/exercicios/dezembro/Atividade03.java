package exercicios.dezembro;

import java.util.Scanner;

/**
 * Soma de 1 até N.
 */
public class Atividade03 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        sc.close();

        System.out.println("N: " + numero);

        int soma = 0;

        for (int i = 1; i <= numero; i++) {
            soma += i;
        }

        System.out.println("Soma: " + soma);
    }
}
