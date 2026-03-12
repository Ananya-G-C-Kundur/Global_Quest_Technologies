public class Implicit{
    public static void main(String[] args) {
        byte b1 = 126;
        System.out.println("Byte data : "+b1);
        System.out.println("-------------");
        short s1 = b1; // Implicit type casting
        System.out.println("Short data : "+s1);
        System.out.println("-------------");
        int i1 = s1;// Implicit type casting
        System.out.println("Integer data : "+i1);
        System.out.println("-------------");
        long l1 = i1; // Implicit type casting
        System.out.println("Long data : "+l1);
        System.out.println("-------------");

        float f1 = 123.456f;
        System.out.println("Float data : "+f1);
        System.out.println("-------------");
        double d1 = f1; // Implicit type casting
        System.out.println("Double data : "+d1);
        System.out.println("-------------");

        System.out.println("-----------------------------------");

        long l2 = s1;
        System.out.println("long data : "+l2);
        System.out.println("-------------");
        double d2 = l1;
        System.out.println("Double data : "+d2);
        System.out.println("-------------");

        char c1 = 'r';
        System.out.println("character data : "+c1);
        System.out.println("-------------");
        int i2 = c1;
        System.out.println("int data : "+i2);
        System.out.println("-------------");
    }
}