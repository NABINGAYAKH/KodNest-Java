package OOPs.Level1;

class Rectangle {
    int length;
    int breadth;

    void calculateArea() {
        int total = length * breadth;
        System.out.println("Rectangle area: " + total);
    }
}

public class Program5 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.length = 7;
        r.breadth = 5;
        r.calculateArea();
    }

}
