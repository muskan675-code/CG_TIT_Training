import java.util.Arrays;
public class GridRotation {
        public static void main(String[] args) {

        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int n = a.length;

        for (int i = 0; i < n; i++) {                      //transpose
            for (int j = i + 1; j < n; j++) {
             int temp = a[i][j];
            a[i][j] = a[j][i];
            a[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {                         //reverse
            for (int j = 0; j < n / 2; j++) {
            int temp = a[i][j];
            a[i][j] = a[i][n - 1 - j];
            a[i][n - 1 - j] = temp;
            }
        }

        System.out.print("Rotated 90 Clockwise:");
        for (int i = 0; i < n; i++)
            System.out.print(Arrays.toString(a[i]));
    }
}
