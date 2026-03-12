package ClassPatternPrograms;
/*
AAAA
BBBB
CCCC
DDDD
*/
public class Pattern22 {
    public static void main(String args[])
        {
            for (int i=0; i<5; i++)
            {
                char character =(char)('A'+i);
                for (int j=1; j<=5; j++)
                {
                    System.out.print(character);
                }
                System.out.println();
            }
        }
}
