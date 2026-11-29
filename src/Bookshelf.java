import java.util.ArrayList;
import java.util.List;

/**
 * Manages the user's collection of Book objects and provides safe operations
 * for adding, updating, searching, and removing entries.
 */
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

    /**
     * Replaces the current book list, falling back to an empty list if null
     * (e.g., when loading an empty or newly created books.json file).
     */
    public void setBooks(List<Book> books) {
        this.books = (books != null) ? books : new ArrayList<>();
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    /**
     * Updates the page progress of a book at a given 0-based index.
     *
     * @return true if the index was valid and updated; false otherwise
     */
    public boolean updatePage(int index, int newPage) {
        if (index < 0 || index >= books.size()) {
            return false;
        }
        books.get(index).setCurrentPage(newPage);
        return true;
    }

    /**
     * Removes and returns the book at the specified 0-based index.
     *
     * @return the removed Book, or null if the index was invalid
     */
    public Book removeBook(int index) {
        if (index < 0 || index >= books.size()) {
            return null;
        }
        return books.remove(index);
    }

    /**
     * Performs a case-insensitive substring search across both book titles and authors.
     */
    public List<Book> searchBooks(String keyword) {
        List<Book> matches = new ArrayList<>();
        String query = keyword.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(query) ||
                b.getAuthor().toLowerCase().contains(query)) {
                matches.add(b);
            }
        }
        return matches;
    }

    /**
     * Prints all saved books to the console using 1-based numbering for user readability.
     */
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
