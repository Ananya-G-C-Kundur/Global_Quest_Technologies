package ClassPatternPrograms;
/*
EEEEE
DDDD
CCC
BB
A
*/
public class Pattern26 {
    public static void main(String[] args) {
        for (int i=5; i>=0; i--)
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
