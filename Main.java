import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Display All Members");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1: {
                    System.out.print("Enter book ID: ");
                    int bookId = readInt(scanner);
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    break;
                }
                case 2: {
                    System.out.print("Enter member ID: ");
                    int memberId = readInt(scanner);
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter member type (1-Student, 2-Faculty): ");
                    int type = readInt(scanner);
                    if (type == 1) {
                        library.addMember(new StudentMember(memberId, name));
                    } else if (type == 2) {
                        library.addMember(new FacultyMember(memberId, name));
                    } else {
                        System.out.println("Invalid member type.");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter book ID: ");
                    int bookId = readInt(scanner);
                    System.out.print("Enter member ID: ");
                    int memberId = readInt(scanner);
                    library.issueBook(bookId, memberId);
                    break;
                }
                case 4: {
                    System.out.print("Enter member ID: ");
                    int memberId = readInt(scanner);
                    System.out.print("Enter days late (0 if on time): ");
                    int daysLate = readInt(scanner);
                    library.returnBook(memberId, daysLate);
                    break;
                }
                case 5:
                    library.displayBooks();
                    break;
                case 6:
                    library.displayMembers();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
