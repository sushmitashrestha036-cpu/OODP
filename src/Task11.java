import java.util.ArrayList;

public class Task11 {
    public static void main(String[] args) {

        // Creating Book objects independently
        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Programming");

        // Creating Library object
        Library library = new Library();

        // Adding existing books to Library
        library.addBook(b1);
        library.addBook(b2);

        System.out.println("Books in Library:");
        library.displayBooks();

        // Removing Library reference
        library = null;

        System.out.println("\nAfter removing Library:");

        // Books still exist independently
        b1.display();
        b2.display();
    }
}
class Book {
    String title;

    Book(String title) {
        this.title = title;
    }

    void display() {
        System.out.println("Book: " + title);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    void displayBooks() {
        for (Book book : books) {
            book.display();
        }
    }
}

