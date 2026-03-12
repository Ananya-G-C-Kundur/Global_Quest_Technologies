/*
*********
*       *
 *     *
  *   *
   * *
    *
   * *
  *   *
 *     *
*       *
*********
*/

public class Pattern45 {
    public static void main(String[] args) {

        int n = 5;
        int size = 2 * n - 1;

        for (int i = 1; i <= size; i++) {

            for (int j = 1; j <= size; j++) {

                if (i == 1 || i == size) {
                    System.out.print("*");
                }
                else if (j == i || j == size - i + 1) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
