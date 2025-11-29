import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager lm = new LibraryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to City Library Digital Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Books");
            System.out.println("6. Sort Books");
            System.out.println("7. List All Books");
            System.out.println("8. List All Members");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        var b = lm.addBook(title, author, category);
                        System.out.println("Book added successfully with ID: " + b.getBookId());
                        break;
                    case "2":
                        System.out.print("Enter Member Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        var m = lm.addMember(name, email);
                        System.out.println("Member added successfully with ID: " + m.getMemberId());
                        break;
                    case "3":
                        System.out.print("Enter Book ID to issue: ");
                        int bid = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Member ID: ");
                        int mid = Integer.parseInt(sc.nextLine());
                        boolean issued = lm.issueBook(bid, mid);
                        System.out.println(issued ? "Book issued." : "Could not issue book (check availability and IDs).");
                        break;
                    case "4":
                        System.out.print("Enter Book ID to return: ");
                        int rb = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Member ID: ");
                        int rm = Integer.parseInt(sc.nextLine());
                        boolean returned = lm.returnBook(rb, rm);
                        System.out.println(returned ? "Book returned." : "Could not return book (check IDs and status).");
                        break;
                    case "5":
                        System.out.print("Enter search query (title/author/category): ");
                        String q = sc.nextLine();
                        List<Book> results = lm.searchBooks(q);
                        if (results.isEmpty()) System.out.println("No books found.");
                        else for (Book bx : results) bx.displayBookDetails();
                        break;
                    case "6":
                        System.out.println("Sort by: 1) Title 2) Author");
                        String s = sc.nextLine();
                        List<Book> sorted = s.equals("2") ? lm.sortBooksByAuthor() : lm.sortBooksByTitle();
                        for (Book sb : sorted) sb.displayBookDetails();
                        break;
                    case "7":
                        lm.listAllBooks();
                        break;
                    case "8":
                        lm.listAllMembers();
                        break;
                    case "9":
                        System.out.println("Saving data and exiting...");
                        lm.saveToFile();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
