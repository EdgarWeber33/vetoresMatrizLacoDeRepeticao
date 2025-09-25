
public class MatrizIdentidade{

    public static void main(String[] args) {

        int[][] identidade = new int[5][5];



        for (int i = 0; i < identidade.length; i++) {

            for (int j = 0; j < identidade[i].length; j++) {

                if (i == j){
                    identidade[i][j] = 1;
                }else{
                    identidade[i][j] = 0;

                }

                System.out.print(identidade[i][j] + " ");
            }
            System.out.println();
        }



    }

}

