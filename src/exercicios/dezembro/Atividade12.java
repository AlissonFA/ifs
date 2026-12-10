package exercicios.dezembro;

import java.util.Random;
import java.util.Scanner;

/**
 * Adivinhe o número.
 */
public class Atividade12 {
    static void main() {
        Random aleatorio = new Random();
        Scanner sc = new Scanner(System.in);

        int palpite;
        int tentativas = 0;
        int numeroAleatorio = aleatorio.nextInt(1, 101);

        do {
            System.out.print("Qual seu palpite? ");
            palpite = sc.nextInt();
            tentativas += 1;

            if (palpite > numeroAleatorio) {
                System.out.println("Menor");
            }
            if (palpite < numeroAleatorio) {
                System.out.println("Maior");
            }
        } while (palpite != numeroAleatorio);

        System.out.println("Acertou em " + tentativas + "!");

        sc.close();
    }
}
