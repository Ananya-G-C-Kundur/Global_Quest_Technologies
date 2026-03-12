package ClassPatternPrograms;
/*
A
BB
CCC
DDDD
EEEEE
*/
public class Pattern25 {
    public static void main(String[] args)
    {
        for (int i=1; i<=5; i++)
        {
            char ch = (char)('A' + (i-1));
            for (int j=1; j<=i; j++)
            {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
