package Scanner;

import java.util.*;

public class Program2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Using scanner getting a, b value from user and adding the result and show
        System.out.println("Enter a:");
        int a = sc.nextInt();

        System.out.println("Enter b:");
        int b = sc.nextInt();

        int res = a + b;
        System.out.println("Addition result is: " + res);

    }
}
