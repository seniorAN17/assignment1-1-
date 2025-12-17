import java.util.*;

public class LibraryApp {
    private final List<Book> books = new ArrayList();
    private final Scanner scanner;

    public LibraryApp() {
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        (new LibraryApp()).run();
    }

    public void run() {
        System.out.println("Welcome to Library App!");

        while(true) {
            this.printMenu();
            Integer choice = this.readIntOrNull("Choose: ");
            if (choice == null) {
                System.out.println();
                System.out.println("Input closed. Bye!");
                return;
            }

            switch (choice) {
                case 1:
                    this.printAllBooks();
                    break;
                case 2:
                    this.addNewBook();
                    break;
                case 3:
                    this.searchBooksByTitle();
                    break;
                case 4:
                    this.borrowBook();
                    break;
                case 5:
                    this.returnBook();
                    break;
                case 6:
                    this.deleteBookById();
                    break;
                case 7:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Wrong choice, try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Print all books");
        System.out.println("2. Add new book");
        System.out.println("3. Search books by title");
        System.out.println("4. Borrow a book");
        System.out.println("5. Return a book");
        System.out.println("6. Delete a book by id");
        System.out.println("7. Quit");
    }

    private void printAllBooks() {
        if (this.books.isEmpty()) {
            System.out.println("No books in the library");
        } else {
            for(Book b : this.books) {
                System.out.println(b);
            }

        }
    }

    private void addNewBook() {
        String title = this.readNonEmptyString("Title: ");
        if (title != null) {
            String author = this.readNonEmptyString("Author: ");
            if (author != null) {
                while(true) {
                    Integer year = this.readIntOrNull("Year: ");
                    if (year == null) {
                        return;
                    }

                    try {
                        Book book = new Book(title, author, year);
                        this.books.add(book);
                        System.out.println("Added: " + String.valueOf(book));
                        return;
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Error: " + ex.getMessage());
                        System.out.println("Please try entering the year again.");
                    }
                }
            }
        }
    }

    private void searchBooksByTitle() {
        String part = this.readNonEmptyString("Enter part of the title: ");
        if (part != null) {
            String needle = part.toLowerCase(Locale.ROOT);
            boolean found = false;

            for(Book b : this.books) {
                String title = b.getTitle();
                if (title != null && title.toLowerCase(Locale.ROOT).contains(needle)) {
                    System.out.println(b);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No matching books found.");
            }

        }
    }

    private void borrowBook() {
        Integer id = this.readPositiveIntOrNull("Enter id to borrow: ");
        if (id != null) {
            Book book = this.findBookById(id);
            if (book == null) {
                System.out.println("Book not found.");
            } else {
                if (book.isAvailable()) {
                    book.markAsBorrowed();
                    System.out.println("Borrowed: " + String.valueOf(book));
                } else {
                    System.out.println("The book is already borrowed.");
                }

            }
        }
    }

    private void returnBook() {
        Integer id = this.readPositiveIntOrNull("Enter id to return: ");
        if (id != null) {
            Book book = this.findBookById(id);
            if (book == null) {
                System.out.println("Book not found.");
            } else {
                if (!book.isAvailable()) {
                    book.markAsReturned();
                    System.out.println("Returned: " + String.valueOf(book));
                } else {
                    System.out.println("The book is already available.");
                }

            }
        }
    }

    private void deleteBookById() {
        Integer id = this.readPositiveIntOrNull("Enter id to delete: ");
        if (id != null) {
            for(int i = 0; i < this.books.size(); ++i) {
                if (((Book)this.books.get(i)).getId() == id) {
                    Book removed = (Book)this.books.remove(i);
                    System.out.println("Deleted: " + String.valueOf(removed));
                    return;
                }
            }

            System.out.println("Book not found.");
        }
    }

    private Book findBookById(int id) {
        for(Book b : this.books) {
            if (b.getId() == id) {
                return b;
            }
        }

        return null;
    }

    private Integer readIntOrNull(String prompt) {
        while(true) {
            System.out.print(prompt);

            String line;
            try {
                line = this.scanner.nextLine();
            } catch (IllegalStateException | NoSuchElementException var6) {
                return null;
            }

            String s = line.trim();

            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException var5) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private Integer readPositiveIntOrNull(String prompt) {
        while(true) {
            Integer v = this.readIntOrNull(prompt);
            if (v == null) {
                return null;
            }

            if (v > 0) {
                return v;
            }

            System.out.println("Please enter a positive number.");
        }
    }

    private String readNonEmptyString(String prompt) {
        while(true) {
            System.out.print(prompt);

            String line;
            try {
                line = this.scanner.nextLine();
            } catch (IllegalStateException | NoSuchElementException var4) {
                return null;
            }

            if (!line.isBlank()) {
                return line.trim();
            }

            System.out.println("Input must not be empty.");
        }
    }
}
