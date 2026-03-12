/*
12345
 1234
  123
   12
    1
   12
  123
 1234
12345
*/

public class Patter64 {
    public static void main(String[] args) {

        int n = 5;

        // Upper Part
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int s = 1; s <= i - 1; s++) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n - 1; i >= 1; i--) {

            for (int s = 1; s <= i - 1; s++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
