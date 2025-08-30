package PACKAGE_NAME;

public class Librarymain2 {
    public static void main(String[] args) {
        Book2 book1 = new Book2("Introduction to Java Programming", "John Smith", 2020);
        Book2 book2 = new Book2("Data Structures and Algorithms", "Jane Doe", 2018);
        Book2 book3 = new Book2("The Art of Fiction", "Alice Johnson", 2019);

        Library2 library = new Library2();

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.displayBooks();

        System.out.println("\n--- Borrowing a Book ---");
        Book2 borrowed = library.borrowBook("Data Structures and Algorithms");

        library.displayBooks();

        System.out.println("\n--- Returning a Book ---");
        library.returnBook(borrowed);

        library.displayBooks();
    }
}
