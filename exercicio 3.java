
import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[4]; // vetor de 4 notas
        double soma = 0;

        // Leitura das notas
        System.out.println("Digite as 4 notas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
            soma += notas[i];
        }

        // Cálculo da média
        double media = soma / notas.length;

        // Exibição das notas
        System.out.println("\nAs notas digitadas foram:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        // Exibição da média
        System.out.printf("\nA média das notas é: %.2f%n", media);

        input.close();
    }
}