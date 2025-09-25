import java.util.Random;
import java.util.Scanner;

public class NumerosPareseImpares  {

    public static void main(String[] args) {


        int[] numeros = new int[15];
        Random random = new Random();


        System.out.print("Numeros gerados: ");
        for (int i = 0; i < numeros.length; i++) {

            numeros[i] = random.nextInt(100 + 1);
            System.out.print(numeros[i] + " ");

        }

        System.out.println();

        System.out.print("Numeros pares: ");
        for (int num :  numeros){
            if(num%2==0){
                System.out.print(num + " ");
            }

        }

        System.out.println();

        System.out.print("Numeros impares: ");
        for (int num :  numeros){
            if(num%2!=0){
                System.out.print(num + " ");
            }
        }




    }
}