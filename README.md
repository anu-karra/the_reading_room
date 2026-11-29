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

# The Reading Room

A personal book-tracking application that helps readers organize their books, manage reading progress, and maintain a digital bookshelf.

## The Problem

I enjoy reading and discovering new books, but keeping track of books I want to read, books I'm currently reading, and books I've already finished can become disorganized. I want to create a personal reading management platform that brings book tracking, reading progress, personal reviews, and book discovery together in one place.

## How It Works

The Reading Room is a Java command-line application that allows users to organize a persistent digital bookshelf (`books.json`), track reading progress with milestone labels, and update page counts. Users can add books by title and author, view their saved books, organize them into Want to Read, Currently Reading, and Finished categories, update reading statuses, and remove books. Book information is saved locally so that the collection persists between application sessions.

![System diagram](the-reading-room-achitecture-diagram.png)

## Tech Stack

- **Language:** Java (JDK 17+)
- **Libraries:** Gson (`lib/gson-2.11.0.jar`) for converting book information to and from JSON.
- **External Tools:** Open Library API (planned for future integration).
- **Data Structures:** `ArrayList` for managing the book collection.
- **Data Storage:** Local JSON file (`books.json`).
- **Java Packages:** `java.util.Scanner`, `java.io`, `java.nio.file`, and `java.time`.

## Setup & Running

1. Clone and enter the repository:
   ```bash
   git clone https://github.com/anu-karra/the_reading_room.git
   cd the_reading_room
   ```
2. Compile:
   ```bash
   javac -cp "lib/*" -d out src/*.java
   ```
3. Run:
   - **macOS / Linux:** `java -cp "out:lib/*" Main`
   - **Windows:** `java -cp "out;lib/*" Main`

## Usage & Example Output

Launch the command-line application and navigate its menu to:

1. Add books to your personal bookshelf.
2. View all saved books.
3. Update a book's reading status and page progress.
4. Remove books from your collection.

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

### MVP Features (Completed)
- [x] Add books with title, author, total pages, and current page.
- [x] Automatically calculate reading percentage and milestone status labels.
- [x] View all saved books on the bookshelf.
- [x] Update current page progress and automatically sync reading status.
- [x] Remove books from the collection.
- [x] Persist bookshelf data locally using `books.json`.

### Planned Enhancements
- [ ] Track advanced reading progress.
- [ ] Add personal book ratings and reviews.
- [ ] Organize books by genre and tags.
- [ ] Search and filter the bookshelf.
- [ ] Set reading goals.
- [ ] Display reading statistics.
- [ ] Add book cover images.
- [ ] Integrate the Open Library API.
- [ ] Explore personalized book recommendations.

## Author

Anusri Karra — [GitHub Profile](https://github.com/anu-karra)
