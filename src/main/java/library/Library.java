package library;

import java.util.List;

public class Library {

    private List<Book> books;
    private List<Member> members;
    private FileHandler fileHandler;

    // ================= CONSTRUCTOR =================
    public Library() {
        fileHandler = new FileHandler();
        books = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
    }

    // ================= ADD BOOK =================
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                System.out.println("❌ Book with this ISBN already exists.");
                return;
            }
        }

        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("✅ Book added successfully!");
    }

    // ================= REGISTER MEMBER =================
    public void registerMember(Member member) {

        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                System.out.println("❌ Member with this ID already exists.");
                return;
            }
        }

        members.add(member);
        fileHandler.saveMembers(members);
        System.out.println("✅ Member registered successfully!");
    }

    // ================= DISPLAY BOOKS =================
    public void displayBooks() {
        System.out.println("\n=== ALL BOOKS ===");
        System.out.println("Total books: " + books.size());
        System.out.println("--------------------------------------------------------------------------------");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        int i = 1;
        for (Book b : books) {
            System.out.println(i++ + ". " + b);
        }
    }

    // ================= SHOW AVAILABLE BOOKS (NEW) =================
    public void showAvailableBooks() {
        System.out.println("\nAvailable Books (Use ISBN to borrow):");
        boolean found = false;

        for (Book b : books) {
            if (b.isAvailable()) {
                System.out.println("ISBN: " + b.getIsbn() + " | Title: " + b.getTitle());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books are currently available for borrowing.");
        }
    }

    // ================= SEARCH BOOKS =================
    public void searchBooks(String key) {
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(key.toLowerCase()) ||
                b.getAuthor().toLowerCase().contains(key.toLowerCase()) ||
                b.getIsbn().equals(key)) {

                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ No books found for: " + key);
        }
    }

    // ================= BORROW BOOK =================
    public void borrowBook(String isbn, String memberId) {

        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("❌ Book not found.");
            return;
        }

        if (member == null) {
            System.out.println("❌ Member not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("❌ Book is already borrowed.");
            return;
        }

        book.borrow(memberId);
        member.borrowBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("✅ Book borrowed successfully.");
        System.out.println("📅 Due Date: " + book.getDueDate());
    }

    // ================= RETURN BOOK =================
    public void returnBook(String isbn, String memberId) {

        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null || member == null) {
            System.out.println("❌ Invalid book or member.");
            return;
        }

        double fine = book.returnBook();
        member.returnBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("✅ Book returned successfully.");
        System.out.println("💰 Fine to pay: ₹" + fine);
    }

    // ================= STATISTICS =================
    public void statistics() {

        long available = books.stream().filter(Book::isAvailable).count();
        long borrowed = books.size() - available;
        long overdue = books.stream().filter(Book::isOverdue).count();

        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + available);
        System.out.println("Borrowed Books: " + borrowed);
        System.out.println("Registered Members: " + members.size());
        System.out.println("Overdue Books: " + overdue);
    }

    // ================= HELPER METHODS =================
    private Book findBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    private Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }
}
