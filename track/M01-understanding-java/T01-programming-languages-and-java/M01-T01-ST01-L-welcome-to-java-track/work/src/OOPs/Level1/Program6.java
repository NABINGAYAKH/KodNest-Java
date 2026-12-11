package OOPs.Level1;

class ElectricityBill {
    String customerName;
    int meterNumber;
    int numberOfUnitsConsumed;

    void calculateBill() {
        int total = numberOfUnitsConsumed * 7;
        System.out.println("Total Bill: " + total);
    }

    void customerDetails() {
        System.out.println("Customer name: " + customerName);
        System.out.println("Customer meterNumber: " + meterNumber);
        System.out.println("Customer number of units consumed: " + numberOfUnitsConsumed);
    }

}

public class Program6 {
    public static void main(String[] args) {
        ElectricityBill b = new ElectricityBill();
        b.customerName = "Partick";
        b.meterNumber = 45;
        b.numberOfUnitsConsumed = 8;

        b.customerDetails();
        b.calculateBill();
    }
}
