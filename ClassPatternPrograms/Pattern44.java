/*
********
 ****** 
  ****
   **
  ****
 ****** 
********
*/

public class Pattern44 {
    public static void main(String[] args) {
        int n = 4;

        // Upper Half
        for (int i = n; i >= 1; i--) {

            // Spaces
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 0; j < 2 * i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Half
        for (int i = 2; i <= n; i++) {

            // Spaces
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 0; j < 2 * i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
