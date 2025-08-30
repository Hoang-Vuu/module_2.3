import java.util.ArrayList;

public class User {
    private String name;
    private int age;
    private ArrayList<Book6> borrowedBooks;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public ArrayList<Book6> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book6 book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book6 book) {
        borrowedBooks.remove(book);
    }

    public void displayBorrowedBooks() {
        System.out.println(name + "'s Borrowed Books:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
            return;
        }
        int count = 1;
        for (Book6 book : borrowedBooks) {
            System.out.print(count + ". ");
            book.displayBook();
            count++;
        }
    }
}
