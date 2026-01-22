package library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private List<String> borrowedBooks;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public String toFileString() {
        return id + "," + name + "," + String.join(";", borrowedBooks);
    }

    public static Member fromFile(String line) {
        String[] d = line.split(",");
        Member m = new Member(d[0], d[1]);
        if (d.length > 2 && !d[2].isEmpty()) {
            for (String isbn : d[2].split(";")) {
                m.borrowBook(isbn);
            }
        }
        return m;
    }
}
