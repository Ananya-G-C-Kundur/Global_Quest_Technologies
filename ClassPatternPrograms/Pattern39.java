/*
    A
   B B
  C   C
 DDDDDDD
*/

public class Pattern39 {
    public static void main(String[] args) {
        int n = 4;

        // Upper Part
        for (int i = 1; i < n; i++) {

            // Print spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            char ch = (char) ('A' + i - 1);

            // Print characters and inner spaces
            for (int j = 1; j <= 2*i - 1; j++) {

                if (j == 1 || j == 2*i - 1) {
                    System.out.print(ch);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Last Row (Solid Base)
        char lastChar = (char) ('A' + n - 1);
        for (int j = 1; j <= 2*n - 1; j++) {
            System.out.print(lastChar);
        }
    }
}
