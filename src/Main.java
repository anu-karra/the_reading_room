import java.util.List;
import java.util.Scanner;

/**
 * Entry point for The Reading Room CLI application.
 * Coordinates user menu navigation, input validation, bookshelf operations,
 * and automatic JSON persistence.
 */
public class Main {
    private static final String DATA_FILE = "books.json";

    public static void main(String[] args) {
        StorageManager storage = new StorageManager(DATA_FILE);
        Bookshelf shelf = new Bookshelf();
        shelf.setBooks(storage.loadBooks());

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Welcome to The Reading Room ===");
        System.out.println("Loaded " + shelf.getBooks().size() + " book(s) from " + DATA_FILE + ".");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option (1-6): ");

            switch (choice) {
                case 1:
                    handleAddBook(scanner, shelf, storage);
                    break;
                case 2:
                    shelf.displayBooks();
                    break;
                case 3:
                    handleUpdatePage(scanner, shelf, storage);
                    break;
                case 4:
                    handleRemoveBook(scanner, shelf, storage);
                    break;
                case 5:
                    handleSearchBooks(scanner, shelf);
                    break;
                case 6:
                    running = false;
                    System.out.println("Goodbye! Happy reading.");
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Add a book");
        System.out.println("2. View bookshelf");
        System.out.println("3. Update current page");
        System.out.println("4. Remove a book");
        System.out.println("5. Search bookshelf");
        System.out.println("6. Exit");
    }

    /**
     * Prompts for new book details, adds the book to the shelf, and saves immediately.
     */
    private static void handleAddBook(Scanner scanner, Bookshelf shelf, StorageManager storage) {
        String title = readNonEmptyString(scanner, "Enter book title: ");
        String author = readNonEmptyString(scanner, "Enter author: ");
        int totalPages = readPositiveInt(scanner, "Enter total pages: ");
        int currentPage = readPageInRange(scanner, "Enter current page (0 to " + totalPages + "): ", totalPages);

        Book book = new Book(title, author, totalPages, currentPage);
        shelf.addBook(book);
        storage.saveBooks(shelf.getBooks());
        System.out.println("Added: " + book);
    }

    /**
     * Displays current books, validates the user's 1-based selection, updates page progress,
     * and persists the updated state to disk.
     */
    private static void handleUpdatePage(Scanner scanner, Bookshelf shelf, StorageManager storage) {
        if (shelf.isEmpty()) {
            System.out.println("Your bookshelf is empty. Add a book first.");
            return;
        }
        shelf.displayBooks();
        int bookNum = readInt(scanner, "Enter the book number to update: ");
        if (bookNum < 1 || bookNum > shelf.getBooks().size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book selected = shelf.getBooks().get(bookNum - 1);
        int newPage = readPageInRange(
            scanner,
            "Enter new page number (0 to " + selected.getTotalPages() + "): ",
            selected.getTotalPages()
        );

        shelf.updatePage(bookNum - 1, newPage);
        storage.saveBooks(shelf.getBooks());
        System.out.println("Updated: " + selected);
    }

    /**
     * Prompts for a book number to delete and saves the updated collection if found.
     */
    private static void handleRemoveBook(Scanner scanner, Bookshelf shelf, StorageManager storage) {
        if (shelf.isEmpty()) {
            System.out.println("Your bookshelf is empty. Nothing to remove.");
            return;
        }
        shelf.displayBooks();
        int bookNum = readInt(scanner, "Enter the book number to remove: ");

        Book removed = shelf.removeBook(bookNum - 1);
        if (removed != null) {
            storage.saveBooks(shelf.getBooks());
            System.out.println("Removed: " + removed.getTitle());
        } else {
            System.out.println("Invalid book number.");
        }
    }

    /**
     * Queries the bookshelf by title or author keyword and prints matching books.
     */
    private static void handleSearchBooks(Scanner scanner, Bookshelf shelf) {
        if (shelf.isEmpty()) {
            System.out.println("Your bookshelf is empty. Add a book first.");
            return;
        }
        String keyword = readNonEmptyString(scanner, "Enter title or author keyword to search: ");
        List<Book> matches = shelf.searchBooks(keyword);

        if (matches.isEmpty()) {
            System.out.println("No books matched \"" + keyword + "\".");
        } else {
            System.out.println("\n--- Search Results (" + matches.size() + ") ---");
            for (int i = 0; i < matches.size(); i++) {
                System.out.println((i + 1) + ". " + matches.get(i));
            }
        }
    }

    // Consume full line via nextLine() to avoid Scanner newline buffer bugs
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Total pages must be at least 1.");
        }
    }

    private static int readPageInRange(Scanner scanner, String prompt, int maxPages) {
        while (true) {
            int page = readInt(scanner, prompt);
            if (page >= 0 && page <= maxPages) {
                return page;
            }
            System.out.println("Please enter a page number between 0 and " + maxPages + ".");
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}
