/*
0
1 1
2 3 5
8 13 21 34
55 89 144 233 377
*/

public class Pattern61 {
    public static void main(String[] args) {

        int n = 5;

        int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(a + " ");

                int next = a + b;
                a = b;
                b = next;
            }

            System.out.println();
        }
    }
}
