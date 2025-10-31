
import java.util.Scanner;

public class ContarConsoantes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[] letras = new char[10];
        int contadorConsoantes = 0;

        System.out.println("Digite 10 caracteres (letras):");
        for (int i = 0; i < letras.length; i++) {
            System.out.print("Caractere " + (i + 1) + ": ");
            letras[i] = input.next().toLowerCase().charAt(0); // lê apenas o primeiro caractere e converte para minúsculo
        }

        System.out.println("\nAs consoantes digitadas foram:");
        for (int i = 0; i < letras.length; i++) {
            char c = letras[i];
            // verifica se é uma letra e não é vogal
            if (Character.isLetter(c) && !(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                System.out.print(c + " ");
                contadorConsoantes++;
            }
        }

        System.out.println("\n\nTotal de consoantes: " + contadorConsoantes);

        input.close();
    }
}