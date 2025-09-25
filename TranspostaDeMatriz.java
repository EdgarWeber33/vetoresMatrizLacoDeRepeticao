import java.util.Scanner;

public class TranspostaDeMatriz {

    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);


        int[][] matriz = new int[3][2];
        int[][] transposta = new int[2][3];


        System.out.println("Digite os valores da matriz: ");
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.println("Digite os valores da matriz no espaço [" + i + "][" + j + "]: ");
            matriz[i][j] = scanner.nextInt();


            }


        }


        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 2; j++) {

                transposta[j][i] = matriz[i][j];

            }
        }



        System.out.println("Os números que foram inseridos na matriz são: ");
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.print(matriz[i][j] + " ");

            }
            System.out.println();
        }


        System.out.println("Na matriz tranposta ficaria assim: ");
        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 3; j++) {


                System.out.print(transposta[i][j] + " ");


            }
            System.out.println();
        }



    }


}