/*
    A
   ABA
  ABCBA
 ABCDCBA
ABCDEDCBA
*/

public class Pattern37 {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Increasing characters
            for (char ch = 'A'; ch <= 'A' + i - 1; ch++) {
                System.out.print(ch);
            }

            // Decreasing characters
            for (char ch = (char)('A' + i - 2); ch >= 'A'; ch--) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
