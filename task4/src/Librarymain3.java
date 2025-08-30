public class Librarymain3 {
    public static void main(String[] args) {
        // Create books
        Book3 book1 = new Book3("Introduction to Java Programming", "John Smith", 2020);
        Book3 book2 = new Book3("Data Structures and Algorithms", "Jane Doe", 2018);

        // Set ratings
        book1.setRating(4.5);
        book2.setRating(4.0);

        // Add reviews
        book1.addReview("Very helpful for beginners.");
        book1.addReview("Good explanations with examples.");
        book2.addReview("Excellent reference for advanced topics.");

        // Create library and add books
        Library3 library = new Library3();
        library.addBook(book1);
        library.addBook(book2);

        // Display all books
        library.displayBooks();

        // Display reviews for a book
        System.out.println();
        book1.displayReviews();
        book2.displayReviews();
    }
}
