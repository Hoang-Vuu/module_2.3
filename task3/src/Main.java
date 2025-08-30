public class Main {
    public static void main(String[] args) {
        Book4 book1 = new Book4("Introduction to Java Programming", "John Smith", 2020);
        Book4 book2 = new Book4("Data Structures and Algorithms", "Jane Doe", 2018);

        Library4 library = new Library4();
        library.addBook(book1);
        library.addBook(book2);

        library.displayBooks();

        System.out.println("\nIs 'Introduction to Java Programming' available? "
                + library.isBookAvailable("Introduction to Java Programming"));
        System.out.println("Is 'The Art of Fiction' available? "
                + library.isBookAvailable("The Art of Fiction"));

        System.out.println("\n--- Borrowing a Book ---");
        Book4 borrowed = library.borrowBook("Data Structures and Algorithms");
        System.out.println("Is 'Data Structures and Algorithms' available? "
                + library.isBookAvailable("Data Structures and Algorithms"));

        System.out.println("\n--- Returning a Book ---");
        library.returnBook(borrowed);
        System.out.println("Is 'Data Structures and Algorithms' available? "
                + library.isBookAvailable("Data Structures and Algorithms"));
    }
}
