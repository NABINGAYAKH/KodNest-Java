package OOPs.Level1;

class Car {
    String brand;
    String model;
    String color;
    double price;

    void displayCarDetails() {
        System.out.println("Car brand: " + brand);
        System.out.println("Car model: " + model);
        System.out.println("Car color: " + color);
        System.out.println("Car price: " + price);
    }
}

public class Program10 {

    public static void main(String[] args) {
        Car c = new Car();
        c.brand = "Audi";
        c.model = "Top Class";
        c.color = "Black";
        c.price = 2400000;
        c.displayCarDetails();
    }
}
