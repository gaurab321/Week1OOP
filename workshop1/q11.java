
package workshop1;

class Book {

    String title;
    String author;
    int year;

    // Constructor
    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Overriding toString() method
    @Override
    public String toString() {
        return "Book Title: " + title +
               "\nAuthor: " + author +
               "\nPublication Year: " + year;
    }
}

public class q11 {

    public static void main(String[] args) {

        Book book1 = new Book("Java Programming",
                              "James Gosling", 1995);

        System.out.println(book1);
    }
}
