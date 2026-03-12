package ClassPatternPrograms;
/*
A
AB
ABC
ABCD
ABCDE
*/
public class Pattern24 {
    public static void main(String[] args) {
        for (int i=1; i<=5; i++)
        {
            for (int j=0; j<=i-1; j++)
            {
                char ch = (char)('A'+j);
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
