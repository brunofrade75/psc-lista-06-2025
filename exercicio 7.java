

import java.util.Scanner;

public class VetorSomaMultiplicacao {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[5];
        int soma = 0;
        int multiplicacao = 1;

        // Leitura dos números
        System.out.println("Digite 5 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = input.nextInt();
            soma += numeros[i];
            multiplicacao *= numeros[i];
        }

        // Exibição dos números
        System.out.println("\nNúmeros digitados:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }

        // Exibição dos resultados
        System.out.println("\n\nSoma dos números: " + soma);
        System.out.println("Multiplicação dos números: " + multiplicacao);

        input.close();
    }
}