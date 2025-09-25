import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criar tabuleiro 3x3 vazio
        char[][] tabuleiro = new char[3][3];

        // Inicializa com espaços
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = ' ';
            }
        }

        char jogador = 'X';

        // Máximo de 9 jogadas
        for (int jogadas = 0; jogadas < 9; jogadas++) {
            mostrarTabuleiro(tabuleiro);
            System.out.println("\nVez do jogador " + jogador);

            System.out.print("Digite a linha (0, 1 ou 2): ");
            int linha = sc.nextInt();
            System.out.print("Digite a coluna (0, 1 ou 2): ");
            int coluna = sc.nextInt();

            // Verifica se a posição está livre
            if (tabuleiro[linha][coluna] == ' ') {
                tabuleiro[linha][coluna] = jogador;

                // Alterna jogador
                jogador = (jogador == 'X') ? 'O' : 'X';
            } else {
                System.out.println("⚠️ Posição já ocupada, tente novamente!");
                jogadas--; // não conta essa jogada
            }
        }

        mostrarTabuleiro(tabuleiro);
        System.out.println("\nFim de jogo!");
        sc.close();
    }

    // Função para exibir o tabuleiro
    public static void mostrarTabuleiro(char[][] tabuleiro) {
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + tabuleiro[i][0] + " | " + tabuleiro[i][1] + " | " + tabuleiro[i][2]);
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }
}
