# The Reading Room

A Java command-line application that allows users to organize a persistent digital bookshelf (`books.json`), track reading progress with milestone labels, and update page counts.

## Tech Stack
- **Language:** Java (JDK 17+)
- **Libraries:** Gson (`lib/gson-2.11.0.jar`) for JSON serialization
- **Data Structures:** `ArrayList`, `java.util.Scanner`, `java.nio.file`, `java.io`, `java.time`

## Setup & Running
1. Clone and enter the repository:
   ```bash
   git clone https://github.com
   cd the_reading_room
   ```
2. Compile:
   ```bash
   javac -cp "lib/*" -d out src/*.java
   ```
3. Run:
   - **macOS / Linux:** `java -cp "out:lib/*" Main`
   - **Windows:** `java -cp "out;lib/*" Main`

## Example Usage
```text
=== Welcome to The Reading Room ===
Loaded 0 book(s) from books.json.

Main Menu:
1. Add a book
2. View bookshelf
...
Added: "Dune" by Frank Herbert [Currently Reading - 50% (200/400 pages, About halfway)]
```

## Demo
- [Video Walkthrough](#) *(Add link to your recorded walkthrough before final submission)*

## Roadmap
- [x] Add books with title, author, total pages, and current page.
- [x] Automatically calculate reading percentage and milestone status labels.
- [x] View all saved books on the bookshelf.
- [x] Update current page progress and automatically sync reading status.
- [x] Remove books from the collection.
- [x] Persist bookshelf data locally using `books.json`.
- [ ] Planned Enhancements: ratings, reviews, genre tags, Open Library API integration, etc.

## Author
Anusri Karra — [GitHub Profile](https://github.com)
