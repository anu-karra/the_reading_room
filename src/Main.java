public class Main {
    public static void main(String[] args) {
        Bookshelf shelf = new Bookshelf();
        shelf.addBook(new Book("Dune", "Frank Herbert", 400, 12));        // 3% -> Just started
        shelf.addBook(new Book("1984", "George Orwell", 300, 150));       // 50% -> About halfway
        shelf.addBook(new Book("The Hobbit", "J.R.R. Tolkien", 310, 310)); // 100% -> Finished

        shelf.displayBooks();

        System.out.println("\nUpdating Dune to page 385...");
        shelf.updatePage(0, 385); // 96% -> Almost finished
        shelf.displayBooks();
    }
}
