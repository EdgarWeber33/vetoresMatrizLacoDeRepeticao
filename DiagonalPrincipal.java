import java.util.Random;

public class DiagonalPrincipal{

    public static void main(String[] args){

        Random random = new Random();
        int[][] numeros = new int[4][4];


        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){

            numeros[i][j] = random.nextInt(100);



            }

        }


        System.out.println("Os números inseridos foram: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){

                System.out.print(numeros[i][j] + " ");

            }
            System.out.println();
        }


        System.out.println("Elementos da diagonal principal: ");
        for(int i = 0; i < 4; i++){
            System.out.println(numeros[i][i] + " ");
        }



    }



}
