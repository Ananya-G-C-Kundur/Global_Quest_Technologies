/*
    A
   ABA
  ABCBA
   ABA
    A
*/

public class Pattern38 {
    public static void main(String[] args) {
        int n = 3;

        // Upper Part
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Increasing letters
            for (char ch = 'A'; ch <= 'A' + i - 1; ch++) {
                System.out.print(ch);
            }

            // Decreasing letters
            for (char ch = (char)('A' + i - 2); ch >= 'A'; ch--) {
                System.out.print(ch);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n - 1; i >= 1; i--) {

            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for (char ch = 'A'; ch <= 'A' + i - 1; ch++) {
                System.out.print(ch);
            }

            for (char ch = (char)('A' + i - 2); ch >= 'A'; ch--) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
