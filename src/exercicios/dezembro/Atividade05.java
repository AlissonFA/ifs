package exercicios.dezembro;

import java.util.Scanner;

/**
 * Soma até digitar 0.
 */
public class Atividade05 {
    static void main() {
        int soma = 0;
        int contador = 0;

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i < 2; ) {
            System.out.print("Digite um número (0 para parar): ");
            int numero = sc.nextInt();

            soma += numero;
            contador += 1;

            if (numero == 0) {
                sc.close();

                System.out.printf("Soma: %d | Quantidade: %d", soma, contador - 1);

                break;
            }
        }

        sc.close();
    }
}
