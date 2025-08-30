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

    public Book6 borrowBook(String title, User user) {
        for (Book6 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                user.borrowBook(book); // ✅ add to user’s borrowed list
                System.out.println(user.getName() + " borrowed: \"" + book.getTitle() + "\"");
                return book;
            }
        }
        System.out.println("Book \"" + title + "\" is not available.");
        return null;
    }

    public void returnBook(Book6 book, User user) {
        if (book != null) {
            books.add(book);
            user.returnBook(book); // ✅ remove from user’s borrowed list
            System.out.println(user.getName() + " returned: \"" + book.getTitle() + "\"");
        }
    }

    public boolean isBookAvailable(String title) {
        for (Book6 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }
}
