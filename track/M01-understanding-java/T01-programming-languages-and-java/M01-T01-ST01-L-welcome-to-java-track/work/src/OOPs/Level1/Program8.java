package OOPs.Level1;

class Product {
    String productName;
    int productId;
    double price;
    int quantity;

    void calculateTotalPrice() {
        double total = price * quantity;
        System.out.println("Total Price of product: " + total);
    }
}

public class Program8 {
    public static void main(String[] args) {
        Product p = new Product();
        p.productName = "Perfume";
        p.productId = 101;
        p.price = 999;
        p.quantity = 2;

        p.calculateTotalPrice();
    }
}
