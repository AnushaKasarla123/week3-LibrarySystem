package library;

import java.time.LocalDate;

public class Book {

    private String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;
    private String borrowedBy;
    private LocalDate dueDate;
    private String reservedBy;

    // ✅ Constructor
    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
        this.borrowedBy = null;
        this.dueDate = null;
        this.reservedBy = null;
    }

    // ✅ Getters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public LocalDate getDueDate() { return dueDate; }

    // ✅ Borrow book
    public void borrow(String memberId) {
        this.available = false;
        this.borrowedBy = memberId;
        this.dueDate = LocalDate.now().plusDays(14);
    }

    // ✅ Return book with fine calculation
    public double returnBook() {
        this.available = true;
        this.borrowedBy = null;

        double fine = 0;
        if (dueDate != null && LocalDate.now().isAfter(dueDate)) {
            long daysLate = LocalDate.now().toEpochDay() - dueDate.toEpochDay();
            fine = daysLate * 5; // ₹5 per day
        }
        this.dueDate = null;
        return fine;
    }

    // ✅ Overdue check
    public boolean isOverdue() {
        return dueDate != null && LocalDate.now().isAfter(dueDate);
    }

    // ✅ Reserve book
    public void reserve(String memberId) {
        this.reservedBy = memberId;
    }

    // ✅ Convert object → file string
    public String toFileString() {
        return isbn + "," +
               title + "," +
               author + "," +
               year + "," +
               available + "," +
               borrowedBy + "," +
               dueDate + "," +
               reservedBy;
    }

    // ✅ Convert file string → object
    public static Book fromFile(String line) {
        String[] d = line.split(",");

        Book b = new Book(
                d[0],                // ISBN
                d[1],                // Title
                d[2],                // Author
                Integer.parseInt(d[3]) // Year
        );

        b.available = Boolean.parseBoolean(d[4]);
        b.borrowedBy = d[5].equals("null") ? null : d[5];
        b.dueDate = d[6].equals("null") ? null : LocalDate.parse(d[6]);
        b.reservedBy = d.length > 7 && !d[7].equals("null") ? d[7] : null;

        return b;
    }

    // ✅ Display format (matches your required output)
    @Override
    public String toString() {
        return "ISBN: " + isbn +
               " | Title: " + title +
               " | Author: " + author +
               " | Year: " + year +
               " | " + (available ? "Available" : "Borrowed by: " + borrowedBy);
    }
}
