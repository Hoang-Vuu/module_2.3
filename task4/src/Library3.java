import java.util.ArrayList;

public class Library3 {
    private ArrayList<Book3> books = new ArrayList<>();

    public void addBook(Book3 book) {
        books.add(book);
    }

    public void displayBooks() {
        System.out.println("Library Catalog:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        int count = 1;
        for (Book3 book : books) {
            System.out.print(count + ". ");
            book.displayBook();
            count++;
        }
    }

    public void findBooksByAuthor(String author) {
        System.out.println("\nBooks by Author \"" + author + "\":");
        boolean found = false;
        for (Book3 book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("Title: \"" + book.getTitle() + "\", Year: " + book.getPublicationYear());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    public Book3 borrowBook(String title) {
        for (Book3 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println("You have borrowed: \"" + book.getTitle() + "\"");
                return book;
            }
        }
        System.out.println("Book \"" + title + "\" is not available.");
        return null;
    }

    public void returnBook(Book3 book) {
        if (book != null) {
            books.add(book);
            System.out.println("You have returned: \"" + book.getTitle() + "\"");
        }
    }
}
