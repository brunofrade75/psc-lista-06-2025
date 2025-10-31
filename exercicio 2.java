
import java.util.Scanner;

public class VetorInverso {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numeros = new double[10]; // vetor de 10 posições

        // Leitura dos números
        System.out.println("Digite 10 números reais:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = input.nextDouble();
        }

        // Exibição dos números na ordem inversa
        System.out.println("\nOs números na ordem inversa são:");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }

        input.close();
    }
}