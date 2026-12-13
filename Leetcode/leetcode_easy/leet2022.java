public class leet2022 {

    public static int[][] construct2DArray(int[] original, int m, int n) {

        if (m * n != original.length) {
            return new int[0][0];
        }

        int[][] result = new int[m][n];

        for (int i = 0; i < original.length; i++) {
            result[i / n][i % n] = original[i];
        }

        return result;
    }

    public static void main(String[] args) {

        int[] original = {1, 2, 3, 4};

        int m = 2;
        int n = 2;

        int[][] result = construct2DArray(original, m, n);

        // Print 2D Array
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}


// output:
// 1 2 
// 3 4 