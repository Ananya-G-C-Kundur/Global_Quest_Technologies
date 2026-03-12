/*
   A
  AB
 ABC
ABCD
*/

public class Pattern40 {
    public static void main(String[] args) {
        int n = 4;

        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Print alphabets
            for (char ch = 'A'; ch <= 'A' + i - 1; ch++) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
