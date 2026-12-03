package exercicios.dezembro;

import java.util.Scanner;

/**
 * Validar nota.
 */
public class Atividade06 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma nota: ");
        double nota = sc.nextDouble();

        while (nota < 0 || nota > 10) {
            System.out.println("Nota invalida!");
            System.out.print("Digite uma nota: ");
            nota = sc.nextDouble();
        }

        System.out.println("Nota aceita: " + nota);

        sc.close();
    }
}
