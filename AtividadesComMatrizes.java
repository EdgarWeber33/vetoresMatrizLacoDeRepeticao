import java.util.Scanner;

public class AtividadesComMatrizes{

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int[][] numeros = new int[3][3];


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                System.out.println("Quais serão os números inseridos na matriz na posição [" + i + "][" + j + "]: " );
                numeros[i][j]= scanner.nextInt();


            }
        }


        System.out.println("Matrizes 3x3: ");
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                System.out.print(numeros[i][j] + " ");
            }
            System.out.println();
        }











    }
}

