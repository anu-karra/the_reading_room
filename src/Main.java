public class Main {
    public static void main(String[] args) {
        Bookshelf shelf = new Bookshelf();
        shelf.addBook(new Book("Dune", "Frank Herbert", "Currently Reading"));
        shelf.addBook(new Book("The Hobbit", "J.R.R. Tolkien", "Finished"));

        shelf.displayBooks();
    }
}
