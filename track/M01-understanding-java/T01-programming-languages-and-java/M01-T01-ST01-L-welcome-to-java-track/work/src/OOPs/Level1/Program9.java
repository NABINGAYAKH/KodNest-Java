package OOPs.Level1;

class StudentMarks {
    String studentName;
    int mark1;
    int mark2;
    int mark3;

    void calculateTotal() {
        int total = mark1 + mark2 + mark3;
        System.out.println("Student total mark: " + total);
    }

    void calculateAverage() {
        int avg = (mark1 + mark2 + mark3) / 3;
        System.out.println("Student average mark: " + avg);
    }

    void displayStudentDetails() {
        System.out.println("Student name: " + studentName);
        System.out.println("Student mark1: " + mark1);
        System.out.println("Student mark2: " + mark2);
        System.out.println("Student mark3: " + mark3);
    }
}

public class Program9 {

    public static void main(String[] args) {

        StudentMarks s = new StudentMarks();
        s.studentName = "Ajay";
        s.mark1 = 77;
        s.mark2 = 78;
        s.mark3 = 90;

        s.displayStudentDetails();
        s.calculateTotal();
        s.calculateAverage();
    }
}
