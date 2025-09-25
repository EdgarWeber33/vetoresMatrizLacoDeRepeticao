import java.util.Random;
import java.util.Scanner;

public class BatalhaNavalSimplificada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int tamanho = 7;
        char[][] mar = new char[tamanho][tamanho];

        // Preencher mar com '~'
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                mar[i][j] = '~';
            }
        }

        // Sorteio de 3 navios em posições distintas
        boolean[][] navios = new boolean[tamanho][tamanho];
        int sorteados = 0;
        while (sorteados < 3) {
            int linha = rand.nextInt(tamanho);
            int coluna = rand.nextInt(tamanho);
            if (!navios[linha][coluna]) {
                navios[linha][coluna] = true;
                sorteados++;
            }
        }

        int acertos = 0;

        System.out.println("=== BATALHA NAVAL SIMPLIFICADA ===");
        System.out.println("Digite linha e coluna (0 a 6). Tente encontrar os 3 navios!\n");

        while (acertos < 3) {
            // Mostrar tabuleiro
            for (int i = 0; i < tamanho; i++) {
                for (int j = 0; j < tamanho; j++) {
                    System.out.print(mar[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print("Linha (0-6): ");
            int l = sc.nextInt();
            System.out.print("Coluna (0-6): ");
            int c = sc.nextInt();

            if (l < 0 || l >= tamanho || c < 0 || c >= tamanho) {
                System.out.println("Posição inválida! Digite entre 0 e 6.");
                continue;
            }

            if (navios[l][c]) {
                if (mar[l][c] == 'N') {
                    System.out.println("Você já acertou esse navio!");
                } else {
                    System.out.println("💥 Acertou um navio!");
                    mar[l][c] = 'N';
                    acertos++;
                }
            } else {
                if (mar[l][c] == 'X') {
                    System.out.println("Você já atirou nessa posição!");
                } else {
                    System.out.println("🌊 Água...");
                    mar[l][c] = 'X';
                }
            }
        }

        System.out.println("\n🎉 Parabéns! Você encontrou todos os navios!");
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                System.out.print(mar[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
