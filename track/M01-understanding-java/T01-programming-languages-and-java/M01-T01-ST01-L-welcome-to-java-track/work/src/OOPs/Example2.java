package OOPs;

import java.util.*;

class Restaurant {
    String customerName;

    void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
    }

    void calculateBill(int price1) {
        System.out.println("One Items Bill: " + price1);
    }

    void calculateBill(int price1, int price2) {
        int total = price1 + price2;
        System.out.println("Two Items Bill: " + total);
    }

    void calculateBill(int price1, int price2, int price3) {
        int total = price1 + price2 + price3;
        System.out.println("Three Items Bill: " + total);
    }

}

public class Example2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String customerName = scanner.nextLine();
        int price1 = scanner.nextInt();
        int price2 = scanner.nextInt();
        int price3 = scanner.nextInt();

        Restaurant r = new Restaurant();
        r.setCustomerName(customerName);
        r.displayCustomer();
        r.calculateBill(price1);
        r.calculateBill(price1, price2);
        r.calculateBill(price1, price2, price3);
        scanner.close();
    }
}

/*
 * Sample Input:
 * 
 * Rahul Kumar
 * 120
 * 150
 * 200
 * 
 */