package Scanner;

import java.util.*;

public class InputProgram {
    // Using scanner getting byte, short, int, long, float, double, boolean
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // byte
        System.out.println("Enter byte value: ");
        byte a = sc.nextByte();
        System.out.println("Byte value is: " + a);

        // short
        System.out.println("Enter short value: ");
        short b = sc.nextShort();
        System.out.println("Short value is: " + b);

        // int
        System.out.println("Enter int value: ");
        int c = sc.nextInt();
        System.out.println("Integer value is: " + c);

        // long
        System.out.println("Enter long value: ");
        long d = sc.nextLong();
        System.out.println("Long value is: " + d);

        // float
        System.out.println("Enter float value: ");
        float e = sc.nextFloat();
        System.out.println("Float value is: " + e);

        // double
        System.out.println("Enter double value: ");
        double f = sc.nextDouble();
        System.out.println("Double value is: " + f);

        // boolean
        System.out.println("Enter boolean value: ");
        boolean g = sc.nextBoolean();
        System.out.println("Boolean value is: " + g);
    }
}
