import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class LibraryManager {
    private Map<Integer, Book> books;
    private Map<Integer, Member> members;
    private Set<String> categories;
    private final String booksFile = "data/books.txt";
    private final String membersFile = "data/members.txt";
    private int nextBookId = 100;
    private int nextMemberId = 200;

    public LibraryManager() {
        books = new HashMap<>();
        members = new HashMap<>();
        categories = new HashSet<>();
        ensureDataDir();
        loadFromFile();
        updateNextIds();
    }

    private void ensureDataDir() {
        File d = new File("data");
        if (!d.exists()) d.mkdirs();
    }

    private void updateNextIds() {
        if (!books.isEmpty()) {
            int max = Collections.max(books.keySet());
            nextBookId = Math.max(nextBookId, max + 1);
        }
        if (!members.isEmpty()) {
            int max = Collections.max(members.keySet());
            nextMemberId = Math.max(nextMemberId, max + 1);
        }
    }

    public Book addBook(String title, String author, String category) {
        Book b = new Book(nextBookId++, title, author, category, false);
        books.put(b.getBookId(), b);
        categories.add(category);
        saveToFile();
        return b;
    }

    public Member addMember(String name, String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        Member m = new Member(nextMemberId++, name, email);
        members.put(m.getMemberId(), m);
        saveToFile();
        return m;
    }

    public boolean issueBook(int bookId, int memberId) {
        Book b = books.get(bookId);
        Member m = members.get(memberId);
        if (b == null || m == null) return false;
        if (b.isIssued()) return false;
        b.markAsIssued();
        m.addIssuedBook(bookId);
        saveToFile();
        return true;
    }

    public boolean returnBook(int bookId, int memberId) {
        Book b = books.get(bookId);
        Member m = members.get(memberId);
        if (b == null || m == null) return false;
        if (!b.isIssued()) return false;
        b.markAsReturned();
        m.returnIssuedBook(bookId);
        saveToFile();
        return true;
    }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q) ||
                        b.getAuthor().toLowerCase().contains(q) ||
                        b.getCategory().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> sortBooksByTitle() {
        List<Book> list = new ArrayList<>(books.values());
        Collections.sort(list);
        return list;
    }

    public List<Book> sortBooksByAuthor() {
        List<Book> list = new ArrayList<>(books.values());
        Collections.sort(list, Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
        return list;
    }

    public void loadFromFile() {
        // Load books
        File bf = new File(booksFile);
        if (bf.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(bf))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Book b = Book.deserialize(line);
                    if (b != null) {
                        books.put(b.getBookId(), b);
                        categories.add(b.getCategory());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error loading books: " + e.getMessage());
            }
        }
        // Load members
        File mf = new File(membersFile);
        if (mf.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(mf))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Member m = Member.deserialize(line);
                    if (m != null) members.put(m.getMemberId(), m);
                }
            } catch (IOException e) {
                System.err.println("Error loading members: " + e.getMessage());
            }
        }
    }

    public void saveToFile() {
        // Save books
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(booksFile))) {
            for (Book b : books.values()) {
                bw.write(b.serialize());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
        // Save members
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(membersFile))) {
            for (Member m : members.values()) {
                bw.write(m.serialize());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }

    // Utility methods for demo / testing
    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books.values()) b.displayBookDetails();
    }

    public void listAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members available.");
            return;
        }
        for (Member m : members.values()) m.displayMemberDetails();
    }

    public Optional<Book> getBookById(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public Optional<Member> getMemberById(int id) {
        return Optional.ofNullable(members.get(id));
    }
}
