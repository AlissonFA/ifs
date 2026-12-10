package exercicios.dezembro;

import java.util.Scanner;

/**
 * Fatorial.
 */
public class Atividade07 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        long fatorial = 1;

        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.println("Número: " + numero);
        System.out.println(numero + "! = " + fatorial);

        sc.close();
    }
}
