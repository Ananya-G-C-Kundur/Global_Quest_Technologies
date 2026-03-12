/*
1 2 3
8 9 4
7 6 5
*/

public class Pattern49 {
    public static void main(String[] args) {

        int n = 3;
        int[][] arr = new int[n][n];

        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        int num = 1;

        while (num <= n * n) {

            // Top row
            for (int i = left; i <= right; i++)
                arr[top][i] = num++;
            top++;

            // Right column
            for (int i = top; i <= bottom; i++)
                arr[i][right] = num++;
            right--;

            // Bottom row
            for (int i = right; i >= left; i--)
                arr[bottom][i] = num++;
            bottom--;

            // Left column
            for (int i = bottom; i >= top; i--)
                arr[i][left] = num++;
            left++;
        }

        // Print matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
