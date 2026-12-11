package OOPs.Level1;

class Student {
    String name;
    int rollNumber;
    int age;

    void displayStudentDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student RollNumber: " + rollNumber);
        System.out.println("Student age: " + age);
    }

}

public class Program1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Ankitha";
        s.rollNumber = 101;
        s.age = 20;

        s.displayStudentDetails();

    }
}
