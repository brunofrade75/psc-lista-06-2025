
import java.util.Scanner;

public class MediasAlunos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] notas = new double[10][4]; // matriz para guardar as notas dos 10 alunos
        double[] medias = new double[10];     // vetor para guardar a média de cada aluno
        int alunosAprovados = 0;

        // Leitura das notas e cálculo das médias
        for (int i = 0; i < 10; i++) {
            double soma = 0;
            System.out.println("\nDigite as 4 notas do aluno " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[i][j] = input.nextDouble();
                soma += notas[i][j];
            }
            medias[i] = soma / 4;

            if (medias[i] >= 7.0) {
                alunosAprovados++;
            }
        }

        // Exibição das médias
        System.out.println("\nMédias dos alunos:");
        for (int i = 0; i < medias.length; i++) {
            System.out.printf("Aluno %d: média = %.2f%n", (i + 1), medias[i]);
        }

        // Exibição do total de alunos aprovados
        System.out.println("\nNúmero de alunos com média maior ou igual a 7.0: " + alunosAprovados);

        input.close();
    }
}