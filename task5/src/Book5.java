import java.util.ArrayList;

public class Book5 {
    private String title;
    private String author;
    private int publicationYear;
    private double rating;                 // new field
    private ArrayList<String> reviews;     // new field

    public Book5(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.rating = 0.0;                 // default rating
        this.reviews = new ArrayList<>();  // initialize reviews list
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

    public double getRating() {
        return rating;
    }

    public ArrayList<String> getReviews() {
        return reviews;
    }

    public void setRating(double rating) {
        if (rating >= 0.0 && rating <= 5.0) {
            this.rating = rating;
            System.out.println("Rating set to " + rating + " for book: \"" + title + "\"");
        } else {
            System.out.println("Invalid rating. Please provide a value between 0.0 and 5.0.");
        }
    }

    public void addReview(String review) {
        reviews.add(review);
        System.out.println("Review added for book: \"" + title + "\"");
    }

    public void displayBook() {
        System.out.println("Title: \"" + title + "\", Author: \"" + author + "\", Year: " + publicationYear
                + ", Rating: " + (rating > 0 ? rating : "N/A"));
    }

    // Method to display all reviews
    public void displayReviews() {
        System.out.println("Reviews for \"" + title + "\":");
        if (reviews.isEmpty()) {
            System.out.println("No reviews available.");
        } else {
            int count = 1;
            for (String review : reviews) {
                System.out.println(count + ". " + review);
                count++;
            }
        }
    }
}
