public class SaddlePoint {
    public static void main(String[] args) {

        int[][] a = {{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};

        for (int i = 0; i < a.length; i++) {
            int min = a[i][0];
            int col = 0;

            // Find minimum element in row
            for (int j = 1; j < a[i].length; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            // Find maximum element in column
            int max = a[0][col];

            for (int k = 1; k < a.length; k++) {
                if (a[k][col] > max) {
                    max = a[k][col];
                }
            }

            if (min == max) {
                System.out.println("Saddle Point: " + min
                 + " at (Row " + (i + 1)
                 + ", Col " + (col + 1) + ")");
            }
        }
    }
}
