import java.time.Year;

public class Book {
    private int id;
    private static int idGen;
    private String title;
    private String author;
    private int year;
    private boolean available;

    public Book() {
        this.id = idGen++;
        this.available = true;
    }

    public Book(String title, String author, int year) {
        this();
        this.setTitle(title);
        this.setAuthor(author);
        this.setYear(year);
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        if (title != null && !title.isBlank()) {
            this.title = title.trim();
        } else {
            throw new IllegalArgumentException("Title must not be empty");
        }
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.isBlank()) {
            this.author = author.trim();
        } else {
            throw new IllegalArgumentException("Author must not be empty");
        }
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year >= 1500 && year <= currentYear) {
            this.year = year;
        } else {
            throw new IllegalArgumentException("Year must be between 1500 and " + currentYear);
        }
    }

    public boolean isAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void markAsBorrowed() {
        this.available = false;
    }

    public void markAsReturned() {
        this.available = true;
    }

    public String toString() {
        return "Book{id=" + this.id + ", title='" + this.title + "', author='" + this.author + "', year=" + this.year + ", available=" + this.available + "}";
    }
}
