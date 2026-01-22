package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Books");
            System.out.println("4. Register Member");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Statistics");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
     case 1 -> {
    System.out.println("\n--- ADD NEW BOOK ---");

    System.out.print("Enter ISBN           : ");
    String isbn = sc.nextLine().trim();

    System.out.print("Enter Book Title     : ");
    String title = sc.nextLine().trim();

    System.out.print("Enter Author Name    : ");
    String author = sc.nextLine().trim();

    System.out.print("Enter Published Year : ");
    int year;
    try {
        year = Integer.parseInt(sc.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("❌ Invalid year. Book not added.");
        break;
    }

    if (isbn.isEmpty() || title.isEmpty() || author.isEmpty()) {
        System.out.println("❌ Fields cannot be empty.");
        break;
    }

    // ✅ FIXED CONSTRUCTOR CALL
    Book book = new Book(isbn, title, author, year);
    library.addBook(book);

     

                }
                case 2 -> library.displayBooks();
                case 3 -> {
                    System.out.print("Search: ");
                    library.searchBooks(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("ID: ");
                    library.registerMember(new Member(sc.nextLine(), sc.nextLine()));
                }
  case 5 -> {
    System.out.println("\n--- BORROW BOOK ---");
    library.showAvailableBooks();

    System.out.print("\nEnter Book ISBN : ");
    String isbn = sc.nextLine().trim();

    System.out.print("Enter Member ID : ");
    String memberId = sc.nextLine().trim();

    library.borrowBook(isbn, memberId);
}

                case 6 -> library.returnBook(sc.nextLine(), sc.nextLine());
                case 7 -> library.statistics();
                case 8 -> { return; }
            }
        }
    }
}
