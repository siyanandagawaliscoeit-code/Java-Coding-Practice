import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                students.add(name);
                System.out.println("Student added successfully!");

            } else if (choice == 2) {
                System.out.println("Students: " + students);

            } else if (choice == 3) {
                System.out.print("Enter student name to delete: ");
                String name = sc.nextLine();

                if (students.remove(name)) {
                    System.out.println("Student deleted!");
                } else {
                    System.out.println("Student not found!");
                }

            } else if (choice == 4) {
                System.out.println("Thank you!");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}