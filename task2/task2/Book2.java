public class Book2 {
    private String title;
    private String author;
    private int publicationYear;

    public Book2(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void displayBook() {
        System.out.println("Title: \"" + title + "\", Author: \"" + author + "\", Year: " + publicationYear);
    }
}
