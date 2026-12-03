package OOPs;

//Creating simple studentApp using basic concept of how to create object of student
//How to call the student fields
//How to call the student methods
//In from main method

class Student {
    int rollNo;
    String name;

    void study() {
        System.out.println("Student is Studing...");
    }
}

public class StudentApp {
    public static void main(String[] args) {
        Student s = new Student();
        s.rollNo = 107;
        s.name = "Vijay";

        System.out.println("Student Roll Number: " + s.rollNo);
        System.out.println("Student Name is: " + s.name);

        s.study();
    }
}
