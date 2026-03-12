/*
1
1*
1*5
1*5*
1*5*9
*/

public class Pattern41 {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                if (j % 2 == 1) {
                    System.out.print(2 * j - 1);  // use j here
                } else {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }
}
