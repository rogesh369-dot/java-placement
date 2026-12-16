
import java.util.ArrayList;

class LibraryItem {
    int id;
    String title;
    int year;
    static int totalItems = 0;
    LibraryItem() {
        id = 0;
        title = "Unknown";
        year = 0;
        totalItems++;
        System.out.println("LibraryItem default constructor called");
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
        System.out.println("LibraryItem parameterized constructor called");
    }

    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        totalItems++;
        System.out.println("LibraryItem copy constructor called");
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;
    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }
    Book(Book b) {
        super(b);
        this.author = b.author;
        this.pages = b.pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year, String author, int pages, int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);
        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double lateFee(int days) {
        return -1;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );
        Book b2 = new Book();
        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science Encyclopedia", 2023,
            "John Smith", 800, 3, true
        );

        Magazine m1 = new Magazine(
            103, "Technology Today", 2025,
            15, "Tech Publications"
        );
        Book b3 = new Book(b1);
        items.add(b1);
        items.add(b2);
        items.add(r1);
        items.add(m1);
        items.add(b3);
        int delayDays = 5;
        System.out.println("\n===== LIBRARY CATALOGUE =====");
        for (LibraryItem item : items) {
            System.out.println("\n----------------------");
            item.display();
            double fee = item.lateFee(delayDays);
            if (fee == -1) {
                System.out.println("Late Fee: Cannot be borrowed");
            } else {
                System.out.println("Late Fee for " +
                        delayDays + " days: Rs. " + fee);
            }
        }

        System.out.println("\n----------------------");
        System.out.println("Total Library Items Created: " + LibraryItem.totalItems);
    }
}
