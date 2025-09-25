import java.util.Scanner;

public class MaioreMenorNumero {

    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];



        for (int i = 0; i < numeros.length; i++) {

            System.out.println("Informe o " + (i + 1) + "º número que será armazenado em seu vetor: " );
            numeros[i] = scanner.nextInt();
        }


        int numeroMaior = numeros[0];
        int numeroMenor = numeros[0];


        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > numeroMaior) {
                numeroMaior = numeros[i];
            }

            if (numeros[i] < numeroMenor) {
                numeroMenor = numeros[i];
            }

        }


        System.out.println("Os números que foram inseridos são: ");
        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i] + " ");
        }

        System.out.println(" ");

        System.out.println("O maior número inserido é o: " + numeroMaior);

        System.out.println("O menor número inserido é o: " + numeroMenor);




    }



}
