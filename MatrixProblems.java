public class MatrixProblems {
    public static void main(String[] args) {
        int[][] mat = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(mat[i][j] + " ");
                sum = sum + mat[i][j];
            }
            System.out.println();
        }
        System.out.println("The sum of matrix is :" + sum);
    }
}
