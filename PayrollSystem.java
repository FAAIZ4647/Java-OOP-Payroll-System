import java.util.Scanner;

class Salary {

    private double basic;

    Salary(double basic) {
        this.basic = basic;
    }

    double calculateHRA() {
        return basic * 0.20;
    }

    double calculateDA() {
        return basic * 0.10;
    }

    double calculatePF() {
        return basic * 0.08;
    }

    double calculateNetSalary() {
        return basic + calculateHRA() + calculateDA() - calculatePF();
    }
}

class Employee {

    private int empId;
    private String empName;
    private Salary salary;

    Employee(int empId, String empName, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = new Salary(basicSalary);
    }

    void displayPayroll() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Net Salary: " + salary.calculateNetSalary());
    }
}

public class PayrollSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        Employee emp = new Employee(id, name, basic);
        emp.displayPayroll();
    }
}
