/*
1
13
135
1357
13579
*/

public class Pattern59 {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(2 * j - 1);
            }

            System.out.println();
        }
    }
}
