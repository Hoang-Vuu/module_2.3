import java.util.ArrayList;

public class Library5 {
    private ArrayList<Book5> books = new ArrayList<>();

    public void addBook(Book5 book) {
        books.add(book);
    }

    public void displayBooks() {
        System.out.println("Library Catalog:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        int count = 1;
        for (Book5 book : books) {
            System.out.print(count + ". ");
            book.displayBook();
            count++;
        }
    }

    public void findBooksByAuthor(String author) {
        System.out.println("\nBooks by Author \"" + author + "\":");
        boolean found = false;
        for (Book5 book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("Title: \"" + book.getTitle() + "\", Year: " + book.getPublicationYear());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    public Book5 borrowBook(String title) {
        for (Book5 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println("You have borrowed: \"" + book.getTitle() + "\"");
                return book;
            }
        }
        System.out.println("Book \"" + title + "\" is not available.");
        return null;
    }

    public void returnBook(Book5 book) {
        if (book != null) {
            books.add(book);
            System.out.println("You have returned: \"" + book.getTitle() + "\"");
        }
    }

    public boolean isBookAvailable(String title) {
        for (Book5 book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    public double getAverageBookRating() {
        if (books.isEmpty()) return 0.0;

        double totalRating = 0.0;
        int ratedBooks = 0;

        for (Book5 book : books) {
            if (book.getRating() > 0.0) {
                totalRating += book.getRating();
                ratedBooks++;
            }
        }

        return ratedBooks > 0 ? totalRating / ratedBooks : 0.0;
    }

    public Book5 getMostReviewedBook() {
        if (books.isEmpty()) return null;

        Book5 mostReviewed = books.get(0);

        for (Book5 book : books) {
            if (book.getReviews().size() > mostReviewed.getReviews().size()) {
                mostReviewed = book;
            }
        }
        return mostReviewed;
    }
}
