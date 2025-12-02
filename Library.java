import java.io.*;
import java.util.*;

public class Library {
    private static final String FILE_NAME = "books.txt";

    // Read all books
    public static List<Book> readBooks() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                books.add(Book.fromString(line));
            }
        } catch (IOException e) {
            // Ignore if file doesn’t exist
        }
        return books;
    }

    // Write all books
    public static void writeBooks(List<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book b : books) {
                bw.write(b.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Add a new book
    public static void addBook(Book book) {
        List<Book> books = readBooks();
        books.add(book);
        writeBooks(books);
        System.out.println("✅ Book added successfully!");
    }

    // View all books
    public static void viewBooks() {
        List<Book> books = readBooks();
        System.out.println("\n--- Library Books ---");
        for (Book b : books) {
            System.out.println("ID: " + b.getId() + ", Title: " + b.getTitle() +
                               ", Author: " + b.getAuthor() +
                               ", Issued: " + (b.isIssued() ? "Yes" : "No"));
        }
    }

    // Search a book
    public static void searchBook(String title) {
        List<Book> books = readBooks();
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("✅ Found: " + b.getTitle() + " by " + b.getAuthor());
                found = true;
                break;
            }
        }
        if (!found) System.out.println("❌ Book not found!");
    }

    // Issue a book
    public static void issueBook(String id) {
        List<Book> books = readBooks();
        boolean issued = false;

        for (Book b : books) {
            if (b.getId().equals(id) && !b.isIssued()) {
                b.setIssued(true);
                issued = true;
                break;
            }
        }

        if (issued) {
            writeBooks(books);
            System.out.println("📘 Book issued successfully!");
        } else {
            System.out.println("❌ Book not available or already issued!");
        }
    }

    // Return a book
    public static void returnBook(String id) {
        List<Book> books = readBooks();
        boolean returned = false;

        for (Book b : books) {
            if (b.getId().equals(id) && b.isIssued()) {
                b.setIssued(false);
                returned = true;
                break;
            }
        }

        if (returned) {
            writeBooks(books);
            System.out.println("📗 Book returned successfully!");
        } else {
            System.out.println("❌ Invalid book ID or book not issued!");
        }
    }
}