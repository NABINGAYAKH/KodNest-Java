package Constructor;

class Student1 {
    String name;
    int age;
    double height;

    public Student1(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }

}

public class StudentApp2 {
    public static void main(String[] args) {
        Student1 s1 = new Student1("Raj", 18, 4.5);
        s1.display();
    }

}
