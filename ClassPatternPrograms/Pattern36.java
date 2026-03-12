/*
    1
   2 2
  3   3
 4     4
555555555
*/

public class Pattern36 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Hollow Pyramid
        for (int i = 1; i < n; i++) {

            // Print spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Print numbers and inner spaces
            for (int j = 1; j <= 2*i - 1; j++) {

                if (j == 1 || j == 2*i - 1) {
                    System.out.print(i);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Last row (solid base)
        for (int j = 1; j <= 2*n - 1; j++) {
            System.out.print(n);
        }
    }
}
