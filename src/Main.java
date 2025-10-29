public class Main {
    public static void main(String[] args) {

        // funcion que dada 2 matriz devuelve a suma de ellos

        int[][] matrix = {
                {2, 6, 9},
                {3, 6, 9},
                {4, 6, 9},
        };

        int[][] matrix2 = {
                {2, 6, 9},
                {3, 6, 9},
                {4, 6, 9},
        };

        int [][] newM = sumaMatrix(matrix, matrix2);

        for (int i = 0; i < newM.length; i++) {
            for (int j = 0; j < newM[0].length; j++) {
                System.out.print(newM[i][j] + " ");
            }
            System.out.println();
        }

    }

    public static int[][] sumaMatrix(int[][] matrix1, int[][] matrix2) {


        int[][] nuevaMatriz = new int[matrix2.length][matrix2[0].length];  //coge el tamaño, pero no los valores

        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {

                nuevaMatriz[i][j] = matrix1[i][j] + matrix2[i][j];

            }
        }

        return nuevaMatriz;
    }
}
