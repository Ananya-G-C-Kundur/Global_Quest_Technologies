/*
    *
   * *
  *   *
   * *
    *
*/

public class Pattern33 {
    public static void main(String[] args) {
        int n = 3;

        // Upper Part
        for (int i = 1; i <= n; i++) {

            // Spaces before stars
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Stars and inner spaces
            for (int j = 1; j <= 2*i - 1; j++) {
                if (j == 1 || j == 2*i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Lower Part
        for (int i = n - 1; i >= 1; i--) {

            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2*i - 1; j++) {
                if (j == 1 || j == 2*i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
