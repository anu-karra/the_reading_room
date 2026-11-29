import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String status;
    private String dateAdded;

    public Book(String title, String author, String status) {
        this.title = title;
        this.author = author;
        this.status = status;
        // Store date as ISO string (YYYY-MM-DD) so Gson serializes it cleanly without custom type adapters
        this.dateAdded = LocalDate.now().toString();
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " [" + status + "] (Added: " + dateAdded + ")";
    }
}
