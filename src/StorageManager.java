import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading and writing the user's bookshelf to a local JSON file using Gson.
 */
public class StorageManager {
    private final Path filePath;
    private final Gson gson;

    /**
     * Initializes a StorageManager targeting the given file path with formatted JSON output.
     *
     * @param filename path to the local JSON storage file
     */
    public StorageManager(String filename) {
        this.filePath = Paths.get(filename);
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    /**
     * Loads saved books from disk. Safely returns an empty list if the file is missing,
     * empty, or contains malformed JSON so the app never crashes on startup.
     */
    public List<Book> loadBooks() {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }
        try {
            String json = Files.readString(filePath);
            if (json.trim().isEmpty()) {
                return new ArrayList<>();
            }
            Type bookListType = new TypeToken<ArrayList<Book>>() {}.getType();
            List<Book> loaded = gson.fromJson(json, bookListType);
            return (loaded != null) ? loaded : new ArrayList<>();
        } catch (IOException | JsonSyntaxException e) {
            System.out.println("Warning: Could not read " + filePath + ". Starting with an empty bookshelf.");
            return new ArrayList<>();
        }
    }

    /**
     * Serializes the current book list to JSON and writes it to disk.
     */
    public void saveBooks(List<Book> books) {
        try {
            String json = gson.toJson(books);
            Files.writeString(filePath, json);
        } catch (IOException e) {
            System.out.println("Error: Failed to save bookshelf to " + filePath + ".");
        }
    }
}
