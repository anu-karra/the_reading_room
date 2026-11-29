import java.time.LocalDate;

/**
 * Represents a single book on the user's digital bookshelf, tracking page progress,
 * milestone labels, and shelf status.
 */
public class Book {
    private String title;
    private String author;
    private int currentPage;
    private int totalPages;
    private String status;
    private String dateAdded;

    /**
     * Creates a new Book entry and initializes its reading status based on starting page progress.
     *
     * @param title       the title of the book
     * @param author      the author of the book
     * @param totalPages  total page count (enforced to a minimum of 1 to prevent division by zero)
     * @param currentPage starting page number (automatically clamped between 0 and totalPages)
     */
    public Book(String title, String author, int totalPages, int currentPage) {
        this.title = title;
        this.author = author;
        this.totalPages = Math.max(1, totalPages); // Prevent division by zero
        this.dateAdded = LocalDate.now().toString();
        setCurrentPage(currentPage);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public String getStatus() {
        return status;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    /**
     * Updates the current page count and automatically syncs the book's shelf status.
     *
     * @param currentPage the new page number, clamped to [0, totalPages]
     */
    public void setCurrentPage(int currentPage) {
        // Clamp page number so it never drops below 0 or exceeds totalPages
        this.currentPage = Math.max(0, Math.min(currentPage, this.totalPages));
        syncStatusFromPages();
    }

    /**
     * Calculates completion percentage rounded to the nearest whole number.
     */
    public int getProgressPercent() {
        return (int) Math.round((currentPage * 100.0) / totalPages);
    }

    /**
     * Returns a milestone label based on the user's current completion percentage.
     */
    public String getProgressLabel() {
        if (currentPage == 0) {
            return "Not started";
        }
        if (currentPage >= totalPages) {
            return "Finished";
        }
        int percent = getProgressPercent();
        if (percent <= 5) {
            return "Just started";
        } else if (percent < 45) {
            return "Less than halfway";
        } else if (percent <= 55) {
            return "About halfway";
        } else if (percent < 95) {
            return "Past halfway";
        } else {
            return "Almost finished";
        }
    }

    /**
     * Keeps the broad shelf category ("Want to Read", "Currently Reading", "Finished")
     * derived directly from page counts so status never falls out of sync.
     */
    private void syncStatusFromPages() {
        if (currentPage == 0) {
            this.status = "Want to Read";
        } else if (currentPage >= totalPages) {
            this.status = "Finished";
        } else {
            this.status = "Currently Reading";
        }
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " [" + status + " - "
                + getProgressPercent() + "% (" + currentPage + "/" + totalPages
                + " pages, " + getProgressLabel() + ")] (Added: " + dateAdded + ")";
    }
}
