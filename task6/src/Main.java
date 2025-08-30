public class Main {
    public static void main(String[] args) {
        Book6 book1 = new Book6("Introduction to Java Programming", "John Smith", 2020);
        Book6 book2 = new Book6("Data Structures and Algorithms", "Jane Doe", 2018);
        Book6 book3 = new Book6("The Art of Fiction", "Alice Johnson", 2019);

        Library6 library = new Library6();
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        User user1 = new User("Alice", 22);
        User user2 = new User("Bob", 28);

        library.addUser(user1);
        library.addUser(user2);

        library.displayBooks();

        System.out.println("\n--- Borrowing Books ---");
        library.borrowBook("Data Structures and Algorithms", user1);
        library.borrowBook("The Art of Fiction", user2);

        user1.displayBorrowedBooks();
        user2.displayBorrowedBooks();

        System.out.println("\n--- Returning Books ---");
        library.returnBook(book2, user1); // Alice returns her book
        user1.displayBorrowedBooks();

        System.out.println("\nFinal Library Catalog:");
        library.displayBooks();
    }
}
