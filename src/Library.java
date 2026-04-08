import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Book {
    private String title;
    private int year;

    public Book(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return title + ": " + year;
    }
}

class Library {

    class BookShelf implements Iterable<Book> {
        private List<Book> books = new ArrayList<>();
        private int minYear;

        public BookShelf(int minYear) {
            this.minYear = minYear;
        }

        public void addBook(Book book) {
            books.add(book);
        }

        @Override
        public Iterator<Book> iterator() {
            List<Book> filtered = new ArrayList<>();
            for (Book b : books) {
                if (b.getYear() > minYear) {
                    filtered.add(b);
                }
            }
            return filtered.iterator();
        }
    }

    public static void main(String[] args) {
        Library library = new Library();
        BookShelf shelf = library.new BookShelf(2000);

        shelf.addBook(new Book("Suun Zam", 2020));
        shelf.addBook(new Book("Old Book", 1990));
        shelf.addBook(new Book("Another Book", 1985));

        for (Book b : shelf) {
            System.out.println(b.getTitle() + ": " + b.getYear());
        }
    }
}