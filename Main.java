import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (ch) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    Library.addBook(new Book(id, title, author, false));
                    break;

                case 2:
                    Library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = sc.nextLine();
                    Library.searchBook(searchTitle);
                    break;

                case 4:
                    System.out.print("Enter Book ID to Issue: ");
                    String issueId = sc.nextLine();
                    Library.issueBook(issueId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to Return: ");
                    String returnId = sc.nextLine();
                    Library.returnBook(returnId);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}