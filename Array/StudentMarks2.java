import java.util.Scanner;
public class StudentMarks2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Classes :");
        int cls = sc.nextInt();

        int arr[][] = new int[cls][];

        String names[][] = new String[cls][];

        // Jagged Array
        for (int i=0; i<cls; i++)
        {
            System.out.println("Enter the number of Students in Class number :"+(i+1));
            int stu = sc.nextInt();
            names[i] = new String[stu];
            arr[i] = new int[stu];
        }

        //Collecting Student names
        for (int i=0; i<names.length; i++)
        {
            System.out.println("Enter the name of classroom number :"+(i+1));
            for (int j=0; j<names[i].length; j++)
            {
                System.out.println("Enter the name of student number "+(j+1));
                names[i][j] = sc.next();
            }
        }

        // Collecting the marks
        for (int i=0; i<arr.length; i++)
        {
            System.out.println("Enter the marks of classroom number :"+(i+1));
            for (int j=0; j<arr[i].length; j++)
            {
                System.out.println("Enter the marks of student name "+names[i][j]);
                arr[i][j] = sc.nextInt();
            }
        }

        // Displaying the marks
        for (int i=0; i<arr.length; i++)
        {
            System.out.println("The marks of classroom number :"+(i+1));
            for (int j=0; j<arr[i].length; j++)
            {
                System.out.println("The marks of student "+names[i][j]+ " is " +arr[i][j]);
            }
        }

        System.out.println("Successfully collected the marks of the students of each class");

        sc.close();

    }
}
