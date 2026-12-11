package OOPs.Level1;

class Employee {
    int empId;
    String name;
    double monthlySal;

    void calculateAnnualSalary() {
        double annualSal = 12 * monthlySal;
        System.out.println("Annual Salary: " + annualSal);
    }

    void employeeDetails() {
        System.out.println("Employee Id: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Monthly Salary: " + monthlySal);
    }

}

public class Program3 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.empId = 101;
        e.name = "Kunal";
        e.monthlySal = 12000;

        e.employeeDetails();
        e.calculateAnnualSalary();
    }

}
