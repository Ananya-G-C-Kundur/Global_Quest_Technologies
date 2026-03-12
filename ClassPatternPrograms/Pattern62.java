/*
  1
 121
12321
 121
  1
*/

public class Pattern62 {
    public static void main(String[] args) {

        int n = 3;

        // Upper Part
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Increasing
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Decreasing
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n - 1; i >= 1; i--) {

            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
