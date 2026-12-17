
class Book {
    static int totalBooks = 0;
    String isbn;
    String title;
    String author;
    static {
        System.out.println("Library Book Management System is Ready!");
        System.out.println("------------------------------------------");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("--------------------------");
    }

    static void displayTotalBooks() {
        System.out.println("Total Books in Library: " + totalBooks);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==========================");
        Book b1 = new Book("ISBN101", "Java Programming", "James Gosling");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido van Rossum");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis Ritchie");
        Book b4 = new Book("ISBN104", "Web Development", "Jon Duckett");
        System.out.println("\nBOOK DETAILS");
        b1.display();
        b2.display();
        b3.display();
        b4.display();
        System.out.println("LIBRARY BOOK COUNT");
        Book.displayTotalBooks();
    }
}
