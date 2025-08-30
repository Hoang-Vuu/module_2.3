import java.util.ArrayList;

public class Library4 {
    private ArrayList<Book4> books = new ArrayList<>();

    public void addBook(Book4 book) {
        books.add(book);
    }

    public void displayBooks() {
        System.out.println("Library Catalog:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        int count = 1;
        for (Book4 book : books) {
            System.out.print(count + ". ");
            book.displayBook();
            count++;
        }
    }

    public void findBooksByAuthor(String author) {
        System.out.println("\nBooks by Author \"" + author + "\":");
        boolean found = false;
        for (Book4 book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("Title: \"" + book.getTitle() + "\", Year: " + book.getPublicationYear());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    public Book4 borrowBook(String title) {
        for (Book4 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println("You have borrowed: \"" + book.getTitle() + "\"");
                return book;
            }
        }
        System.out.println("Book \"" + title + "\" is not available.");
        return null;
    }

    public void returnBook(Book4 book) {
        if (book != null) {
            books.add(book);
            System.out.println("You have returned: \"" + book.getTitle() + "\"");
        }
    }

    public boolean isBookAvailable(String title) {
        for (Book4 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }
}
