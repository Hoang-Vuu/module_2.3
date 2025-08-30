import java.util.ArrayList;

public class Library6 {
    private ArrayList<Book6> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>(); // ✅ Track users

    // Add a book
    public void addBook(Book6 book) {
        books.add(book);
    }

    // Add a user
    public void addUser(User user) {
        users.add(user);
    }

    public void displayBooks() {
        System.out.println("Library Catalog:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        int count = 1;
        for (Book6 book : books) {
            System.out.print(count + ". ");
            book.displayBook();
            count++;
        }
    }

public class Library {
}
