import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Enter Employee ID: ");
        emp.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        emp.name = sc.nextLine();

        System.out.print("Enter Employee Salary: ");
        emp.salary = sc.nextDouble();

        System.out.println("\nEmployee Details:");
        emp.display();

        sc.close();
    }
}