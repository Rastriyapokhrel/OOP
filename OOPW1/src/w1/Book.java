package w1;

public class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book [Title=" + title +
                ", Author=" + author +
                ", Year=" + year + "]";
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "John Smith", 2024);
        System.out.println(b1);
    }
}