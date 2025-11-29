import java.util.Objects;

public class Book implements Comparable<Book> {
    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean isIssued;

    public Book(int bookId, String title, String author, String category, boolean isIssued) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isIssued = isIssued;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }

    public void markAsIssued() { isIssued = true; }
    public void markAsReturned() { isIssued = false; }

    public String serialize() {
        // Format: id|title|author|category|isIssued
        return String.format("%d|%s|%s|%s|%b", bookId, escape(title), escape(author), escape(category), isIssued);
    }

    public static Book deserialize(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 5) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            String title = unescape(parts[1]);
            String author = unescape(parts[2]);
            String category = unescape(parts[3]);
            boolean issued = Boolean.parseBoolean(parts[4]);
            return new Book(id, title, author, category, issued);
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

    public void displayBookDetails() {
        System.out.printf("ID: %d | Title: %s | Author: %s | Category: %s | Issued: %s\n",
                bookId, title, author, category, isIssued ? "Yes" : "No");
    }

    @Override
    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book b = (Book) o;
        return bookId == b.bookId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }
}
