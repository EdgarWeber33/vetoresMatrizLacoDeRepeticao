import java.util.Scanner;

public class SomaLinhasColunas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        // Preenchendo a matriz com valores do usuário
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        // Mostrando a matriz
        System.out.println("\nMatriz digitada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Soma das linhas
        System.out.println("\nSoma das linhas:");

        for (int i = 0; i < 3; i++) {

            int somaLinha = 0;

            for (int j = 0; j < 3; j++) {
                somaLinha += matriz[i][j];
            }

            System.out.println("Linha " + i + " = " + somaLinha);

        }


        // Soma das colunas
        System.out.println("\nSoma das colunas:");

        for (int j = 0; j < 3; j++) {

            int somaColuna = 0;

            for (int i = 0; i < 3; i++) {
                somaColuna += matriz[i][j];

            }

            System.out.println("Coluna " + j + " = " + somaColuna);

        }

        scanner.close();
    }
}
