public class WrapperClass {
    public static void main(String[] args) {
        // Primitive data types
        byte b1 = 127;
        short s1 = 1278;
        int i1 = 123456;
        long l1 = 123456789l;
        float f1 = 1233.99f;
        double d1 = 12375856.678;
        char c1 = 'A';

        // Non primitive data types
        Byte b2 = new Byte(b1); // depricative class --- was thier in privious version but mark it to remove in the future versions
        System.out.println(b2);
        System.out.println("-------");
        Short s2 = new Short(s1);
        System.out.println(s2);
        System.out.println("-------");
        Integer i2 = new Integer(i1);
        System.out.println(i2);
        System.out.println("-------");
        Long l2 = new Long(l1);
        System.out.println(l2);
        System.out.println("-------");
        Float f2 = new Float(f1);
        System.out.println(f2);
        System.out.println("-------");
        Double d2 = new Double(d1);
        System.out.println(d2);
        System.out.println("-------");
        Character c2 = new Character(c1);
        System.out.println(c2);
        System.out.println("-------");
    }
}
