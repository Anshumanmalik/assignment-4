import java.util.ArrayList;
import java.util.List;

public class Member {
    private int memberId;
    private String name;
    private String email;
    private List<Integer> issuedBooks;

    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.issuedBooks = new ArrayList<>();
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Integer> getIssuedBooks() { return issuedBooks; }

    public void displayMemberDetails() {
        System.out.printf("ID: %d | Name: %s | Email: %s | IssuedBooks: %s\n",
                memberId, name, email, issuedBooks.toString());
    }

    public void addIssuedBook(int bookId) {
        if (!issuedBooks.contains(bookId)) issuedBooks.add(bookId);
    }

    public void returnIssuedBook(int bookId) {
        issuedBooks.remove(Integer.valueOf(bookId));
    }

    public String serialize() {
        // Format: id|name|email|comma-separated-bookids
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < issuedBooks.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(issuedBooks.get(i));
        }
        return String.format("%d|%s|%s|%s", memberId, escape(name), escape(email), sb.toString());
    }

    public static Member deserialize(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 4) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            String name = unescape(parts[1]);
            String email = unescape(parts[2]);
            Member m = new Member(id, name, email);
            String books = parts[3];
            if (!books.isEmpty()) {
                for (String s : books.split(",")) {
                    if (!s.isEmpty()) m.addIssuedBook(Integer.parseInt(s));
                }
            }
            return m;
        } catch (Exception e) {
            return null;
        }
    }

    private static String escape(String s) {
        return s.replace("|", "\\|");
    }
    private static String unescape(String s) {
        return s.replace("\\|", "|");
    }
}
