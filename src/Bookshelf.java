import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
    private List<Book> books;

    public Bookshelf() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = (books != null) ? books : new ArrayList<>();
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    public boolean updateStatus(int index, String newStatus) {
        if (index < 0 || index >= books.size()) {
            return false;
        }
        books.get(index).setStatus(newStatus);
        return true;
    }

    public Book removeBook(int index) {
        if (index < 0 || index >= books.size()) {
            return null;
        }
        return books.remove(index);
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Your bookshelf is currently empty.");
            return;
        }
        System.out.println("\n--- Your Bookshelf ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }
}
