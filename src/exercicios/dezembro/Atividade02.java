package exercicios.dezembro;

import java.util.Scanner;

/**
 * Tabuada.
 */
public class Atividade02 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        sc.close();

        int resultado;

        for (int i = 1; i <= 10; i++) {
            resultado = numero * i;
            System.out.printf("\n%d x %d = %d", numero, i, resultado);
        }
    }
}
