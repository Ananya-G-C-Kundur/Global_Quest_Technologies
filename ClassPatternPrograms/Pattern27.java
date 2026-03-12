package ClassPatternPrograms;
/*
ABCDE
ABCD
ABC
AB
A
*/
public class Pattern27 {
    public static void main(String[] args) {
        for (int i=5; i>=0; i--)
        {
            for (int j=0; j<=i-1; j++)
            {
                char ch = (char) ('A' + j);
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
