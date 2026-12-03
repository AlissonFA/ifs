package exercicios.dezembro;

import java.util.Scanner;

/**
 * Média de N notas.
 */
public class Atividade04 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de notas: ");
        int qtdNotas = sc.nextInt();

        double somaNotas = 0.0;

        for (int i = 1; i <= qtdNotas; i++) {
            System.out.printf("Digite a %d nota: ", i);
            int nota = sc.nextInt();
            System.out.println("Nota " + i + ": " + nota);
            somaNotas += nota;
        }

        double media = somaNotas / qtdNotas;

        System.out.printf("Média: %.1f", media);

        sc.close();
    }
}
