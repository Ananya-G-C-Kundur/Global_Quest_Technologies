/*
2
3 5
7 11 13
17 19 23 29
31 37 41 43 47
*/

public class Pattern60 {
    // Function to check prime
    static boolean isPrime(int num) {
        if (num < 2) return false;

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        int n = 5;
        int number = 2;

        for (int i = 1; i <= n; i++) {

            int count = 0;

            while (count < i) {

                if (isPrime(number)) {
                    System.out.print(number + " ");
                    count++;
                }

                number++;
            }

            System.out.println();
        }
    }
}
