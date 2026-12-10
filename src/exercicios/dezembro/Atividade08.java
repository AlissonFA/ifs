package exercicios.dezembro;

import java.util.Scanner;

/**
 * Número primo
 */
public class Atividade08 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        boolean isPrimo = numero > 1;

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                sc.close();
                isPrimo = false;
                System.out.println("Número: " + numero);
                System.out.println(numero + " não é primo");
                break;
            } else {
                sc.close();
                System.out.println("Número: " + numero);
                System.out.println(numero + " é primo");
                break;
            }
        }



        sc.close();
    }
}
