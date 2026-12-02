package Scanner;

import java.util.Scanner;

public class Program3 {
    // nextLine() problem

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: " + age);

        System.out.println("Enter your height: ");
        float height = sc.nextFloat();
        System.out.println("Your height is: " + height);

        // here without nextLine() it consider as integer so use line() for next String
        // will coming
        sc.nextLine();
        System.out.println("Enter your full name: ");
        String fNmae = sc.nextLine();
        System.out.println("Your full name is: " + fNmae);

    }
}
