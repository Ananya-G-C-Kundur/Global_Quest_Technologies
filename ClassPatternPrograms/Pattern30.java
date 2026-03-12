package ClassPatternPrograms;
/*
ONMLK
JIHG
FED
CB
A
*/
public class Pattern30 {
    public static void main(String[] args) {
        int total = 5*(5+1)/2;
        char ch = (char)('A' + total - 1);

        for (int i=5; i>=1; i--)
        {
            for (int j=1; j<=i; j++)
            {
                System.out.print(ch);
                ch--;
            }
            System.out.println();
        }
    }
}
