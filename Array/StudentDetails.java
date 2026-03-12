import java.util.Scanner;
public class StudentDetails{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Students : ");
        int n = sc.nextInt();

        String names[] = new String[n];
        System.out.println("Collection the Student Names ");
        for (int i=0; i<names.length;i++)
        {
            System.out.println("Enter the name of student : "+(i+1));
            names[i] = sc.next();
        }
        System.out.println("Students Names collected");
        System.out.println("---------------");

        int marks[] = new int[n];
        System.out.println("Collection the Student Marks ");
        for (int i=0; i<marks.length;i++)
        {
            System.out.println("Enter the Marks of student : "+(i+1));
            marks[i] = sc.nextInt();
        }
        System.out.println("Students Marks collected");
        System.out.println("---------------------");

        System.out.println("Student details ");
        for (int i=0; i<marks.length;i++)
        {
            System.out.println(names[i]+"\t-----------\t"+marks[i]);
        }

        sc.close();
    }
}