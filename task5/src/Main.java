public class Main {
    public static void main(String[] args) {
        Book5 book1 = new Book5("Introduction to Java Programming", "John Smith", 2020);
        Book5 book2 = new Book5("Data Structures and Algorithms", "Jane Doe", 2018);
        Book5 book3 = new Book5("The Art of Fiction", "Alice Johnson", 2019);

        book1.setRating(4.5);
        book2.setRating(4.0);
        book3.setRating(3.5);

        book1.addReview("Very helpful for beginners.");
        book1.addReview("Good examples.");
        book2.addReview("Great reference book.");
        book2.addReview("Well explained.");
        book2.addReview("A bit advanced.");
        book3.addReview("Interesting perspective.");

        Library5 library = new Library5();
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.displayBooks();

        System.out.println("\nAverage book rating: " + library.getAverageBookRating());

        Book5 mostReviewed = library.getMostReviewedBook();
        if (mostReviewed != null) {
            System.out.println("Most reviewed book: \"" + mostReviewed.getTitle() + "\" with "
                    + mostReviewed.getReviews().size() + " reviews.");
        }
    }
}
