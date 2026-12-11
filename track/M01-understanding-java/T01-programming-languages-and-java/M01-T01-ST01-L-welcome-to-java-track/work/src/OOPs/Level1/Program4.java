package OOPs.Level1;

class Mobile {
    String brand;
    String modelName;
    double price;

    void displayMobileDetails() {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Mobile Model Name: " + modelName);
        System.out.println("Mobile Price: " + price);
    }
}

public class Program4 {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.brand = "Redmi";
        m.modelName = "Note 9 pro";
        m.price = 20000.00;

        m.displayMobileDetails();
    }

}
