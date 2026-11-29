import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    boolean issued;

    Book(String title) {
        this.title = title;
        this.issued = false;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter book title: ");
                String title = sc.nextLine();
                books.add(new Book(title));
                System.out.println("Book added!");

            } else if (choice == 2) {
                for (Book b : books) {
                    System.out.println(b.title + " - " +
                        (b.issued ? "Issued" : "Available"));
                }

            } else if (choice == 3 || choice == 4) {
                System.out.print("Enter book title: ");
                String title = sc.nextLine();
                boolean found = false;

                for (Book b : books) {
                    if (b.title.equalsIgnoreCase(title)) {
                        found = true;

                        if (choice == 3 && !b.issued) {
                            b.issued = true;
                            System.out.println("Book issued!");
                        } else if (choice == 4 && b.issued) {
                            b.issued = false;
                            System.out.println("Book returned!");
                        } else {
                            System.out.println("Invalid book status!");
                        }
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Book not found!");
                }

            } else if (choice == 5) {
                System.out.println("Thank you!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}