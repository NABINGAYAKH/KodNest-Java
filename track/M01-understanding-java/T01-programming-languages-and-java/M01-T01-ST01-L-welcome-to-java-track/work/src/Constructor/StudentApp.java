package Constructor;

class Student {
    String name;
    int age;
    double height;

    void input(String x, int y, double z) {
        name = x;
        age = y;
        height = z;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }
}

public class StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.input("Raja", 25, 4.5);
        s1.display();
    }
}
