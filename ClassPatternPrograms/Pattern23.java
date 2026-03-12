package ClassPatternPrograms;
/*
EEEEE
DDDDD
CCCCC
BBBBB
AAAAA
*/
public class Pattern23 {
    public static void main(String[] args) {
        for (int i=5-1; i>=0; i--)
        {
            char ch = (char)('A'+ i);
            for (int j=1; j<=5; j++)
            {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
