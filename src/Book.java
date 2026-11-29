import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private int currentPage;
    private int totalPages;
    private String status;
    private String dateAdded;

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

    public void setCurrentPage(int currentPage) {
        // Clamp page number so it never drops below 0 or exceeds totalPages
        this.currentPage = Math.max(0, Math.min(currentPage, this.totalPages));
        syncStatusFromPages();
    }

    public int getProgressPercent() {
        return (int) Math.round((currentPage * 100.0) / totalPages);
    }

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

    // Automatically keeps the broad shelf status aligned with the user's page progress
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
