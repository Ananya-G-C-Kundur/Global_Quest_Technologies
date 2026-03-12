/*
2
24
246
2468
246810
*/

public class Pattern58 {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(2 * j);
            }

            System.out.println();
        }
    }
}
