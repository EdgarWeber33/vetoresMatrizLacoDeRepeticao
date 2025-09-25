import java.util.Scanner;

public class RankingDeNotas {

    public static void main(String[] args){

        Scanner scanner=new Scanner(System.in);

        double[][] notas = new double[5][2];
        double[] media = new double[5];

        //Preencher matriz com as notas
        for(int i=0;i<5;i++){
            System.out.println("Aluno" + (i+1) + ":" );

            for(int j=0;j<2;j++){

                System.out.println("Digite a " + (j+1) + "º nota: ");
                notas[i][j]=scanner.nextDouble();


            }

        }


        //Calcular médias
        for(int i=0;i<5;i++){
            double soma = 0;
            for(int j=0;j<2;j++){
                soma +=notas[i][j];
            }
            media[i]= soma / 2;
        }


        //Mostrar as médias
        System.out.println("\nMédias dos alunos: ");
        for(int i=0;i<5;i++){
            System.out.println("Aluno " + (i+1) + " = " + media[i]);
        }



        scanner.close();
    }

}