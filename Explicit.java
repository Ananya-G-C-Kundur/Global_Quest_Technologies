public class Explicit {
    public static void main(String[] args) {
        long l1 = 129;
        System.out.println("long data : "+l1);
        System.out.println("-------------");
        int i1 = (int) l1;
        System.out.println("int data : "+i1);
        System.out.println("-------------");
        short s1 = (short) i1;
        System.out.println("Short data : "+s1);
        System.out.println("-------------");
        byte b1 = (byte) s1;
        System.out.println("byte data : "+b1);
        System.out.println("-------------");
        char c1 = (char) b1;
        System.out.println("Cahracter data : "+c1);
        System.out.println("-------------");
        double d1 = (double) c1;
        System.out.println("Double data : "+d1);
        System.out.println("-------------");
        float f1 = (float) d1;
        System.out.println("float data : "+f1);
        System.out.println("-------------");
    }
}
